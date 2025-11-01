-- =============================================================================
-- Script de Datos de Prueba - Clean Architecture University
-- =============================================================================
-- Fecha: 2025-10-30
-- Descripción: Script con datos de prueba para el sistema de matrícula universitaria
-- Base de Datos: PostgreSQL
-- Nota: Ejecutar después de init.sql
-- =============================================================================

-- =============================================================================
-- INSERCIÓN DE ESTUDIANTES
-- =============================================================================
INSERT INTO estudiante (nombre, apellido, tipo_documento_id, documento_identidad, email, telefono, fecha_nacimiento, direccion, activo) VALUES
('Juan Carlos', 'Pérez García', '1', '72345678', 'juan.perez@university.edu.pe', '987654321', '2003-05-15', 'Av. Los Pinos 123, Lima', TRUE),
('María Elena', 'González López', '1', '73456789', 'maria.gonzalez@university.edu.pe', '987654322', '2004-08-20', 'Jr. Las Flores 456, Lima', TRUE),
('Carlos Alberto', 'Rodríguez Sánchez', '1', '74567890', 'carlos.rodriguez@university.edu.pe', '987654323', '2003-12-10', 'Calle Los Robles 789, Lima', TRUE),
('Ana Lucía', 'Martínez Torres', '1', '75678901', 'ana.martinez@university.edu.pe', '987654324', '2004-03-25', 'Av. Principal 234, Callao', TRUE),
('Pedro José', 'Fernández Díaz', '1', '76789012', 'pedro.fernandez@university.edu.pe', '987654325', '2003-07-18', 'Jr. Comercio 567, Lima', TRUE),
('Laura Patricia', 'Sánchez Morales', '1', '77890123', 'laura.sanchez@university.edu.pe', '987654326', '2004-11-05', 'Calle Industrial 890, Lima', TRUE),
('Diego Fernando', 'López Ramírez', '1', '78901234', 'diego.lopez@university.edu.pe', '987654327', '2003-09-22', 'Av. Universitaria 345, Lima', TRUE),
('Carmen Rosa', 'Torres Vargas', '1', '79012345', 'carmen.torres@university.edu.pe', '987654328', '2004-01-30', 'Jr. Progreso 678, Callao', TRUE),
('Roberto Miguel', 'Vega Castro', '2', '123456789', 'roberto.vega@university.edu.pe', '987654329', '2003-06-14', 'Calle San Martín 901, Lima', TRUE),
('Sofía Isabel', 'Reyes Mendoza', '3', 'A12345678', 'sofia.reyes@university.edu.pe', '987654330', '2004-04-08', 'Av. Benavides 234, Lima', TRUE);

-- =============================================================================
-- INSERCIÓN DE PROFESORES
-- =============================================================================
INSERT INTO profesor (nombre, apellido, tipo_documento_id, documento_identidad, email, telefono, especialidad, titulo_academico, activo) VALUES
('Jorge Luis', 'Mamani Silva', '1', '42345678', 'jorge.mamani@university.edu.pe', '998765432', 'Matemáticas Aplicadas', 'Doctor en Matemáticas', TRUE),
('Rosa María', 'Quispe Torres', '1', '43456789', 'rosa.quispe@university.edu.pe', '998765433', 'Ingeniería de Software', 'Magíster en Ingeniería de Sistemas', TRUE),
('Alberto', 'Chávez Ramos', '1', '44567890', 'alberto.chavez@university.edu.pe', '998765434', 'Bases de Datos', 'Doctor en Ciencias de la Computación', TRUE),
('Patricia', 'Huamán López', '1', '45678901', 'patricia.huaman@university.edu.pe', '998765435', 'Redes y Comunicaciones', 'Magíster en Telecomunicaciones', TRUE),
('Miguel Ángel', 'Flores Vargas', '1', '46789012', 'miguel.flores@university.edu.pe', '998765436', 'Programación', 'Magíster en Ingeniería de Software', TRUE),
('Carmen Julia', 'Soto Mendoza', '1', '47890123', 'carmen.soto@university.edu.pe', '998765437', 'Inteligencia Artificial', 'Doctora en Inteligencia Artificial', TRUE),
('Fernando', 'Castro Ríos', '1', '48901234', 'fernando.castro@university.edu.pe', '998765438', 'Arquitectura de Software', 'Magíster en Ingeniería de Software', TRUE),
('Gloria', 'Paredes Gómez', '1', '49012345', 'gloria.paredes@university.edu.pe', '998765439', 'Gestión de Proyectos', 'MBA - Maestría en Administración', TRUE),
('Raúl Eduardo', 'Morales Pérez', '2', '987654321', 'raul.morales@university.edu.pe', '998765440', 'Seguridad Informática', 'Magíster en Ciberseguridad', TRUE),
('Beatriz', 'Gutiérrez Luna', '3', 'B98765432', 'beatriz.gutierrez@university.edu.pe', '998765441', 'Análisis de Datos', 'Doctora en Estadística', TRUE);

