# 1. Aşama: Maven ile projeyi derle
FROM maven:3.9.6-eclipse-temurin-21-alpine AS build
COPY . .
RUN chmod +x mvnw && ./mvnw clean package -DskipTests

# 2. Aşama: Sadece JAR dosyasını al ve çalıştır
FROM eclipse-temurin:21-jdk-alpine
COPY --from=build /target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]