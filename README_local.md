# Sistema Web de Registro Academico Universitario
Spring Boot 3 (Java 17) + Hibernate/JPA + React (Vite) + MySQL 8, con Docker y GitHub Actions.

## Ejecutar con Docker (recomendado)
    docker compose up --build
- Frontend: http://localhost:3000
- API: http://localhost:8080/api/estudiantes
- MySQL (host): localhost:3307, usuario root, base `academico`

Hibernate crea la tabla `estudiantes` automaticamente al iniciar el backend (`spring.jpa.hibernate.ddl-auto=update`).

## Ejecutar sin Docker
1. Tener MySQL en localhost:3306 (usuario root / clave root; la BD `academico` se crea sola).
2. Backend: `cd backend && mvn spring-boot:run`
3. Frontend: `cd frontend && npm install && npm run dev` -> http://localhost:5173

## Secrets requeridos en GitHub
DOCKERHUB_USERNAME y DOCKERHUB_TOKEN
