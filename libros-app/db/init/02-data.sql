INSERT INTO autores (nombre, apellido, nacionalidad) VALUES
('Gabriel',  'García Márquez', 'Colombia'),
('Isabel',   'Allende',        'Chile'),
('Jorge Luis','Borges',        'Argentina'),
('Mario',    'Vargas Llosa',   'Perú'),
('Julio',    'Cortázar',       'Argentina'),
('Miguel',   'de Cervantes',   'España');

INSERT INTO categorias (nombre) VALUES
('Novela'),
('Cuento'),
('Realismo mágico'),
('Clásicos'),
('Ensayo');

INSERT INTO libros (titulo, isbn, anio_publicacion, editorial, precio, stock, autor_id, categoria_id) VALUES
('Cien años de soledad',            '978-0-00-000001-1', 1967, 'Sudamericana',  45000.00, 12, 1, 3),
('El amor en los tiempos del cólera','978-0-00-000002-2', 1985, 'Oveja Negra',   42000.00,  8, 1, 1),
('Crónica de una muerte anunciada', '978-0-00-000003-3', 1981, 'La Oveja Negra',32000.00, 15, 1, 1),
('La casa de los espíritus',        '978-0-00-000004-4', 1982, 'Plaza & Janés', 48000.00, 10, 2, 3),
('Paula',                           '978-0-00-000005-5', 1994, 'Plaza & Janés', 39000.00,  6, 2, 1),
('Ficciones',                       '978-0-00-000006-6', 1944, 'Sur',           36000.00,  9, 3, 2),
('El Aleph',                        '978-0-00-000007-7', 1949, 'Losada',        34000.00,  7, 3, 2),
('La ciudad y los perros',          '978-0-00-000008-8', 1963, 'Seix Barral',   41000.00,  5, 4, 1),
('Rayuela',                         '978-0-00-000009-9', 1963, 'Sudamericana',  52000.00, 11, 5, 1),
('Don Quijote de la Mancha',        '978-0-00-000010-0', 1605, 'Juan de la Cuesta', 60000.00, 20, 6, 4);