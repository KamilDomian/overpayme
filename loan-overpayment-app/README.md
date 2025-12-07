Backend (Spring Boot)

Jak uruchomić (H2 - domyślnie):

1. Przejdź do katalogu backend:
   cd loan-overpayment-app
2. Uruchom z Gradle (jeśli masz lokalny gradle):
   gradle bootRun
   lub przy użyciu wrappera (jeśli dodamy wrapper):
   ./gradlew bootRun
3. Aplikacja domyślnie korzysta z H2 in-memory (konfiguracja w `application.yml`).
4. H2 console: http://localhost:8080/h2-console
   JDBC URL: jdbc:h2:mem:overpayme
   User: sa

Opcjonalnie: z Postgres (docker-compose):
   docker-compose up --build

Profil postgres: `application-postgres.yml` i profil aktywuje się przez ustawienie
`SPRING_PROFILES_ACTIVE=postgres` albo `-Dspring.profiles.active=postgres`.

Uwaga: projekt posiada plik `build.gradle`, ale nie zawiera Gradle Wrapper (./gradlew). Możesz:

- Zainstalować Gradle lokalnie i uruchomić:
    gradle bootRun

- Lub uruchomić przez Docker (używany jest obraz Gradle w Dockerfile), np.:
    docker-compose up --build

Jeżeli chcesz, mogę dodać Gradle Wrapper do repo (wymaga wygenerowania plików wrappera lub dodania binarnych plików).
