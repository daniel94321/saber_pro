-- SQL script generated from the uploaded Excel

CREATE DATABASE IF NOT EXISTS saberpro_db;
USE saberpro_db;

CREATE TABLE `inscritos_examen_aplicación_exa` (
  id INT PRIMARY KEY AUTO_INCREMENT,
  `tipo_documento` VARCHAR(255),
  `número_de_documento` DOUBLE,
  `primer_apellido` VARCHAR(255),
  `segundo_apellido` DOUBLE,
  `primer_nombre` DOUBLE,
  `segundo_nombre` DOUBLE,
  `correo_electrónico` DOUBLE,
  `número_telefónico` DOUBLE,
  `número_de_registro` VARCHAR(255),
  `puntaje` VARCHAR(255),
  `saber_pro_puntaje_nivel` VARCHAR(255),
  `comunicación_escrita` DOUBLE,
  `comunicación_escrita_nivel` VARCHAR(255),
  `razonamiento_cuantitativo` DOUBLE,
  `razonamiento_cuantitativo_nivel` VARCHAR(255),
  `lectura_crítica` DOUBLE,
  `lectura_crítica_nivel` VARCHAR(255),
  `competencias
ciudadanas` DOUBLE,
  `competencias
ciudadanas_nivel` VARCHAR(255),
  `inglés` DOUBLE,
  `inglés_nivel` VARCHAR(255),
  `formulación_de_proyectos
de_ingeniería` DOUBLE,
  `formulación_de_proyectos
de_ingeniería_nivel` VARCHAR(255),
  `pensamiento_científico__
matemáticas_y_estadística` DOUBLE,
  `pensamiento_científico__
matemáticas_y_estadística_nivel` VARCHAR(255),
  `diseño_de_software` DOUBLE,
  `diseño_de_software_nivel` VARCHAR(255),
  `nivel_ingles` VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `inscritos_examen_aplicación_exa` (`tipo_documento`, `número_de_documento`, `primer_apellido`, `segundo_apellido`, `primer_nombre`, `segundo_nombre`, `correo_electrónico`, `número_telefónico`, `número_de_registro`, `puntaje`, `saber_pro_puntaje_nivel`, `comunicación_escrita`, `comunicación_escrita_nivel`, `razonamiento_cuantitativo`, `razonamiento_cuantitativo_nivel`, `lectura_crítica`, `lectura_crítica_nivel`, `competencias
ciudadanas`, `competencias
ciudadanas_nivel`, `inglés`, `inglés_nivel`, `formulación_de_proyectos
de_ingeniería`, `formulación_de_proyectos
de_ingeniería_nivel`, `pensamiento_científico__
matemáticas_y_estadística`, `pensamiento_científico__
matemáticas_y_estadística_nivel`, `diseño_de_software`, `diseño_de_software_nivel`, `nivel_ingles`) VALUES ('CC', NULL, 'BARBOSA', NULL, NULL, NULL, NULL, NULL, 'EK20183007722', 200, 'Nivel 4', 128.0, 'Nivel 2', 182.0, 'Nivel 3', 202.0, 'Nivel 4', 206.0, 'Nivel 4', 183.0, 'Nivel 3', 185.0, 'Nivel 3', 160.0, 'Nivel 3', 197.0, 'Nivel 4', 'B1');

INSERT INTO `inscritos_examen_aplicación_exa` (`tipo_documento`, `número_de_documento`, `primer_apellido`, `segundo_apellido`, `primer_nombre`, `segundo_nombre`, `correo_electrónico`, `número_telefónico`, `número_de_registro`, `puntaje`, `saber_pro_puntaje_nivel`, `comunicación_escrita`, `comunicación_escrita_nivel`, `razonamiento_cuantitativo`, `razonamiento_cuantitativo_nivel`, `lectura_crítica`, `lectura_crítica_nivel`, `competencias
ciudadanas`, `competencias
ciudadanas_nivel`, `inglés`, `inglés_nivel`, `formulación_de_proyectos
de_ingeniería`, `formulación_de_proyectos
de_ingeniería_nivel`, `pensamiento_científico__
matemáticas_y_estadística`, `pensamiento_científico__
matemáticas_y_estadística_nivel`, `diseño_de_software`, `diseño_de_software_nivel`, `nivel_ingles`) VALUES ('CC', NULL, 'QUINTERO', NULL, NULL, NULL, NULL, NULL, 'EK20183140703', 165, 'Nivel 3', 125.0, 'Nivel 1', 151.0, 'Nivel 2', 179.0, 'Nivel 3', 163.0, 'Nivel 3', 205.0, 'Nivel 4', 182.0, 'Nivel 3', 144.0, 'Nivel 2', 136.0, 'Nivel 2', 'B2');

INSERT INTO `inscritos_examen_aplicación_exa` (`tipo_documento`, `número_de_documento`, `primer_apellido`, `segundo_apellido`, `primer_nombre`, `segundo_nombre`, `correo_electrónico`, `número_telefónico`, `número_de_registro`, `puntaje`, `saber_pro_puntaje_nivel`, `comunicación_escrita`, `comunicación_escrita_nivel`, `razonamiento_cuantitativo`, `razonamiento_cuantitativo_nivel`, `lectura_crítica`, `lectura_crítica_nivel`, `competencias
ciudadanas`, `competencias
ciudadanas_nivel`, `inglés`, `inglés_nivel`, `formulación_de_proyectos
de_ingeniería`, `formulación_de_proyectos
de_ingeniería_nivel`, `pensamiento_científico__
matemáticas_y_estadística`, `pensamiento_científico__
matemáticas_y_estadística_nivel`, `diseño_de_software`, `diseño_de_software_nivel`, `nivel_ingles`) VALUES ('CC', NULL, 'PARRA', NULL, NULL, NULL, NULL, NULL, 'EK20183040545', 164, 'Nivel 3', 159.0, 'Nivel 3', 172.0, 'Nivel 3', 182.0, 'Nivel 3', 142.0, 'Nivel 2', 165.0, 'Nivel 3', 167.0, 'Nivel 3', 132.0, 'Nivel 2', 148.0, 'Nivel 2', 'A2');

INSERT INTO `inscritos_examen_aplicación_exa` (`tipo_documento`, `número_de_documento`, `primer_apellido`, `segundo_apellido`, `primer_nombre`, `segundo_nombre`, `correo_electrónico`, `número_telefónico`, `número_de_registro`, `puntaje`, `saber_pro_puntaje_nivel`, `comunicación_escrita`, `comunicación_escrita_nivel`, `razonamiento_cuantitativo`, `razonamiento_cuantitativo_nivel`, `lectura_crítica`, `lectura_crítica_nivel`, `competencias
ciudadanas`, `competencias
ciudadanas_nivel`, `inglés`, `inglés_nivel`, `formulación_de_proyectos
de_ingeniería`, `formulación_de_proyectos
de_ingeniería_nivel`, `pensamiento_científico__
matemáticas_y_estadística`, `pensamiento_científico__
matemáticas_y_estadística_nivel`, `diseño_de_software`, `diseño_de_software_nivel`, `nivel_ingles`) VALUES ('CC', NULL, 'ANAYA', NULL, NULL, NULL, NULL, NULL, 'EK20183025381', 160, 'Nivel 3', 146.0, 'Nivel 2', 199.0, 'Nivel 4', 157.0, 'Nivel 3', 149.0, 'Nivel 2', 147.0, 'Nivel 2', 174.0, 'Nivel 3', 127.0, 'Nivel 2', 171.0, 'Nivel 3', 'A2');

INSERT INTO `inscritos_examen_aplicación_exa` (`tipo_documento`, `número_de_documento`, `primer_apellido`, `segundo_apellido`, `primer_nombre`, `segundo_nombre`, `correo_electrónico`, `número_telefónico`, `número_de_registro`, `puntaje`, `saber_pro_puntaje_nivel`, `comunicación_escrita`, `comunicación_escrita_nivel`, `razonamiento_cuantitativo`, `razonamiento_cuantitativo_nivel`, `lectura_crítica`, `lectura_crítica_nivel`, `competencias
ciudadanas`, `competencias
ciudadanas_nivel`, `inglés`, `inglés_nivel`, `formulación_de_proyectos
de_ingeniería`, `formulación_de_proyectos
de_ingeniería_nivel`, `pensamiento_científico__
matemáticas_y_estadística`, `pensamiento_científico__
matemáticas_y_estadística_nivel`, `diseño_de_software`, `diseño_de_software_nivel`, `nivel_ingles`) VALUES ('CC', NULL, 'FLOR', NULL, NULL, NULL, NULL, NULL, 'EK20183025335', 160, 'Nivel 3', 198.0, 'Nivel 4', 153.0, 'Nivel 2', 147.0, 'Nivel 2', 157.0, 'Nivel 3', 146.0, 'Nivel 2', 168.0, 'Nivel 3', 114.0, 'Nivel 1', 160.0, 'Nivel 3', 'A2');



CREATE TABLE IF NOT EXISTS roles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

-- Insertar roles básicos
INSERT INTO roles (nombre)
VALUES ('COORDINACION'), ('ESTUDIANTE');

-- Tabla de usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    enabled BOOLEAN DEFAULT TRUE,
    rol_id INT,
    FOREIGN KEY (rol_id) REFERENCES roles(id)
);

-- CONTRASEÑAS ENCRIPTADAS CON BCrypt: "1234"
-- Puedes generar otras si lo necesitas

INSERT INTO usuarios (username, password, rol_id)
VALUES
('coordinacion', '$2a$10$TKh8H1.PQ56qX5lvg1GUUniZpmjHfluKQ0egnEe0pSg6uF0qSAq0e', 1),
('estudiante', '$2a$10$TKh8H1.PQ56qX5lvg1GUUniZpmjHfluKQ0egnEe0pSg6uF0qSAq0e', 2);