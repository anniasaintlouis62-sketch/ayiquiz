FROM maven:3.9.8-eclipse-temurin-21 AS build
WORKDIR /app

# Étape de mise en cache des dépendances Maven
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Étape de compilation
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-8080} -jar app.jar"]
