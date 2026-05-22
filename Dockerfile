# Etapa 1: Construcción (Build) usando Java 25
FROM maven:3.9-eclipse-temurin-25 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
# Compila el proyecto saltando los tests para ir más rápido
RUN mvn clean package -DskipTests

# Etapa 2: Ejecución (Run) - Imagen limpia con Java 25
FROM eclipse-temurin:25-jre
WORKDIR /app
# Copia solo el archivo compilado desde la etapa 1 (cumpliendo el requisito de minimizar capas)
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]