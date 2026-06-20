# Thurstone (beta)

Test de orientación vocacional de Thurstone: el usuario compara pares de
actividades y obtiene su perfil de interés por carrera. Aplicación web hecha con
**Spring Boot + Thymeleaf** y persistencia en **PostgreSQL**.

## Requisitos

- **JDK 17** o superior
- **PostgreSQL** en ejecución (probado con PostgreSQL 18)
- No necesitas instalar Maven: usa el wrapper `mvnw` incluido

## Base de datos

La app guarda cada test completado en PostgreSQL. Crea la base una sola vez:

```sql
CREATE DATABASE thurstone;
```

Las tablas (`evaluacion_beta` y `resultado_evaluacion_beta`) se crean solas al
arrancar (Hibernate `ddl-auto=update`). Si tu PostgreSQL usa otro usuario o
contraseña, ajústalo en `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/thurstone
spring.datasource.username=postgres
spring.datasource.password=200419
```

## Arranque

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

Luego abre **http://localhost:8081**

> Si al arrancar ves "JAVA_HOME is not defined", apunta `JAVA_HOME` a tu JDK 17+
> antes de ejecutar el comando.

## Tests

```bash
mvnw.cmd test
```

Los tests corren sobre **H2 en memoria**, así que no necesitan un PostgreSQL en
ejecución.