-- =============================================================================
-- INSERCIÓN DE FACULTADES
-- =============================================================================
INSERT INTO facultad (nombre, descripcion, ubicacion, decano, activo) VALUES
('Facultad de Ingeniería', 'Facultad dedicada a la formación de ingenieros en diversas especialidades', 'Edificio A - Piso 1', 'Dr. Ricardo Mendoza Silva', TRUE),
('Facultad de Ciencias', 'Facultad de ciencias básicas y aplicadas', 'Edificio B - Piso 1', 'Dra. Teresa Vásquez Rojas', TRUE),
('Facultad de Administración', 'Facultad de ciencias administrativas y empresariales', 'Edificio C - Piso 1', 'Mg. Carlos Ramos Torres', TRUE),
('Facultad de Educación', 'Facultad dedicada a la formación de educadores', 'Edificio D - Piso 1', 'Dr. Luis Castillo Pérez', TRUE);

-- =============================================================================
-- INSERCIÓN DE CARRERAS
-- =============================================================================
INSERT INTO carrera (facultad_id, nombre, descripcion, duracion_semestres, titulo_otorgado, activo) VALUES
(1, 'Ingeniería de Sistemas', 'Carrera enfocada en el desarrollo de sistemas informáticos y soluciones tecnológicas', 10, 'Ingeniero de Sistemas', TRUE),
(1, 'Ingeniería Industrial', 'Carrera orientada a la optimización de procesos y gestión de operaciones', 10, 'Ingeniero Industrial', TRUE),
(1, 'Ingeniería Civil', 'Carrera dedicada al diseño y construcción de infraestructura', 10, 'Ingeniero Civil', TRUE),
(2, 'Matemática', 'Carrera de ciencias exactas aplicadas', 10, 'Licenciado en Matemática', TRUE),
(2, 'Física', 'Carrera de física teórica y aplicada', 10, 'Licenciado en Física', TRUE),
(3, 'Administración de Empresas', 'Carrera de gestión y dirección empresarial', 10, 'Licenciado en Administración', TRUE),
(4, 'Educación Inicial', 'Formación de docentes para educación inicial', 10, 'Licenciado en Educación Inicial', TRUE);

