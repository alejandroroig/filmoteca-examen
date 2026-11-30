# Filmoteca · Grupo 1

La filmoteca prepara un ciclo de sesiones cortas. Dispones del catálogo, el login, PostgreSQL y las pruebas de partida. Puedes consultar tu copia local de GameVault. Entrega el código fuente y las pruebas. El práctico vale 5 puntos por módulo y el tipo test otros 3.

## 1. Selección de películas · AD 1,5 · PSP 1

Amplía GET /api/v1/peliculas con el entero opcional duracionMax, inclusivo y combinable con título, paginación y ordenación. Aplica el filtro en base de datos. En la cartelera inicial hay 16 películas, 8 duran como máximo 90 minutos y 3 contienen «luna». Con titulo=LUNA, duracionMax=90, size=1 y sort=duracion,asc se obtienen dos coincidencias. En la página 0 aparece Luna de invierno (89) y en la 1 Luna roja (90). Adapta la prueba existente para comprobar una película en la página y dos en total (0,5 PSP).

## 2. Programación de proyecciones · AD 2,5 · PSP 3,5

Modela la relación en JPA. Una película admite varias proyecciones y cada proyección pertenece a una sola película. Crea DTO de entrada y salida. POST /api/v1/peliculas/{id}/proyecciones recibe {"sala":"Azul","plazas":24} y devuelve 201 con id generado, sala y plazas. GET sobre esa ruta es público y lista solo las proyecciones de la película. Para una película existente sin proyecciones devuelve una lista vacía.

Solo PROGRAMADOR puede crear. Sin token devuelve 401 y con un LECTOR devuelve 403. Una sala ausente, vacía o en blanco, o unas plazas ausentes, nulas o inferiores a uno dan 400. Con datos válidos y película inexistente devuelve 404. Las peticiones rechazadas deben dejar los datos intactos.

## 3. Accesibilidad · AD 1 · PSP 0,5

Almacena las opciones de accesibilidad de Pelicula en una columna PostgreSQL jsonb. Incorpora al fichero de datos iniciales los valores de Luna roja: {"subtitulos":true,"audiodescripcion":false}. Expón accesibilidad como objeto en el DTO que devuelve el catálogo.
