-- =============================================================
--  Script de inicializacion de la base de datos MySQL
--  Ejecutar como root:  mysql -u root -p < db/init.sql
-- =============================================================

CREATE DATABASE IF NOT EXISTS estudiantes_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'appuser'@'localhost' IDENTIFIED BY 'apppass';

GRANT ALL PRIVILEGES ON estudiantes_db.* TO 'appuser'@'localhost';

FLUSH PRIVILEGES;

-- Verificacion
SELECT 'Base de datos estudiantes_db lista para usar' AS estado;
