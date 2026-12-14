DROP DATABASE IF EXISTS payment;
DROP USER IF EXISTS 'paymentadmin'@'%';
DROP USER IF EXISTS 'paymentuser'@'%';

CREATE DATABASE IF NOT EXISTS payment CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'paymentadmin'@'%' IDENTIFIED BY 'password';
CREATE USER 'paymentuser'@'%' IDENTIFIED BY 'password';

GRANT ALL PRIVILEGES ON payment.* TO 'paymentadmin'@'%';

GRANT SELECT, INSERT, UPDATE, DELETE, SHOW VIEW ON payment.* TO 'paymentuser'@'%';
