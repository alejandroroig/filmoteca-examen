INSERT INTO pelicula (titulo, duracion)
SELECT v.titulo, v.duracion FROM (VALUES
    ('Luna de invierno', 89),
    ('Luna roja', 90),
    ('Tras la luna', 110),
    ('El faro', 80),
    ('Marea baja', 75),
    ('La última estación', 103),
    ('Horizonte azul', 115),
    ('El puente', 90),
    ('Niebla', 83),
    ('La isla', 98),
    ('Camino del sur', 120),
    ('El eco', 72),
    ('Puerto norte', 94),
    ('Mar abierto', 107),
    ('El jardín', 88),
    ('Viento de otoño', 100)) AS v(titulo, duracion)
WHERE NOT EXISTS (SELECT 1 FROM pelicula p WHERE p.titulo = v.titulo);

-- Ejercicio 3. Cuando hayas mapeado fichaTecnica en Pelicula,
-- descomenta las tres líneas siguientes y reinicia con el perfil dev.
-- UPDATE pelicula
-- SET ficha_tecnica = '{"idiomaOriginal":"es","color":false}'::jsonb
-- WHERE titulo = 'El faro';