-- =============================================================================
-- INSERCIÓN DE CURSOS
-- =============================================================================
INSERT INTO curso (carrera_id, codigo, nombre, descripcion, creditos, nivel_semestre, activo) VALUES
-- Cursos de Ingeniería de Sistemas (carrera_id = 1)
(1, 'IS-101', 'Introducción a la Programación', 'Fundamentos de programación y algoritmos', 4, 1, TRUE),
(1, 'IS-102', 'Matemática Básica', 'Álgebra y geometría analítica', 4, 1, TRUE),
(1, 'IS-201', 'Programación Orientada a Objetos', 'POO con Java', 5, 2, TRUE),
(1, 'IS-202', 'Estructuras de Datos', 'Listas, pilas, colas, árboles y grafos', 5, 2, TRUE),
(1, 'IS-301', 'Bases de Datos I', 'Diseño y modelado de bases de datos relacionales', 4, 3, TRUE),
(1, 'IS-302', 'Desarrollo Web', 'Desarrollo de aplicaciones web con HTML, CSS, JavaScript', 4, 3, TRUE),
(1, 'IS-401', 'Bases de Datos II', 'Administración y optimización de bases de datos', 4, 4, TRUE),
(1, 'IS-402', 'Ingeniería de Software I', 'Metodologías de desarrollo de software', 5, 4, TRUE),
(1, 'IS-501', 'Arquitectura de Software', 'Patrones y principios de arquitectura limpia', 5, 5, TRUE),
(1, 'IS-502', 'Inteligencia Artificial', 'Fundamentos de IA y machine learning', 4, 5, TRUE),
(1, 'IS-601', 'Gestión de Proyectos', 'Gestión ágil de proyectos de software', 4, 6, TRUE),
(1, 'IS-602', 'Seguridad Informática', 'Principios de seguridad y ciberseguridad', 4, 6, TRUE),

-- Cursos de Ingeniería Industrial (carrera_id = 2)
(2, 'II-101', 'Introducción a la Ingeniería Industrial', 'Fundamentos de ingeniería industrial', 3, 1, TRUE),
(2, 'II-201', 'Gestión de Operaciones', 'Administración de operaciones y procesos', 4, 2, TRUE),
(2, 'II-301', 'Control de Calidad', 'Sistemas de gestión de calidad', 4, 3, TRUE),

-- Cursos de Matemática (carrera_id = 4)
(4, 'MAT-101', 'Cálculo I', 'Cálculo diferencial', 5, 1, TRUE),
(4, 'MAT-102', 'Álgebra Lineal', 'Matrices y espacios vectoriales', 4, 1, TRUE),
(4, 'MAT-201', 'Cálculo II', 'Cálculo integral', 5, 2, TRUE),

-- Cursos de Administración (carrera_id = 6)
(6, 'ADM-101', 'Fundamentos de Administración', 'Principios básicos de administración', 3, 1, TRUE),
(6, 'ADM-201', 'Marketing', 'Estrategias de marketing empresarial', 4, 2, TRUE),
(6, 'ADM-301', 'Finanzas Corporativas', 'Gestión financiera empresarial', 4, 3, TRUE);

-- =============================================================================
-- INSERCIÓN DE PRERREQUISITOS
-- =============================================================================
INSERT INTO prerrequisito (curso_id, curso_req_id) VALUES
-- Programación Orientada a Objetos requiere Introducción a la Programación
(3, 1),
-- Estructuras de Datos requiere Introducción a la Programación
(4, 1),
-- Bases de Datos I requiere Programación Orientada a Objetos
(5, 3),
-- Desarrollo Web requiere Programación Orientada a Objetos
(6, 3),
-- Bases de Datos II requiere Bases de Datos I
(7, 5),
-- Ingeniería de Software I requiere Estructuras de Datos
(8, 4),
-- Arquitectura de Software requiere Ingeniería de Software I
(9, 8),
-- Inteligencia Artificial requiere Estructuras de Datos
(10, 4),
-- Cálculo II requiere Cálculo I
(18, 16);

-- =============================================================================
-- INSERCIÓN DE SECCIONES (Periodo 2025-1)
-- =============================================================================
INSERT INTO seccion (curso_id, profesor_id, codigo, capacidad_maxima, aula, horario, dias, periodo_academico, fecha_inicio, fecha_fin, activo) VALUES
-- Secciones de Introducción a la Programación
(1, 5, 'A', 30, 'LAB-101', '08:00-10:00', 'Lunes-Miércoles', '2025-1', '2025-03-10', '2025-07-15', TRUE),
(1, 5, 'B', 30, 'LAB-102', '10:00-12:00', 'Lunes-Miércoles', '2025-1', '2025-03-10', '2025-07-15', TRUE),

