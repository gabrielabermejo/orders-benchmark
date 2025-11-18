# Etapa de build: Maven + JDK 21
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copiamos el pom primero para cachear dependencias
COPY pom.xml .
RUN mvn -q -DskipTests dependency:go-offline

# Ahora copiamos el código fuente
COPY src ./src

# Construimos el jar
RUN mvn -q -DskipTests clean package

# Etapa de runtime: solo el JRE
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copiamos el jar generado en la etapa anterior
COPY --from=build /app/target/*.jar app.jar

ENV SERVER_PORT=5001
EXPOSE 5001

ENTRYPOINT ["java","-jar","app.jar"]
