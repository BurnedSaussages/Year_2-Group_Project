USE team_4_project_db;
GO

# Site temp data
INSERT INTO site (location_name) VALUES ('Swansea');
GO
INSERT INTO site (location_name) VALUES ('Solihull');
GO
INSERT INTO site (location_name) VALUES ('Hampton in arden');
GO
INSERT INTO site (location_name) VALUES ('Cardiff');
GO
INSERT INTO site (location_name) VALUES ('Aberystwyth');
GO

# Staff temp data
INSERT INTO staff (firstname, surname, site_id, token, email) VALUES ('Rachel', 'Green', 5, 'token', 'rachel@gmail.com');
GO
INSERT INTO staff (firstname, surname, site_id, token, email) VALUES ('Ross', 'Geller', 1, 'token', 'ross@gmail.com');
GO
INSERT INTO staff (firstname, surname, site_id, token, email) VALUES ('Chandler', 'Bing', 3, 'token', 'cbing@gmail.com');
GO
INSERT INTO staff (firstname, surname, site_id, token, email) VALUES ('Monica', 'Bing', 2, 'token', 'mbing@gmail.com');
GO
INSERT INTO staff (firstname, surname, site_id, token, email) VALUES ('Phoebe', 'Buffay',4, 'token', 'buffay@gmail.com');
GO
INSERT INTO staff (firstname, surname, site_id, token, email) VALUES ('Joey', 'Tribbiani',4, 'token', 'tribbiani@gmail.com');
GO
INSERT INTO staff (firstname, surname, site_id, email, token, role) VALUES ('Finn', 'Gallagher', 4, 'finng1107@gmail.com','$2a$13$w7qcPRNaTjOpWmDRX5xMwOzmruFNKgGzPe4.vl4UCwmhiYwq1LwiO', 'ROLE_ADMIN');
GO
INSERT INTO staff (firstname, surname, site_id, token, email)
VALUES
    ('John', 'Doe', 1, 'token', 'john.doe@example.com'),
    ('Will', 'King', 1, '$2a$13$IindUo32xryxh690f6zNGOsyvTjZGYseGuH4ueRS/ZgUvRBOWXAt2', 'william.king3@btinternet.com'),
    ('Jane', 'Smith', 2, 'token', 'jane.smith@example.com'),
    ('Michael', 'Brown', 1, 'token', 'michael.brown@example.com'),
    ('Emily', 'Davis', 3, 'token', 'emily.davis@example.com'),
    ('Christopher', 'Wilson', 4, 'token', 'christopher.wilson@example.com'),
    ('Jessica', 'Taylor', 2, 'token', 'jessica.taylor@example.com'),
    ('Daniel', 'Anderson', 3, 'token', 'daniel.anderson@example.com'),
    ('Emma', 'Thomas', 1, 'token', 'emma.thomas@example.com'),
    ('Matthew', 'White', 4, 'token', 'matthew.white@example.com'),
    ('Sophia', 'Martinez', 3, 'token', 'sophia.martinez@example.com'),
    ('Samuel', 'Carter', 1, '$2a$13$Yg6mq1vXi.NvP814HkHwnuU/zkc/EY8qBZ21tD445F41.LtbBIXaG', 'samtc.1107@gmail.com'),
    ('Daiyan', 'Khan', 1, '$2a$13$jXgJiJIqWxHMLLdn1sEPgOA.gLPlirOcIOp6rCk2dr9fdRb0j5ssy', 'armour42arg@gmail.com');
GO
INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, site_id)
VALUES
    ('John', 'Doe', 'TechCorp', 'john.doe@techcorp.com', null,'2024-11-28 09:00:00', '2025-11-28 11:00:00', 1),
    ('Jane', 'Smith', 'HealthWorks', 'jane.smith@healthworks.org', '$2a$13$GW9h8nQbSKTv41YCCsUJXuPjpx0sUkooa3Z/GRStFKXKeG6Rg4gtK', '2024-11-28 10:30:00', '2025-11-28 12:30:00', 3),
    ('Michael', 'Brown', 'EcoSolutions', 'michael.brown@ecosolutions.com', null, '2024-11-28 14:00:00', '2025-11-28 15:30:00', 2),
    ('Emily', 'Johnson', 'CityGov', 'emily.johnson@citygov.gov', null, '2024-11-28 08:00:00', '2025-11-28 10:00:00', 3),
    ('Chris', 'Davis', 'EduFuture', 'chris.davis@edufuture.edu', null, '2024-11-28 13:00:00', '2025-11-28 16:00:00', 1),
    ('Sophia', 'Wilson', 'GreenWorld', 'sophia.wilson@greenworld.net', null, '2024-11-28 09:15:00', '2025-11-28 11:15:00', 1),
    ('James', 'Taylor', 'NextGen', 'james.taylor@nextgen.com', null, '2024-11-28 11:00:00', '2025-11-28 13:00:00', 4),
    ('Olivia', 'Martinez', 'HealthTech', 'olivia.martinez@healthtech.org', null, '2024-11-28 13:30:00', '2025-11-28 15:30:00', 2),
    ('Liam', 'Clark', 'BuildNow', 'liam.clark@buildnow.com', null, '2024-11-28 10:00:00', '2025-11-28 12:00:00', 1),
    ('Emma', 'Lopez', 'CitySolutions', 'emma.lopez@citysolutions.net', null, '2024-11-28 15:00:00', '2025-11-28 16:30:00', 2),
    ('Noah', 'Garcia', 'FutureInnovators', 'noah.garcia@futureinnovators.com', null, '2024-11-28 08:30:00', '2025-11-28 10:30:00', 1);
GO
INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, site_id, authorisation)
VALUES
    ('Ava', 'Anderson' ,'CleanEnergy', 'ava.anderson@cleanenergy.com', '$2a$13$Gb9sDT/iW7y6.7ezKBMmPeYZmMF8VtxJlP0aLEXgPo1O6M2KtshgC', '2024-12-12 14:15:00', '2025-05-28 15:45:00', 2, 1);
GO
INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, site_id, authorisation)
VALUES
('Daiyan', 'Khan', 'Team 4 Technology', 'Armour42@hotmail.com', '$2a$13$FAibYuXzxOX0lKKDuZQRfOV2psXyag7VQqDNre247kIrmQT.6k1ni','2024-12-08 22:52:00', '2026-02-21 23:59:00', 1, 1);
GO
INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, site_id, authorisation)
VALUES
('Database', 'Dummy', 'Frog corp', 'samtc.1107.v2@gmail.com', '$2a$13$jdnyJtkd/QnPf5a4guhUeOUy1PPHY.ROlj6xwr03Yj66.7trIr7ai', '2026-01-01 12:00:00', '2026-01-02 12:00:00', 1, 1);
GO
