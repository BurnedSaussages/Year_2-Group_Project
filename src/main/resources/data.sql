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
INSERT INTO staff (firstname, surname, site_id, email, role) VALUES ('Finn', 'Gallagher', 4, 'finng1107@gmail.com', 'ROLE_ADMIN');

INSERT INTO staff (firstname, surname, site_id, email)
VALUES
    ('John', 'Doe', 1, 'john.doe@example.com'),
    ('John', 'Doe', 1, 'william.king3@btinternet.com'),
    ('Iron', 'mike', 2, 'armour42arg@gmail.com'),
    ('Jane', 'Smith', 2, 'jane.smith@example.com'),
    ('Michael', 'Brown', 1, 'michael.brown@example.com'),
    ('Emily', 'Davis', 3, 'emily.davis@example.com'),
    ('Christopher', 'Wilson', NULL, 'christopher.wilson@example.com'),
    ('Jessica', 'Taylor', 2, 'jessica.taylor@example.com'),
    ('Daniel', 'Anderson', 3, 'daniel.anderson@example.com'),
    ('Emma', 'Thomas', 1, 'emma.thomas@example.com'),
    ('Matthew', 'White', NULL, 'matthew.white@example.com'),
    ('Sophia', 'Martinez', 3, 'sophia.martinez@example.com'),
    ('Sam', 'Carter', 1, 'samtc.1107@gmail.com');

SELECT * FROM visitors;

INSERT INTO visitors (firstname, surname, organisation, email, start_time, end_time, staff_id, site_id)
VALUES
    ('John', 'Doe', 'TechCorp', 'john.doe@techcorp.com', '2024-11-28 09:00:00', '2024-11-28 11:00:00', 1, 1),
    ('Jane', 'Smith', 'HealthWorks', 'jane.smith@healthworks.org', '2024-11-28 10:30:00', '2024-11-28 12:30:00',  1, 3),
    ('Michael', 'Brown', 'EcoSolutions', 'michael.brown@ecosolutions.com', '2024-11-28 14:00:00', '2024-11-28 15:30:00', 3, 2),
    ('Emily', 'Johnson', 'CityGov', 'emily.johnson@citygov.gov', '2024-11-28 08:00:00', '2024-11-28 10:00:00', 1, 3),
    ('Chris', 'Davis', 'EduFuture', 'chris.davis@edufuture.edu', '2024-11-28 13:00:00', '2024-11-28 16:00:00', 1, 1),
    ('Sophia', 'Wilson', 'GreenWorld', 'sophia.wilson@greenworld.net', '2024-11-28 09:15:00', '2024-11-28 11:15:00', 1, 1),
    ('James', 'Taylor', 'NextGen', 'james.taylor@nextgen.com', '2024-11-28 11:00:00', '2024-11-28 13:00:00', 1, 4),
    ('Olivia', 'Martinez', 'HealthTech', 'olivia.martinez@healthtech.org', '2024-11-28 13:30:00', '2024-11-28 15:30:00', 1, 2),
    ('Liam', 'Clark', 'BuildNow', 'liam.clark@buildnow.com', '2024-11-28 10:00:00', '2024-11-28 12:00:00', 1, 1),
    ('Emma', 'Lopez', 'CitySolutions', 'emma.lopez@citysolutions.net', '2024-11-28 15:00:00', '2024-11-28 16:30:00', 1, 2),
    ('Noah', 'Garcia', 'FutureInnovators', 'noah.garcia@futureinnovators.com', '2024-11-28 08:30:00', '2024-11-28 10:30:00', 1, 1),
    ('Ava', 'Anderson', 'CleanEnergy', 'ava.anderson@cleanenergy.com', '2024-11-28 14:15:00', '2024-11-28 15:45:00', 1, 2);
