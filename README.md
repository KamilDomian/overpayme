Repozytorium zawiera dwie aplikacje:

   docker-compose up --build
Opcjonalnie: uruchomienie z Postgres w Docker Compose:

   Aplikacja frontend uruchomi się na http://localhost:4200
   npx ng serve --open
   npm ci
   cd loan-overpayment-frontend
2. Frontend:

   H2 console: http://localhost:8080/h2-console (JDBC: jdbc:h2:mem:overpayme, user: sa)
   Aplikacja uruchomi się na http://localhost:8080
   ./mvnw spring-boot:run
   cd loan-overpayment-app
1. Backend (H2):

Szybki start (bez DB):

- loan-overpayment-frontend (Angular frontend)
- loan-overpayment-app (Spring Boot backend)


