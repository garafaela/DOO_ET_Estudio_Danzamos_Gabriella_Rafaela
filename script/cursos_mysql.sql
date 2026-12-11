DROP DATABASE IF EXISTS cursos;
CREATE DATABASE cursos CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE cursos;

-- Catálogo de tipos
CREATE TABLE tipo_curso (
    id_tipo      INT          NOT NULL,
    descripcion  VARCHAR(30)  NOT NULL,
    CONSTRAINT pk_tipo_curso PRIMARY KEY (id_tipo),
    CONSTRAINT uq_tipo_curso_descripcion UNIQUE (descripcion)
);
-- requiere_antideslizantes / duracion_sesion : sólo Curso Básico
-- incluye_barra / requiere_zapatillas_punta : sólo Curso Intermedio
-- incluye_prep_obra / duracion_ciclo : sólo Curso Avanzado

CREATE TABLE profesor (
	rut_profe		VARCHAR(9) NOT NULL,
    nombre_profe	VARCHAR(80) NOT NULL,
    telefono_profe	INT 		NOT NULL,
    
    CONSTRAINT pk_profesor PRIMARY KEY (rut_profe),
    CONSTRAINT ck_profesor_telefono CHECK (telefono_profe BETWEEN 100000000 AND 999999999)
);

CREATE TABLE curso (
    id                INT           NOT NULL AUTO_INCREMENT,
    id_tipo           INT           NOT NULL,
    codigo_curso      VARCHAR(7)   NOT NULL,
	nombre_curso      VARCHAR(50)   NOT NULL,    
    dia_curso		  VARCHAR(12)   NOT NULL,
	hora_inicio		  VARCHAR(5)   NOT NULL,
	cupos_totales     INT           NOT NULL,
	cupos_ocupados    INT           NOT NULL,
    estado			  VARCHAR(12)   NOT NULL,
    rut_profesor	  VARCHAR(9)	NOT NULL,
	requiere_antideslizantes	BOOLEAN	NULL,
    duracion_sesion    			INT 	NULL,
    incluye_barra	  			BOOLEAN	NULL,
    requiere_zapatillas_punta 	BOOLEAN NULL,
    incluye_prep_obra			BOOLEAN NULL,
    duracion_ciclo   			INT 	NULL,

    CONSTRAINT pk_curso PRIMARY KEY (id),
    CONSTRAINT fk_curso_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_curso (id_tipo),
    CONSTRAINT fk_curso_profesor FOREIGN KEY (rut_profesor) REFERENCES profesor (rut_profe),
    CONSTRAINT uq_curso_codigo UNIQUE (codigo_curso),
    CONSTRAINT ck_curso_cupos_totales CHECK (cupos_totales BETWEEN 1 AND 50),
	CONSTRAINT ck_curso_cupos_ocupados CHECK (cupos_ocupados >= 0 AND cupos_ocupados <= cupos_totales),
    CONSTRAINT ck_curso_estado CHECK (estado IN ('Programado','En Curso','Finalizado','Cancelado')),
    CONSTRAINT ck_curso_duracion_sesion CHECK (duracion_sesion IN (60,120)),
    CONSTRAINT ck_curso_duracion_ciclo CHECK (duracion_ciclo IN (4,8,12))
);

-- Datos iniciales
INSERT INTO tipo_curso (id_tipo, descripcion) VALUES 
(1, 'Curso Básico'),
(2, 'Curso Intermedio'),
(3, 'Curso Avanzado');

INSERT INTO profesor (rut_profe,nombre_profe,telefono_profe) VALUES 
('265832288','Gaby Rafaela',933004630),
('12345678K','Eric Danzarín',922224444),
('198765430','Amanda La Queen',912345678);

INSERT INTO curso (id_tipo,codigo_curso,nombre_curso,dia_curso,hora_inicio,cupos_totales,cupos_ocupados,estado,rut_profesor,requiere_antideslizantes, duracion_sesion,incluye_barra,requiere_zapatillas_punta,incluye_prep_obra,duracion_ciclo) VALUES
(1, 'CED-001', 'Iniciación en Ballet', 'Miércoles', '18:00', 20, 12, 'Programado', '265832288', FALSE, 60, NULL, NULL, NULL, NULL),
(1, 'CED-002', 'Fundamentos de Ballet Clásico', 'Jueves', '19:00', 25, 25, 'En Curso', '12345678K', TRUE, 120, NULL, NULL, NULL, NULL),
(1, 'CED-003', 'Postura y Elongación', 'Viernes', '17:30', 18, 10, 'Finalizado', '198765430', FALSE, 60, NULL, NULL, NULL, NULL),
(2, 'CED-004', 'Técnica y Giros Intermedios', 'Miércoles', '18:30', 16, 9, 'Programado', '12345678K', NULL, NULL, FALSE, TRUE, NULL, NULL),
(2, 'CED-005', 'Control Corporal y Estilo', 'Sábado', '19:30', 15, 14, 'En Curso', '198765430', NULL, NULL, TRUE, FALSE, NULL, NULL),
(2, 'CED-006', 'Combinaciones Coreográficas I', 'Domingo', '11:00', 20, 8, 'Cancelado', '265832288', NULL, NULL, FALSE, TRUE, NULL, NULL),
(3, 'CED-007', 'Montaje Escénico Avanzado', 'Jueves', '20:00', 12, 6, 'Programado', '198765430', NULL, NULL, NULL, NULL, TRUE, 12),
(3, 'CED-008', 'Interpretación y Ensamble', 'Viernes', '19:30', 14, 11, 'En Curso', '265832288', NULL, NULL, NULL, NULL, TRUE, 8),
(3, 'CED-009', 'Laboratorio Coreográfico Pro', 'Domingo', '13:00', 10, 10, 'Finalizado', '12345678K', NULL, NULL, NULL, NULL, FALSE, 4);