-- Secciones de Matemática Básica
(2, 1, 'A', 35, 'AULA-201', '14:00-16:00', 'Martes-Jueves', '2025-1', '2025-03-10', '2025-07-15', TRUE),

-- Secciones de Programación Orientada a Objetos
(3, 5, 'A', 28, 'LAB-103', '08:00-11:00', 'Martes-Jueves', '2025-1', '2025-03-10', '2025-07-15', TRUE),
(3, 2, 'B', 28, 'LAB-104', '14:00-17:00', 'Martes-Jueves', '2025-1', '2025-03-10', '2025-07-15', TRUE),

-- Secciones de Estructuras de Datos
(4, 2, 'A', 25, 'LAB-105', '08:00-11:00', 'Lunes-Miércoles', '2025-1', '2025-03-10', '2025-07-15', TRUE),

-- Secciones de Bases de Datos I
(5, 3, 'A', 30, 'LAB-201', '10:00-12:00', 'Lunes-Miércoles-Viernes', '2025-1', '2025-03-10', '2025-07-15', TRUE),
(5, 3, 'B', 30, 'LAB-202', '14:00-16:00', 'Lunes-Miércoles-Viernes', '2025-1', '2025-03-10', '2025-07-15', TRUE),

-- Secciones de Desarrollo Web
(6, 2, 'A', 30, 'LAB-203', '08:00-10:00', 'Martes-Jueves', '2025-1', '2025-03-10', '2025-07-15', TRUE),

-- Secciones de Bases de Datos II
(7, 3, 'A', 25, 'LAB-204', '14:00-16:00', 'Martes-Jueves', '2025-1', '2025-03-10', '2025-07-15', TRUE),

-- Secciones de Ingeniería de Software I
(8, 2, 'A', 28, 'AULA-301', '08:00-11:00', 'Lunes-Miércoles', '2025-1', '2025-03-10', '2025-07-15', TRUE),

-- Secciones de Arquitectura de Software
(9, 7, 'A', 25, 'LAB-301', '14:00-17:00', 'Martes-Jueves', '2025-1', '2025-03-10', '2025-07-15', TRUE),

-- Secciones de Inteligencia Artificial
(10, 6, 'A', 25, 'LAB-302', '08:00-10:00', 'Miércoles-Viernes', '2025-1', '2025-03-10', '2025-07-15', TRUE),

-- Secciones de Gestión de Proyectos
(11, 8, 'A', 30, 'AULA-302', '10:00-12:00', 'Martes-Jueves', '2025-1', '2025-03-10', '2025-07-15', TRUE),

-- Secciones de Seguridad Informática
(12, 9, 'A', 28, 'LAB-303', '14:00-16:00', 'Lunes-Miércoles', '2025-1', '2025-03-10', '2025-07-15', TRUE),

-- Secciones de Cálculo I
(16, 1, 'A', 35, 'AULA-401', '08:00-11:00', 'Lunes-Miércoles-Viernes', '2025-1', '2025-03-10', '2025-07-15', TRUE),

-- Secciones de Marketing
(20, 8, 'A', 30, 'AULA-501', '14:00-16:00', 'Martes-Jueves', '2025-1', '2025-03-10', '2025-07-15', TRUE);

-- =============================================================================
-- INSERCIÓN DE MATRÍCULAS
-- =============================================================================
INSERT INTO matricula (estudiante_id, seccion_id, fecha_matricula, estado, costo, moneda, metodo_pago) VALUES
-- Estudiante 1: Juan Carlos Pérez
(1, 1, '2025-02-15', 'PAGADO', 350.00, 'PEN', 'Transferencia Bancaria'),
(1, 3, '2025-02-15', 'PAGADO', 350.00, 'PEN', 'Transferencia Bancaria'),

