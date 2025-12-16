# Konsentrat (API)

Backend del proyecto **Konsentrat**: plataforma para jornadas de supervisión donde un **moderador** puede ver el estado de uso del celular de usuarios finales (sin revisar apps específicas ni contenido).

## Tecnologías
- Java 17
- Spring Boot
- Spring Web
- Spring Security (JWT)
- Spring Data JPA
- PostgreSQL
- Maven

## Arquitectura (MVP)
- **Auth**: registro + login con contraseña en hash (BCrypt)
- **JWT**: el login devuelve un `accessToken` tipo Bearer
- **DB**: usuarios persistidos con JPA en PostgreSQL

## Requisitos
- Java 17
- Maven
- PostgreSQL corriendo local o remoto

## Configuración
Crea un archivo `src/main/resources/application.properties` (o usa uno local NO subido a git):

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/konsentrat
spring.datasource.username=postgres
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update

security.jwt.secret=CAMBIA_ESTA_CLAVE_POR_UNA_LARGA_MINIMO_32_CARACTERES
security.jwt.expiration-minutes=60
