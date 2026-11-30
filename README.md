# Filmoteca · Práctico de AD y PSP

Lee `ENUNCIADO.md` para conocer los ejercicios y los requisitos de entrega. Ejecuta los comandos de esta guía desde la carpeta que contiene `pom.xml`. Para trabajar necesitas un JDK, Docker con Compose y el motor de Docker en marcha.

## 1. Comprueba qué JDK utiliza Maven

Abre el proyecto Maven en IntelliJ con JDK 21. Para los comandos de terminal, comprueba la línea `Java version` de la salida del wrapper. La compilación del proyecto se ha probado con JDK 21.0.12 y 25.0.2. La opción `release 21` del compilador indica la versión objetivo.

| Comprobación | Windows (PowerShell) | Linux (Bash) |
|---|---|---|
| JDK que utiliza Maven | `.\mvnw.cmd -version` | `sh mvnw -version` |
| Versión del motor Docker | `docker info --format '{{.ServerVersion}}'` | `docker info --format '{{.ServerVersion}}'` |

### Cambiar JAVA_HOME solo en la terminal actual

Si Maven ya utiliza el JDK previsto, pasa al apartado 2. Si necesitas cambiarlo, selecciona la carpeta del JDK que contiene `bin`. El cambio se aplica a esa terminal y a los procesos que arranques desde ella. Al cerrarla recuperarás la configuración habitual.

**Windows · PowerShell**

Lista los JDK instalados por IntelliJ y ajusta el nombre del ejemplo al que aparezca en tu equipo. Si el JDK está instalado en otra ubicación, usa su ruta completa.

```powershell
Get-ChildItem "$env:USERPROFILE\.jdks" -Directory
$env:JAVA_HOME = "$env:USERPROFILE\.jdks\ms-21.0.12"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
.\mvnw.cmd -version
```

**Linux · Bash**

Localiza el ejecutable del compilador. Elige una de las rutas mostradas y sustituye la de la segunda línea si es diferente en tu equipo.

```bash
find -L /usr/lib/jvm "$HOME/.jdks" -path '*/bin/javac' -type f 2>/dev/null
export JAVA_HOME="/usr/lib/jvm/java-21-openjdk-amd64"
export PATH="$JAVA_HOME/bin:$PATH"
sh mvnw -version
```

## 2. Compila y arranca la aplicación

| Orden | Windows (PowerShell) | Linux (Bash) |
|---|---|---|
| 1. Compilar la aplicación y las pruebas | `.\mvnw.cmd clean test-compile` | `sh mvnw clean test-compile` |
| 2. Iniciar PostgreSQL | `docker compose up -d --wait` | `docker compose up -d --wait` |
| 3. Comprobar el servicio | `docker compose ps` | `docker compose ps` |
| 4. Arrancar Spring con el perfil de desarrollo | `.\mvnw.cmd "-Dspring-boot.run.profiles=dev" spring-boot:run` | `sh mvnw -Dspring-boot.run.profiles=dev spring-boot:run` |

La compilación debe terminar con `BUILD SUCCESS`. El servicio `db` debe aparecer como `healthy`, con PostgreSQL disponible en `localhost:55432`. Espera a que Spring muestre `Started FilmotecaApplication`. También puedes ejecutar `FilmotecaApplication` desde IntelliJ con el perfil activo `dev`.

## 3. Comprueba la API

Deja Spring en ejecución y abre una **segunda terminal**. También puedes hacer las peticiones desde `filmoteca.http` en IntelliJ. Las cuentas del ejercicio son `ana` (LECTOR) y `leo` (PROGRAMADOR). Ambas usan la contraseña `cine123`.

**Windows · PowerShell**

```powershell
$base = 'http://localhost:8080/api/v1'
$catalogo = Invoke-RestMethod "$base/peliculas?titulo=LUNA"
$catalogo.totalElements
$catalogo.content | Format-Table id, titulo, duracion

function Get-TokenFilmoteca($usuario) {
    $body = @{ username = $usuario; password = 'cine123' } | ConvertTo-Json
    (Invoke-RestMethod -Method Post -Uri "$base/auth/login" `
        -ContentType 'application/json' -Body $body).accessToken
}

$ana = Get-TokenFilmoteca 'ana'
$leo = Get-TokenFilmoteca 'leo'
Invoke-RestMethod "$base/auth/me" -Headers @{ Authorization = "Bearer $ana" }
Invoke-RestMethod "$base/auth/me" -Headers @{ Authorization = "Bearer $leo" }
curl.exe -s -o NUL -w '%{http_code}\n' "$base/auth/me"
```

**Linux · Bash** (con curl y Python 3)

```bash
base='http://localhost:8080/api/v1'
curl -fsS "$base/peliculas?titulo=LUNA" | python3 -m json.tool

token_filmoteca() {
    curl -fsS -X POST "$base/auth/login" \
        -H 'Content-Type: application/json' \
        -d "{\"username\":\"$1\",\"password\":\"cine123\"}" |
        python3 -c 'import json,sys; print(json.load(sys.stdin)["accessToken"])'
}

ana=$(token_filmoteca ana)
leo=$(token_filmoteca leo)
curl -fsS "$base/auth/me" -H "Authorization: Bearer $ana" | python3 -m json.tool
curl -fsS "$base/auth/me" -H "Authorization: Bearer $leo" | python3 -m json.tool
curl -s -o /dev/null -w '%{http_code}\n' "$base/auth/me"
```

| Petición | Resultado esperado con los datos iniciales |
|---|---|
| Buscar `LUNA` | Tres coincidencias: Luna de invierno (89 min), Luna roja (90 min) y Tras la luna (110 min). |
| Consultar el perfil con token | Ana tiene el rol LECTOR y Leo tiene el rol PROGRAMADOR. |
| Consultar el perfil sin token | HTTP 401. |

## Pruebas

Desde la carpeta del pom, con Docker en marcha, ejecuta `.\mvnw.cmd test` en PowerShell o `sh mvnw test` en Linux. Testcontainers prepara PostgreSQL automáticamente. Para el ensayo sin red, ejecuta la suite una vez con conexión y después repite con la opción Maven -o.
