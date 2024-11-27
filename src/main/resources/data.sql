USE team_4_project_db;

# Site temp data
INSERT INTO site (location_name) VALUES ('Cardiff');
INSERT INTO site (location_name) VALUES ('Solihull');
INSERT INTO site (location_name) VALUES ('Hampton in arden');
INSERT INTO site (location_name) VALUES ('Swansea');
INSERT INTO site (location_name) VALUES ('Aberystwyth');

# Staff temp data
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Rachel', 'Green', 5, 'rachel@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Ross', 'Geller', 1, 'ross@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Chandler', 'Bing', 3, 'cbing@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Monica', 'Bing', 2, 'mbing@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Phoebe', 'Buffay',4, 'buffay@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Joey', 'Tribbiani',4, 'tribbiani@gmail.com');