-- Estudiante 2: María Elena González
(2, 1, '2025-02-16', 'PAGADO', 350.00, 'PEN', 'Tarjeta de Crédito'),
(2, 3, '2025-02-16', 'PAGADO', 350.00, 'PEN', 'Tarjeta de Crédito'),

-- Estudiante 3: Carlos Alberto Rodríguez
(3, 2, '2025-02-17', 'PAGADO', 350.00, 'PEN', 'Efectivo'),
(3, 3, '2025-02-17', 'PAGADO', 350.00, 'PEN', 'Efectivo'),

-- Estudiante 4: Ana Lucía Martínez
(4, 4, '2025-02-18', 'PAGADO', 400.00, 'PEN', 'Transferencia Bancaria'),
(4, 6, '2025-02-18', 'PAGADO', 350.00, 'PEN', 'Transferencia Bancaria'),

-- Estudiante 5: Pedro José Fernández
(5, 5, '2025-02-19', 'PAGADO', 400.00, 'PEN', 'Tarjeta de Débito'),
(5, 7, '2025-02-19', 'PAGADO', 350.00, 'PEN', 'Tarjeta de Débito'),

-- Estudiante 6: Laura Patricia Sánchez
(6, 6, '2025-02-20', 'PAGADO', 350.00, 'PEN', 'Transferencia Bancaria'),
(6, 8, '2025-02-20', 'PAGADO', 350.00, 'PEN', 'Transferencia Bancaria'),

-- Estudiante 7: Diego Fernando López
(7, 7, '2025-02-21', 'COMPLETADO', 350.00, 'PEN', 'Efectivo'),
(7, 9, '2025-02-21', 'COMPLETADO', 400.00, 'PEN', 'Efectivo'),

-- Estudiante 8: Carmen Rosa Torres
(8, 9, '2025-02-22', 'COMPLETADO', 400.00, 'PEN', 'Tarjeta de Crédito'),
(8, 10, '2025-02-22', 'COMPLETADO', 350.00, 'PEN', 'Tarjeta de Crédito'),

-- Estudiante 9: Roberto Miguel Vega (Carnet de Extranjería)
(9, 10, '2025-02-23', 'COMPLETADO', 350.00, 'PEN', 'Transferencia Bancaria'),
(9, 11, '2025-02-23', 'COMPLETADO', 350.00, 'PEN', 'Transferencia Bancaria'),

-- Estudiante 10: Sofía Isabel Reyes (Pasaporte)
(10, 1, '2025-02-24', 'PAGADO', 350.00, 'PEN', 'Tarjeta de Débito'),
(10, 3, '2025-02-24', 'PENDIENTE', 350.00, 'PEN', NULL);

