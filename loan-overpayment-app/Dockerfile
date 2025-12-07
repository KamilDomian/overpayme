# Multi-stage Dockerfile for backend
# Build stage using Gradle
FROM gradle:8.4-jdk17 as build
WORKDIR /workspace
COPY build.gradle settings.gradle gradle.properties* ./
COPY src ./src
RUN gradle clean bootJar --no-daemon -x test

# Runtime stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /workspace/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
