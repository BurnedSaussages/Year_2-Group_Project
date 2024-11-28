
USE team_4_project_db;

# Site temp data
INSERT INTO site (location_name) VALUES ('Swansea');
INSERT INTO site (location_name) VALUES ('Solihull');
INSERT INTO site (location_name) VALUES ('Hampton in arden');
INSERT INTO site (location_name) VALUES ('Cardiff');
INSERT INTO site (location_name) VALUES ('Aberystwyth');

# Staff temp data
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Rachel', 'Green', 5, 'rachel@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Ross', 'Geller', 1, 'ross@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Chandler', 'Bing', 3, 'cbing@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Monica', 'Bing', 2, 'mbing@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Phoebe', 'Buffay',4, 'buffay@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Joey', 'Tribbiani',4, 'tribbiani@gmail.com');

INSERT INTO staff (firstname, surname, site_id, email)
VALUES
    ('John', 'Doe', 1, 'john.doe@example.com'),
    ('John', 'Doe', 1, 'william.king3@btinternet.com'),
    ('Jane', 'Smith', 2, 'jane.smith@example.com'),
    ('Michael', 'Brown', 1, 'michael.brown@example.com'),
    ('Emily', 'Davis', 3, 'emily.davis@example.com'),
    ('Christopher', 'Wilson', NULL, 'christopher.wilson@example.com'),
    ('Jessica', 'Taylor', 2, 'jessica.taylor@example.com'),
    ('Daniel', 'Anderson', 3, 'daniel.anderson@example.com'),
    ('Emma', 'Thomas', 1, 'emma.thomas@example.com'),
    ('Matthew', 'White', NULL, 'matthew.white@example.com'),
    ('Sophia', 'Martinez', 3, 'sophia.martinez@example.com');
