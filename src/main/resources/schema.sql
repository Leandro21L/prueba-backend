-- Crear la base de datos (opcional, ya que createDatabaseIfNotExist=true lo hace)
CREATE DATABASE IF NOT EXISTS prueba_tecnica CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE prueba_tecnica;

-- Tabla de usuarios
CREATE TABLE IF NOT EXISTS users
(
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    username   VARCHAR(50)  NOT NULL UNIQUE,
    password   VARCHAR(100) NOT NULL,
    name       VARCHAR(100) NOT NULL,
    balance    DOUBLE       NOT NULL DEFAULT 0,
    created_at TIMESTAMP             DEFAULT CURRENT_TIMESTAMP
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4;

-- Tabla de intentos de retiro
CREATE TABLE IF NOT EXISTS withdrawal_attempts
(
    id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT      NOT NULL,
    date    DATETIME    NOT NULL,
    amount  DOUBLE      NOT NULL,
    status  VARCHAR(50) NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_status (status),
    INDEX idx_date (date)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4;

-- Datos iniciales
INSERT INTO users (username, password, name, balance)
VALUES ('usuario1', 'pass123', 'Juan Pérez', 5000000),
       ('usuario2', 'pass456', 'María García', 3000000),
       ('usuario3', 'pass789', 'Carlos López', 1000000)
ON DUPLICATE KEY UPDATE balance=balance;