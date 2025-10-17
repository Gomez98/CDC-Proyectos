-- 01-init.sql
CREATE DATABASE IF NOT EXISTS interoperabilidad
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- usuarios
CREATE USER IF NOT EXISTS 'auth_user'@'%' IDENTIFIED BY 'Auth123!';
CREATE USER IF NOT EXISTS 'sync_user'@'%' IDENTIFIED BY 'Sync123';
CREATE USER IF NOT EXISTS 'log_user'@'%'  IDENTIFIED BY 'Log123!';

GRANT ALL PRIVILEGES ON interoperabilidad.* TO 'auth_user'@'%';
GRANT ALL PRIVILEGES ON interoperabilidad.* TO 'sync_user'@'%';
GRANT ALL PRIVILEGES ON interoperabilidad.* TO 'log_user'@'%';

FLUSH PRIVILEGES;
