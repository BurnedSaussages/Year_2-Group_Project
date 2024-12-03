CREATE SCHEMA IF NOT EXISTS team_4_project_db;
USE team_4_project_db;

DROP TABLE IF EXISTS clock_in_out_staff;
DROP TABLE IF EXISTS clock_in_out_visitor;
DROP TABLE IF EXISTS visitors;
DROP TABLE IF EXISTS staff;
DROP TABLE IF EXISTS site;

CREATE TABLE site (
    site_id    BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    location_name    VARCHAR(45) NOT NULL
) ENGINE=INNODB;

CREATE TABLE staff (
   staff_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
   firstname    VARCHAR(50) NOT NULL,
   surname    VARCHAR(50) NOT NULL,
   site_id    BIGINT,
   email    VARCHAR(250) NOT NULL,
   role    VARCHAR(25) DEFAULT 'ROLE_STAFF',
   CONSTRAINT fk_staff_site_id
       FOREIGN KEY (site_id)
       REFERENCES site(site_id)
       ON UPDATE CASCADE
       ON DELETE SET NULL
) ENGINE=INNODB;

CREATE TABLE visitors (
  visitor_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
  firstname    VARCHAR(45) NOT NULL,
  surname    VARCHAR(45) NOT NULL,
  email    VARCHAR(250) NOT NULL,
  organisation    VARCHAR(45) NOT NULL,
  token    VARCHAR(64),
  start_time    DATETIME NOT NULL,
  end_time    DATETIME NOT NULL,
  staff_id    BIGINT,
  site_id    BIGINT,
  authorisation    INT NOT NULL DEFAULT 0,
  role    VARCHAR(25) NOT NULL DEFAULT 'ROLE_VISITOR',
  CONSTRAINT fk_visitors_staff_id
      FOREIGN KEY (staff_id)
      REFERENCES staff(staff_id)
      ON UPDATE CASCADE
      ON DELETE SET NULL,
  CONSTRAINT fk_visitors_site_id
      FOREIGN KEY (site_id)
      REFERENCES site(site_id)
      ON UPDATE CASCADE
      ON DELETE SET NULL
) ENGINE=INNODB;

CREATE TABLE clock_in_out_staff (
    staff_clock_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
    staff_id    BIGINT,
    clock_in_time    DATETIME NOT NULL,
    clock_out_time    DATETIME,
    CONSTRAINT fk_clock_staff_staff_id
        FOREIGN KEY (staff_id)
        REFERENCES staff(staff_id)
        ON UPDATE CASCADE
        ON DELETE SET NULL
) ENGINE=INNODB;

CREATE TABLE clock_in_out_visitor (
  visitor_clock_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
  visitor_id    BIGINT,
  clock_in_time    DATETIME NOT NULL,
  clock_out_time    DATETIME,
  CONSTRAINT fk_clock_visitors_visitor_id
      FOREIGN KEY (visitor_id)
      REFERENCES visitors(visitor_id)
      ON UPDATE CASCADE
      ON DELETE SET NULL
) ENGINE = INNODB;


SELECT clock_out_time FROM clock_in_out_visitor WHERE visitor_clock_id = (SELECT MAX(visitor_clock_id) FROM clock_in_out_visitor WHERE visitor_id = 13);