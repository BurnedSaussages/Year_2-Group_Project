USE team_4_project_db;

INSERT INTO site (location_name)
VALUES
    ('Headquarters'),
    ('Branch Office - City Center'),
    ('Branch Office - Downtown'),
    ('Remote Office - North'),
    ('Remote Office - South'),
    ('Global Office - Europe'),
    ('Asia Pacific Office'),
    ('South America Office'),
    ('Africa Office'),
    ('Middle East Office');

INSERT INTO staff (firstname, surname, site_id, email)
VALUES
    ('John', 'Doe', 1, 'john.doe@example.com'),
    ('Jane', 'Smith', 2, 'jane.smith@example.com'),
    ('Alice', 'Johnson', 3, 'alice.johnson@example.com'),
    ('Bob', 'Brown', 1, 'bob.brown@example.com'),
    ('Charlie', 'Davis', 2, 'charlie.davis@example.com'),
    ('Eve', 'White', 3, 'eve.white@example.com'),
    ('David', 'Miller', 1, 'david.miller@example.com'),
    ('Grace', 'Wilson', 2, 'grace.wilson@example.com');