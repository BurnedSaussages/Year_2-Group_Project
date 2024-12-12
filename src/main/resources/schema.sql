CREATE SCHEMA IF NOT EXISTS team_4_project_db;
GO
USE team_4_project_db;
GO
DROP EVENT IF EXISTS auto_clock_out;
GO
DROP EVENT IF EXISTS auto_delete_details;
GO
SET GLOBAL event_scheduler=ON;
GO
DROP PROCEDURE IF EXISTS delete_visitors_above_ninety_days;
GO
DROP PROCEDURE IF EXISTS visitor_staff_null;
GO
DROP TABLE IF EXISTS clock_in_out_staff;
GO
DROP TABLE IF EXISTS clock_in_out_visitor;
GO
DROP TABLE IF EXISTS visitors;
GO
DROP TABLE IF EXISTS staff;
GO
DROP TABLE IF EXISTS site;
GO
CREATE TABLE site (
    site_id    BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    location_name    VARCHAR(45) NOT NULL
) ENGINE=INNODB;
GO
CREATE TABLE staff (
   staff_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
   firstname    VARCHAR(50) NOT NULL,
   surname    VARCHAR(50) NOT NULL,
   site_id    BIGINT,
   token    VARCHAR(64) NOT NULL,
   email    VARCHAR(250) NOT NULL UNIQUE,
   role    VARCHAR(25) DEFAULT 'ROLE_STAFF',
   CONSTRAINT fk_staff_site_id
       FOREIGN KEY (site_id)
       REFERENCES site(site_id)
       ON UPDATE CASCADE
       ON DELETE SET NULL
) ENGINE=INNODB;
GO
CREATE TABLE visitors (
  visitor_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
  firstname    VARCHAR(45) NOT NULL,
  surname    VARCHAR(45) NOT NULL,
  email    VARCHAR(250) NOT NULL UNIQUE,
  organisation    VARCHAR(45) NOT NULL,
  token    VARCHAR(64),
  start_time    DATETIME NOT NULL,
  end_time    DATETIME NOT NULL,
  site_id    BIGINT,
  authorisation    INT NOT NULL DEFAULT 0,
  role    VARCHAR(25) NOT NULL DEFAULT 'ROLE_VISITOR',
  CONSTRAINT fk_visitors_site_id
      FOREIGN KEY (site_id)
      REFERENCES site(site_id)
      ON UPDATE CASCADE
      ON DELETE SET NULL
) ENGINE=INNODB;
GO
CREATE TABLE clock_in_out_staff (
    staff_clock_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
    staff_id    BIGINT,
    clock_in_time    DATETIME NOT NULL,
    clock_out_time    DATETIME,
    CONSTRAINT fk_clock_staff_staff_id
        FOREIGN KEY (staff_id)
        REFERENCES staff(staff_id)
        ON UPDATE CASCADE
        ON DELETE CASCADE
) ENGINE=INNODB;
GO
CREATE TABLE clock_in_out_visitor (
  visitor_clock_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
  visitor_id    BIGINT,
  clock_in_time    DATETIME NOT NULL,
  clock_out_time    DATETIME,
  CONSTRAINT fk_clock_visitors_visitor_id
      FOREIGN KEY (visitor_id)
      REFERENCES visitors(visitor_id)
      ON UPDATE CASCADE
      ON DELETE CASCADE
) ENGINE = INNODB;
GO
CREATE TRIGGER visitor_check_in
    BEFORE INSERT ON clock_in_out_visitor
    FOR EACH ROW
BEGIN
    DECLARE earliest_check_in DATETIME;
    DECLARE latest_check_in DATETIME;
    DECLARE desired_check_in DATETIME;

    SET earliest_check_in = (SELECT start_time FROM visitors WHERE visitors.visitor_id = new.visitor_id);
    SET latest_check_in = (SELECT end_time FROM visitors WHERE visitors.visitor_id = new.visitor_id);
    SET desired_check_in = new.clock_in_time;

    IF earliest_check_in > desired_check_in THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Site access is yet to commence';
    end if ;

    IF latest_check_in < desired_check_in THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Site access has now ended';
    end if ;
end ;
GO
CREATE EVENT auto_clock_out
    ON SCHEDULE EVERY 1 DAY
    STARTS TIMESTAMP(CURRENT_DATE + INTERVAL 1 DAY)
    DO BEGIN
        CALL visitor_staff_null();
    END ;
GO
CREATE EVENT auto_delete_details
    ON SCHEDULE EVERY 1 DAY
    STARTS TIMESTAMP(CURRENT_DATE + INTERVAL 1 DAY)
    DO BEGIN
        CALL delete_visitors_above_ninety_days();
    END ;
GO
CREATE PROCEDURE visitor_staff_null()
    BEGIN
        DECLARE date_to_insert TIMESTAMP;
        SET date_to_insert = TIMESTAMP(CONCAT(CAST((CURRENT_DATE - INTERVAL 1 DAY) AS VARCHAR(10)), ' ', '23:59:59'));

        UPDATE clock_in_out_visitor SET clock_out_time = date_to_insert WHERE clock_out_time IS NULL;
        UPDATE clock_in_out_staff SET clock_out_time = date_to_insert WHERE clock_out_time IS NULL;
    END;
GO
CREATE PROCEDURE delete_visitors_above_ninety_days()
    BEGIN
        DECLARE current_dt TIMESTAMP;
        SET current_dt = CURRENT_DATE;

        DELETE FROM visitors WHERE DATEDIFF(current_dt, end_time) >= 90;
    END;
GO


