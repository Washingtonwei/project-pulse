package team.projectpulse.system.exception;

import java.util.List;

/**
 * A batch of invitation addresses refused because at least one entry is not a single email address of the form
 * name@domain (UC-STU-invite-students, extension 4a). Mapped to 400 with the malformed entries as {@code Result.data},
 * so the course admin can find and correct each one; nothing in the batch was saved or sent.
 *
 * <p>For example, the batch {@code ["v.gordon@abc.edu", "john.doe.tcu.edu", "john.doe@tcu.edu f.smith@tcu.edu"]}
 * is refused with {@code addresses} = {@code ["john.doe.tcu.edu", "john.doe@tcu.edu f.smith@tcu.edu"]}: each entry
 * trimmed but otherwise as typed, in input order, once.
 */
public class InvalidEmailAddressesException extends RuntimeException {

    // transient: the list is for the response, never for serialization of the exception
    private final transient List<String> addresses;

    public InvalidEmailAddressesException(List<String> addresses) {
        super("These addresses are not valid email addresses");
        this.addresses = List.copyOf(addresses);
    }

    public List<String> getAddresses() {
        return this.addresses;
    }

}
