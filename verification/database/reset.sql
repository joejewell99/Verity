DROP TABLE IF EXISTS records;
CREATE TABLE records (id integer PRIMARY KEY, owner_id integer NOT NULL, title text NOT NULL, body text NOT NULL);
INSERT INTO records VALUES
  (1, 1, 'Welcome', 'Fictional owner one welcome note'),
  (2, 1, 'Draft', 'Fictional owner one draft'),
  (3, 2, 'Welcome', 'Fictional owner two private note');
