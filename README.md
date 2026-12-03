# Filmoteca · Práctico de AD y PSP

Ejecuta los comandos desde la carpeta que contiene `pom.xml`.

## Antes del examen · Con conexión

1. Descarga Filmoteca desde <https://github.com/alejandroroig/filmoteca-examen> y tu copia de GameVault. Abre el `pom.xml` de Filmoteca como proyecto Maven en IntelliJ. En **Project Structure → Project → SDK**, selecciona **Microsoft OpenJDK 21**. Para instalarlo desde IntelliJ, pulsa **Download JDK**, elige **21** en *Version* y **Microsoft OpenJDK** en *Vendor*. Anota la ruta de instalación.
2. Configura también el JDK de la terminal. Maven utiliza `JAVA_HOME` para localizar el JDK y Bash busca comandos como `java` y `javac` en los directorios de `PATH`. Al colocar el directorio `bin` del JDK al principio, la terminal encuentra primero Java 21.

Ejecuta estas dos líneas **una sola vez**. Si IntelliJ ha instalado el JDK en otra carpeta, adapta la ruta de la primera línea.

```bash
echo 'export JAVA_HOME="$HOME/.jdks/ms-21.0.13.1"' >> ~/.bashrc
echo 'export PATH="$JAVA_HOME/bin:$PATH"' >> ~/.bashrc
```

Para aplicar los cambios en la terminal que ya tienes abierta, ejecuta `source`. Después comprueba que Maven muestra **Java 21** y la ruta del JDK elegido:

```bash
source ~/.bashrc
sh mvnw -version
```

3. Ejecuta las dos pruebas iniciales y arranca la aplicación. Esta primera ejecución prepara las dependencias de Maven y las imágenes de Docker para trabajar sin conexión.

```bash
sh mvnw clean test
docker compose up -d --wait
sh mvnw -Dspring-boot.run.profiles=dev spring-boot:run
```

4. Cuando aparezca `Started FilmotecaApplication`, abre `filmoteca.http` y pulsa ▶ junto a **Punto de partida · Catálogo inicial**. Debes obtener 5 películas en `content`, 16 en `totalElements` y 4 en `totalPages`. Detén Spring con **Ctrl+C**.

## Durante el examen · Sin conexión

Usa estos comandos según lo que quieras comprobar:

| Acción | Comando |
|---|---|
| Compilar el proyecto y las pruebas | `sh mvnw -o test-compile` |
| Ejecutar las pruebas desde cero | `sh mvnw -o clean test` |
| Iniciar PostgreSQL si está parado | `docker compose up -d --wait` |
| Arrancar Filmoteca con el perfil de desarrollo | `sh mvnw -o -Dspring-boot.run.profiles=dev spring-boot:run` |

Para probar la API, deja Spring en ejecución y pulsa ▶ junto a la petición de `filmoteca.http` que quieras lanzar. Para las peticiones con token, ejecuta primero el login de **Ana** (LECTOR) o **Leo** (PROGRAMADOR). Los dos usan `cine123`. Si caduca el token, repite el login.

Los bloques **Punto de partida** permiten comprobar el proyecto inicial. Los bloques **Ejercicio 1, 2 y 3** indican los resultados esperados a medida que completes el práctico.

## Ejercicio 3 · Actualizar la fichaTecnica de El faro

Cuando hayas mapeado el campo `fichaTecnica` de `Pelicula` como columna `jsonb`, copia esta sentencia **al final de `src/main/resources/data.sql`**, después de la carga de las películas:

```sql
UPDATE pelicula
SET ficha_tecnica = '{"idiomaOriginal": "es", "color": false}'::jsonb
WHERE titulo = 'El faro';
```

Durante la preparación del puesto ya se creó la fila de *El faro*. El `UPDATE` guarda las opciones en esa misma fila. Si Filmoteca está en ejecución, detenla con **Ctrl+C** y vuelve a arrancarla en modo offline:

```bash
sh mvnw -o -Dspring-boot.run.profiles=dev spring-boot:run
```

Al arrancar con el perfil `dev`, Hibernate actualiza la tabla según el mapeo y después Spring ejecuta `data.sql`. Una vez adaptado el DTO de respuesta, abre `filmoteca.http` y ejecuta la petición del **ejercicio 3**. En la película devuelta, comprueba que `fichaTecnica` es un objeto con la cadena `idiomaOriginal: "es"` y el booleano `color: false`.

## Entrega

Comprime la carpeta del proyecto Filmoteca en un fichero llamado **nombreapellido.zip**. Sustituye `nombreapellido` por tu nombre y apellido (por ejemplo, `anagarcia.zip`). Incluye el código, las pruebas y los ficheros del proyecto, también la carpeta oculta `.mvn/`. Puedes excluir las carpetas `target/`, `.idea/` y `.git/`.

Sube el ZIP a la **tarea correspondiente de Aules del módulo de Acceso a Datos**.
