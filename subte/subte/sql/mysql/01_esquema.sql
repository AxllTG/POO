-- Ejecutar con una cuenta con permisos de creación. No borra datos existentes.
CREATE DATABASE IF NOT EXISTS subte CHARACTER SET utf8mb4 COLLATE utf8mb4_bin;
USE subte;
CREATE TABLE IF NOT EXISTS linea (
    codigo VARCHAR(16) NOT NULL PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS estacion (
    codigo VARCHAR(16) NOT NULL PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    codigo_linea VARCHAR(16) NOT NULL,
    CONSTRAINT fk_estacion_linea FOREIGN KEY (codigo_linea) REFERENCES linea(codigo)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS tramo (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    codigo_estacion1 VARCHAR(16) NOT NULL,
    codigo_estacion2 VARCHAR(16) NOT NULL,
    tiempo INT NOT NULL,
    tipo INT NOT NULL,
    CONSTRAINT fk_tramo_origen FOREIGN KEY (codigo_estacion1) REFERENCES estacion(codigo),
    CONSTRAINT fk_tramo_destino FOREIGN KEY (codigo_estacion2) REFERENCES estacion(codigo)
) ENGINE=InnoDB;
-- tipo se conserva como entero, sin reinterpretar ni imponer una enumeración nueva.
