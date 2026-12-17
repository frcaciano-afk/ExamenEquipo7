CREATE DATABASE IF NOT EXISTS motorsur
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE motorsur;

CREATE TABLE IF NOT EXISTS propietario (
                                           id_propietario INT AUTO_INCREMENT PRIMARY KEY,
                                           rut VARCHAR(15) NOT NULL UNIQUE,
    nombre VARCHAR(120) NOT NULL,
    telefono VARCHAR(30),
    correo VARCHAR(120)
    );

CREATE TABLE IF NOT EXISTS vehiculo (
                                        id_vehiculo INT AUTO_INCREMENT PRIMARY KEY,
                                        patente VARCHAR(15) NOT NULL UNIQUE,
    marca VARCHAR(60) NOT NULL,
    modelo VARCHAR(60) NOT NULL,
    anio INT NOT NULL,
    tipo_vehiculo VARCHAR(40) NOT NULL,
    id_propietario INT NOT NULL,
    CONSTRAINT fk_vehiculo_propietario
    FOREIGN KEY (id_propietario) REFERENCES propietario(id_propietario)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
    );