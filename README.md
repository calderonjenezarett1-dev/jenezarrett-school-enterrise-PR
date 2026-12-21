# JENEZARRETT SCHOOL ENTERPRISE PRO

Proyecto web de demostración con Java 17, Spring Boot, Maven y SQLite.

## Preparación en Windows 11
1. Instale JDK 17 y Apache Maven 3.9 o posterior.
2. Extraiga la carpeta completa del proyecto.
3. Ejecute `COMPILAR-WINDOWS.bat`.
4. Cuando termine correctamente, ejecute `INICIAR-WINDOWS.bat`.
5. Abra `http://localhost:8080`.

La base de datos local se guarda en `data/school.db`. La carpeta se crea
automáticamente al iniciar la aplicación.

## Módulos
Panel, estudiantes, profesores, cursos, asistencia, calificaciones, pagos y reportes.

## Estado y limitaciones
Este paquete incluye el código fuente y scripts de preparación para Windows 11.
No incluye todavía un instalador `.exe` ni un JAR compilado y probado. La
compilación debe verificarse en una computadora Windows con JDK 17 y Maven.

`localhost:8080` solo es accesible desde la computadora que ejecuta la app.
Para acceso desde otras computadoras se necesita configuración de red local.

## Antes de usar con datos reales
Esta versión es una base de demostración, no un sistema listo para datos reales.
Añada autenticación segura, roles, protección CSRF, validación adicional,
auditoría, copias de seguridad, HTTPS, pruebas y revisión de privacidad.


## Módulo inicial de licencias (prototipo)
Se añadió `/api/licenses`:
- `POST /api/licenses`: crea licencia. JSON: `schoolName`, `contactEmail`,
  `plan` (`BASICA`, `PROFESIONAL` o `EMPRESARIAL`) y `expiresOn` (`AAAA-MM-DD`).
- `GET /api/licenses`: lista metadatos de licencias.
- `POST /api/licenses/{id}/deactivate`: desactiva una licencia.
La clave completa se devuelve al crearla; guárdala de forma segura.

**Importante:** es un prototipo local, NO está listo para vender ni exponer en
Internet. Las rutas aún no tienen autenticación/autorización, y la aplicación
todavía no bloquea el acceso según la licencia. Antes de comercializar hacen
falta seguridad, validación de licencia en cada instalación, aislamiento de
datos por escuela, HTTPS, auditoría, copias de seguridad y pruebas.

## Compatibilidad de este ZIP
Este paquete declara Spring Boot 3.3.5, Java 17 y SQLite, con puerto 8080.
La copia que aparece en tus fotos se ejecutaba con Java 25 y puerto 3078;
puede ser otra versión. Haz una copia de seguridad y compara antes de
reemplazar tu carpeta actual.


## Solución de errores

- Requiere Java 17 o superior y Maven 3.8 o superior.
- El proyecto configura el compilador Maven para conservar nombres de parámetros (`-parameters`) y declara explícitamente los nombres usados por `@PathVariable`. Esto evita el error de Spring: `Name for argument ... not specified`.
- En macOS, ejecuta `./run-mac.command` desde Terminal.
- La aplicación utiliza el puerto 8080 por defecto. Abre `http://localhost:8080`.
- La base de datos SQLite se crea en `data/school.db` al iniciar la aplicación.
- Este paquete es un prototipo local; antes de usarlo con datos reales o publicarlo en internet, añade autenticación, autorización, protección de datos y copias de seguridad.
