# Backend README

Run locally:
- Java 17+ and Maven installed
- From backend/ run: ./mvnw spring-boot:run
- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:intern)
Notes:
- Replace app.jwt.secret with a secure random key before production.
- To use Postgres, configure application-postgres.properties and run with profile 'postgres'.