-- =============================================================================
-- INSERCIÓN DE PAGOS
-- =============================================================================
INSERT INTO pago (matricula_id, fecha_pago, monto, metodo_pago, referencia, estado) VALUES
(1, '2025-02-15', 350.00, 'Transferencia Bancaria', 'TRF-20250215-001', 'PROCESADO'),
(2, '2025-02-15', 350.00, 'Transferencia Bancaria', 'TRF-20250215-002', 'PROCESADO'),
(3, '2025-02-16', 350.00, 'Tarjeta de Crédito', 'TC-20250216-001', 'PROCESADO'),
(4, '2025-02-16', 350.00, 'Tarjeta de Crédito', 'TC-20250216-002', 'PROCESADO'),
(5, '2025-02-17', 350.00, 'Efectivo', 'EF-20250217-001', 'PROCESADO'),
(6, '2025-02-17', 350.00, 'Efectivo', 'EF-20250217-002', 'PROCESADO'),
(7, '2025-02-18', 400.00, 'Transferencia Bancaria', 'TRF-20250218-001', 'PROCESADO'),
(8, '2025-02-18', 350.00, 'Transferencia Bancaria', 'TRF-20250218-002', 'PROCESADO'),
(9, '2025-02-19', 400.00, 'Tarjeta de Débito', 'TD-20250219-001', 'PROCESADO'),
(10, '2025-02-19', 350.00, 'Tarjeta de Débito', 'TD-20250219-002', 'PROCESADO'),
(11, '2025-02-20', 350.00, 'Transferencia Bancaria', 'TRF-20250220-001', 'PROCESADO'),
(12, '2025-02-20', 350.00, 'Transferencia Bancaria', 'TRF-20250220-002', 'PROCESADO'),
(13, '2025-02-21', 350.00, 'Efectivo', 'EF-20250221-001', 'PROCESADO'),
(14, '2025-02-21', 400.00, 'Efectivo', 'EF-20250221-002', 'PROCESADO'),
(15, '2025-02-22', 400.00, 'Tarjeta de Crédito', 'TC-20250222-001', 'PROCESADO'),
(16, '2025-02-22', 350.00, 'Tarjeta de Crédito', 'TC-20250222-002', 'PROCESADO'),
(17, '2025-02-23', 350.00, 'Transferencia Bancaria', 'TRF-20250223-001', 'PROCESADO'),
(18, '2025-02-23', 350.00, 'Transferencia Bancaria', 'TRF-20250223-002', 'PROCESADO'),
(19, '2025-02-24', 350.00, 'Tarjeta de Débito', 'TD-20250224-001', 'PROCESADO');

-- =============================================================================
-- INSERCIÓN DE CALIFICACIONES
-- =============================================================================
INSERT INTO calificacion (matricula_id, nota, observacion) VALUES
-- Calificaciones del semestre completado
(13, 16.50, 'Excelente desempeño en el curso'),
(14, 15.00, 'Buen rendimiento académico'),
(15, 17.00, 'Sobresaliente participación en clase'),
(16, 14.00, 'Cumplió con todos los requisitos'),
(17, 18.50, 'Destacado en proyectos y exámenes'),
(18, 16.00, 'Muy buen desempeño general'),

-- Calificaciones parciales (cursos en progreso)
(1, 14.50, 'Progreso satisfactorio'),
(3, 15.50, 'Buen avance en el curso'),
(5, 13.00, 'Necesita mejorar en algunas áreas'),
(7, 17.50, 'Excelente trabajo en laboratorios');

-- =============================================================================
-- FIN DEL SCRIPT
-- =============================================================================

-- =============================================================================
-- CONSULTAS DE VERIFICACIÓN (OPCIONAL)
-- =============================================================================
-- Descomentar las siguientes líneas para verificar los datos insertados

-- SELECT COUNT(*) AS total_estudiantes FROM estudiante;
-- SELECT COUNT(*) AS total_profesores FROM profesor;
-- SELECT COUNT(*) AS total_facultades FROM facultad;
-- SELECT COUNT(*) AS total_carreras FROM carrera;
-- SELECT COUNT(*) AS total_cursos FROM curso;
-- SELECT COUNT(*) AS total_secciones FROM seccion;
-- SELECT COUNT(*) AS total_matriculas FROM matricula;
-- SELECT COUNT(*) AS total_pagos FROM pago;
-- SELECT COUNT(*) AS total_calificaciones FROM calificacion;

-- Verificar las vistas creadas
-- SELECT * FROM v_matriculas LIMIT 10;
-- SELECT * FROM v_historial_academico WHERE estudiante_id = 1;
-- SELECT * FROM v_carga_academica_profesor WHERE profesor_id = 5;
-- SELECT * FROM v_estadisticas_matricula;

-- Verificar diferentes tipos de documento
-- SELECT nombre, apellido, tipo_documento, documento_identidad FROM estudiante WHERE tipo_documento != 'DNI';
-- SELECT nombre, apellido, tipo_documento, documento_identidad FROM profesor WHERE tipo_documento != 'DNI';
