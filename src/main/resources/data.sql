USE team_4_project_db;

# Site temp data
INSERT INTO site (location_name) VALUES ('Cardiff');
INSERT INTO site (location_name) VALUES ('Solihull');
INSERT INTO site (location_name) VALUES ('Hampton in arden');
INSERT INTO site (location_name) VALUES ('Swansea');
INSERT INTO site (location_name) VALUES ('Aberystwyth');

# Staff temp data
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Rachel', 'Geller', 5, 'Rachel@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Ross', 'Green', 1, 'Ross@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Chandler', 'Bing', 3, 'Bing@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Monica', 'Bing', 2, 'mbing@gmail.com');
INSERT INTO staff (firstname, surname, site_id, email) VALUES ('Mike', 'Hannigan',4, 'buffay@gmail.com');
