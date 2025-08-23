# ===== Stage 1: build =====
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY pom.xml .
RUN --mount=type=cache,target=/root/.m2 mvn -q -DskipTests dependency:go-offline

COPY src ./src
RUN --mount=type=cache,target=/root/.m2 mvn -q -DskipTests clean package

# ===== Stage 2: runtime =====
FROM eclipse-temurin:21-jre
WORKDIR /app

# curl para healthcheck
USER root
RUN apt-get update && apt-get install -y --no-install-recommends curl \
  && rm -rf /var/lib/apt/lists/*

# usuario no-root
RUN useradd -ms /bin/bash appuser
USER appuser

# copia el jar
COPY --from=build /app/target/*.jar /app/app.jar

# perfil y memoria
ENV SPRING_PROFILES_ACTIVE=docker
ENV JAVA_OPTS="-Xms256m -Xmx512m"

EXPOSE 8083

ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar /app/app.jar"]
