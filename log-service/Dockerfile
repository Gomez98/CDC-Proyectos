# ===== builder =====
FROM maven:3.9.8-eclipse-temurin-21 AS builder
WORKDIR /app
COPY pom.xml .
# Si tu servicio es independiente, esto acelera dependencias
RUN mvn -q -B -e -DskipTests dependency:go-offline
COPY src ./src
RUN mvn -q -B -DskipTests package

# ===== runtime =====
FROM eclipse-temurin:21-jre-jammy
ENV TZ=America/Lima
ENV JAVA_TOOL_OPTIONS="-Duser.timezone=America/Lima"

# Cambia el nombre del jar si tu artefacto se llama distinto:
ARG JAR=target/*.jar
COPY --from=builder /app/${JAR} /app/app.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","/app/app.jar","--spring.profiles.active=docker"]
