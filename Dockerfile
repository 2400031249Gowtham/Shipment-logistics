# Multi-stage Dockerfile for root repository build on Render
ARG SERVICE_NAME=api-gateway

FROM maven:3.9.6-eclipse-temurin-17-alpine AS builder
ARG SERVICE_NAME
WORKDIR /app

# Copy service pom and dependencies
COPY ${SERVICE_NAME}/pom.xml .
RUN mvn dependency:go-offline -B || true

# Copy service source code and package
COPY ${SERVICE_NAME}/src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine
ARG SERVICE_NAME
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar

ENV PORT=8080
EXPOSE ${PORT}

ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT} -jar app.jar"]
