DROP DATABASE IF EXISTS cardholder;
DROP USER IF EXISTS 'cardholderadmin'@'%';
DROP USER IF EXISTS 'cardholderuser'@'%';

CREATE DATABASE IF NOT EXISTS cardholder CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'cardholderadmin'@'%' IDENTIFIED BY 'password';
CREATE USER 'cardholderuser'@'%' IDENTIFIED BY 'password';

GRANT ALL PRIVILEGES ON cardholder.* TO 'cardholderadmin'@'%';

GRANT SELECT, INSERT, UPDATE, DELETE, SHOW VIEW ON cardholder.* TO 'cardholderuser'@'%';

DROP DATABASE IF EXISTS card;
DROP USER IF EXISTS 'cardadmin'@'%';
DROP USER IF EXISTS 'carduser'@'%';

CREATE DATABASE IF NOT EXISTS card CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'cardadmin'@'%' IDENTIFIED BY 'password';
CREATE USER 'carduser'@'%' IDENTIFIED BY 'password';

GRANT ALL PRIVILEGES ON card.* TO 'cardadmin'@'%';

GRANT SELECT, INSERT, UPDATE, DELETE, SHOW VIEW ON card.* TO 'carduser'@'%';

DROP DATABASE IF EXISTS pan;
DROP USER IF EXISTS 'panadmin'@'%';
DROP USER IF EXISTS 'panuser'@'%';

CREATE DATABASE IF NOT EXISTS pan CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'panadmin'@'%' IDENTIFIED BY 'password';
CREATE USER 'panuser'@'%' IDENTIFIED BY 'password';

GRANT ALL PRIVILEGES ON pan.* TO 'panadmin'@'%';

GRANT SELECT, INSERT, UPDATE, DELETE, SHOW VIEW ON pan.* TO 'panuser'@'%';
