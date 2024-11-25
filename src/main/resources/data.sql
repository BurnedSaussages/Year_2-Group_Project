INSERT INTO site (location_name) VALUES
                                     ('Site A'),
                                     ('Site B'),
                                     ('Site C');


INSERT INTO staff (firstname, surname, site_id, email, role)
VALUES
    ('John', 'Doe', 1, 'john.doe@example.com', 'ROLE_MANAGER'),
    ('Jane', 'Smith', 2, 'jane.smith@example.com', 'ROLE_ENGINEER'),
    ('Michael', 'Brown', 1, 'michael.brown@example.com', 'ROLE_TECHNICIAN'),
    ('Emily', 'Davis', 3, 'emily.davis@example.com', 'ROLE_STAFF'),
    ('Christopher', 'Wilson', NULL, 'christopher.wilson@example.com', 'ROLE_STAFF'),
    ('Jessica', 'Taylor', 2, 'jessica.taylor@example.com', 'ROLE_ENGINEER'),
    ('Daniel', 'Anderson', 3, 'daniel.anderson@example.com', 'ROLE_STAFF'),
    ('Emma', 'Thomas', 1, 'emma.thomas@example.com', 'ROLE_HR'),
    ('Matthew', 'White', NULL, 'matthew.white@example.com', 'ROLE_ADMIN'),
    ('Sophia', 'Martinez', 3, 'sophia.martinez@example.com', 'ROLE_FINANCE');
