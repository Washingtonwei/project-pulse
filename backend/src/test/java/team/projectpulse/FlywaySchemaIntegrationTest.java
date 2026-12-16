package team.projectpulse;

import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Checks that the Flyway migrations build the schema the entities expect. Tests and dev run on a schema Hibernate builds
 * from the entities ({@code ddl-auto: create}), while staging and prod run only on what the migrations build, so a
 * column the two name differently passes every other test and fails in production. For example, {@code UseCaseLock}
 * once left its join column unnamed: Hibernate called it {@code use_case_artifact_id}, V3 created {@code use_case_id},
 * and every use case lock on staging failed with "Unknown column".
 *
 * <p>The test migrates an empty database in the shared MySQL container with every {@code V*.sql} script, then compares
 * its columns, by table and name only, with the schema Hibernate built for the test context. Column types are not
 * compared: the migrations legitimately differ there (a {@code varchar(20)} where Hibernate would write a MySQL enum,
 * {@code tinyint(1)} for {@code bit(1)}), and both hold the same values.
 */
@DisplayName("Flyway migrations build the schema the entities expect")
class FlywaySchemaIntegrationTest extends AbstractIntegrationTest {

    private static final String FLYWAY_DATABASE = "flyway_schema_check";

    @BeforeEach
    void migrateEmptyDatabase() throws SQLException {
        try (Connection connection = rootConnection(); Statement statement = connection.createStatement()) {
            statement.execute("DROP DATABASE IF EXISTS " + FLYWAY_DATABASE);
            statement.execute("CREATE DATABASE " + FLYWAY_DATABASE);
        }
        Flyway.configure()
                .dataSource(jdbcUrl(FLYWAY_DATABASE), "root", SharedContainers.MYSQL.getPassword())
                .locations("classpath:db/migration")
                .load()
                .migrate();
    }

    @AfterEach
    void dropDatabase() throws SQLException {
        try (Connection connection = rootConnection(); Statement statement = connection.createStatement()) {
            statement.execute("DROP DATABASE IF EXISTS " + FLYWAY_DATABASE);
        }
    }

    @Test
    @DisplayName("Every column an entity maps exists in the migrated schema")
    void everyEntityColumnExistsInMigratedSchema() throws SQLException {
        // A column here makes Hibernate's insert or select fail on staging, as use_case_lock.use_case_artifact_id did.
        assertThat(columnsOnlyIn(SharedContainers.MYSQL.getDatabaseName(), FLYWAY_DATABASE, false)).isEmpty();
    }

    @Test
    @DisplayName("Every required column the migrations create is mapped by an entity")
    void everyRequiredMigratedColumnIsMapped() throws SQLException {
        // A NOT NULL column with no default that no entity writes makes every insert into its table fail, as
        // use_case_lock.use_case_id did. Nullable or defaulted extras, and MySQL's invisible generated key
        // (section_active_weeks.my_row_id), are harmless and left out.
        assertThat(columnsOnlyIn(FLYWAY_DATABASE, SharedContainers.MYSQL.getDatabaseName(), true)).isEmpty();
    }

    /**
     * The {@code table.column} names in schema {@code from} with no column of the same table and name in {@code other}.
     * With {@code requiredOnly}, only columns an insert must supply: NOT NULL, no default, not generated.
     */
    private List<String> columnsOnlyIn(String from, String other, boolean requiredOnly) throws SQLException {
        String sql = """
                SELECT c.table_name, c.column_name FROM information_schema.columns c
                WHERE c.table_schema = ? AND c.table_name <> 'flyway_schema_history'
                  AND NOT EXISTS (SELECT 1 FROM information_schema.columns o
                                  WHERE o.table_schema = ? AND o.table_name = c.table_name AND o.column_name = c.column_name)
                """ + (requiredOnly ? " AND c.is_nullable = 'NO' AND c.column_default IS NULL AND c.extra = ''" : "")
                + " ORDER BY c.table_name, c.column_name";
        List<String> columns = new ArrayList<>();
        try (Connection connection = rootConnection(); PreparedStatement query = connection.prepareStatement(sql)) {
            query.setString(1, from);
            query.setString(2, other);
            try (ResultSet rows = query.executeQuery()) {
                while (rows.next()) {
                    columns.add(rows.getString(1) + "." + rows.getString(2));
                }
            }
        }
        return columns;
    }

    private static Connection rootConnection() throws SQLException {
        return DriverManager.getConnection(jdbcUrl(""), "root", SharedContainers.MYSQL.getPassword());
    }

    private static String jdbcUrl(String database) {
        return "jdbc:mysql://" + SharedContainers.MYSQL.getHost() + ":" + SharedContainers.MYSQL.getMappedPort(3306)
                + "/" + database;
    }

}
