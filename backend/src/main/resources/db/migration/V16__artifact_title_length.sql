-- Artifact titles up to 1,000 characters (issue #225, spec PR #226, docs/design/art.md "Title length"). Every title is
-- this one column: a requirement artifact's, a glossary term's term and a use case's name. The templates make a title
-- the statement itself for most types, and an ordinary sentence ran past 255.
--
-- A widening only: no row changes and no index covers the column, so staging's pilot data needs no pre-check.

ALTER TABLE `requirement_artifact`
  MODIFY COLUMN `title` varchar(1000) DEFAULT NULL;
