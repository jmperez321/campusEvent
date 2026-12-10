-- Eventos iniciales (IDs generados: 1 a 4)
INSERT INTO events (title, description, location, start_date_time, end_date_time, status)
VALUES ('Taller de Spring Boot 3', 'Introducción práctica al desarrollo de APIs REST con Spring Boot y JPA.',
        'Laboratorio de Informática 1', '2026-12-15 10:00:00', '2026-12-15 13:00:00', 'PLANNED'),
       ('Conferencia de Inteligencia Artificial',
        'Aplicaciones actuales de modelos generativos en el desarrollo de software.', 'Salón de Actos',
        '2026-12-18 16:30:00', '2026-12-18 19:00:00', 'PLANNED'),
       ('Jornada de Ciberseguridad', 'Análisis de vulnerabilidades web y buenas prácticas OWASP.', 'Aula Magna',
        '2026-11-20 09:30:00', '2026-11-20 14:00:00', 'COMPLETED'),
       ('Torneo Universitario de Programación', 'Competición por equipos de algoritmia y resolución de problemas.',
        'Aulario Sur', '2026-12-22 10:00:00', '2026-12-22 18:00:00', 'CANCELLED');

-- Participantes iniciales (IDs generados: 1 a 4)
INSERT INTO participants (name, email)
VALUES ('Laura García', 'laura.garcia@campus.edu'),
       ('Carlos Martínez', 'carlos.martinez@campus.edu'),
       ('Elena Rodríguez', 'elena.rodriguez@campus.edu'),
       ('David López', 'david.lopez@campus.edu');

-- Inscripciones iniciales (IDs generados: 1 a 5)
INSERT INTO registrations (event_id, participant_id, registration_date, status)
VALUES (1, 1, '2026-12-01', 'REGISTERED'),
       (1, 2, '2026-12-02', 'REGISTERED'),
       (2, 1, '2026-12-03', 'REGISTERED'),
       (3, 3, '2026-11-10', 'ATTENDED'),
       (3, 4, '2026-11-12', 'CANCELLED');