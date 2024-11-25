INSERT INTO site (location_name)
VALUES
    ('Head Office'),
    ('Warehouse'),
    ('Regional Office'),
    ('Training Center');

INSERT INTO staff (firstname, surname, site_id, email, role)
VALUES
    ('John', 'Doe', 1, 'john.doe@example.com', 'manager'),
    ('Jane', 'Smith', 2, 'jane.smith@example.com', 'staff'),
    ('Paul', 'Taylor', 3, 'paul.taylor@example.com', 'staff'),
    ('Emily', 'Davis', 4, 'emily.davis@example.com', 'staff'),
    ('Sarah', 'Walker', 2, 'sarah.walker@example.com', 'staff'),
    ('James', 'Miller', 3, 'james.miller@example.com', 'manager'),
    ('Olivia', 'Johnson', 1, 'olivia.johnson@example.com', 'staff'),
    ('David', 'Martinez', 4, 'david.martinez@example.com', 'manager');


INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, staff_id, site_id, authorisation, role)
VALUES
    ('Alice', 'Johnson', 'TechCorp', 'AJohnson@TechCorp.co.uk', 'abcd1234efgh5678', '2024-11-23 09:00:00', '2024-11-23 17:00:00', null, 1, 0, 'visitor'),
    ('Bob', 'Brown', 'FinanceInc', 'BJBrown@FinanceInc.co.uk', 'ijkl9101mnop1121', '2024-11-23 10:00:00', '2024-11-23 15:00:00', null, 2, 0, 'visitor'),
    ('Clara', 'Wilson', 'MarketingGroup', 'ClaraWilson86@gmail.com', 'qrst3141uvwx5161', '2024-11-23 11:00:00', '2024-11-23 14:00:00', null, 3, 0, 'visitor'),
    ('Derek', 'Lee', 'ConstructionLLC', 'DLee89@LLCConstruction.com', 'yzab7182cdef9203', '2024-11-23 08:30:00', '2024-11-23 16:00:00', null, 4, 0, 'visitor'),
    ('Lily', 'Evans', 'AutoMotiveCo', 'lily.evans@automotiveco.com', 'mnop1122qrst3142', '2024-11-23 12:00:00', '2024-11-23 18:00:00', null, 1, 0, 'visitor'),
    ('Ethan', 'Scott', 'HealthPlus', 'ethan.scott@healthplus.com', 'abcd5678ijkl9102', '2024-11-23 09:30:00', '2024-11-23 12:00:00', null, 4, 0, 'visitor'),
    ('Sophie', 'White', 'MediaWorks', 'sophie.white@mediaworks.com', 'qrst3142uvwx5162', '2024-11-23 14:00:00', '2024-11-23 17:30:00', null, 4, 0, 'visitor'),
    ('Lucas', 'Gonzalez', 'GreenTech', 'lucas.gonzalez@greentech.com', 'yzab7183cdef9204', '2024-11-23 08:00:00', '2024-11-23 17:00:00', null, 2, 0, 'visitor'),
    ('Charlotte', 'Adams', 'TechSolutions', 'charlotte.adams@techsolutions.com', 'abcd9102efgh5679', '2024-11-24 08:00:00', '2024-11-24 16:30:00', null, 1, 0, 'visitor'),
    ('Henry', 'Harris', 'BioHealth', 'henry.harris@biohealth.com', 'ijkl9103mnop1130', '2024-11-24 10:30:00', '2024-11-24 15:30:00', null, 2, 0, 'visitor'),
    ('Amelia', 'Moore', 'DigitalDynamics', 'amelia.moore@digitaldynamics.com', 'qrst3143uvwx5163', '2024-11-24 11:30:00', '2024-11-24 15:00:00', null, 3, 0, 'visitor');


INSERT INTO clock_in_out_staff (staff_id, clock_in_time, clock_out_time)
VALUES
    (1, '2024-11-23 08:50:00', '2024-11-23 17:10:00'),
    (2, '2024-11-23 09:05:00', '2024-11-23 16:45:00'),
    (3, '2024-11-23 07:45:00', '2024-11-23 15:30:00'),
    (4, '2024-11-23 10:00:00', '2024-11-23 18:00:00'),
    (5, '2024-11-23 08:30:00', '2024-11-23 17:00:00'),
    (6, '2024-11-23 09:00:00', '2024-11-23 17:30:00'),
    (7, '2024-11-23 08:45:00', '2024-11-23 17:20:00'),
    (8, '2024-11-23 09:15:00', '2024-11-23 18:15:00');

