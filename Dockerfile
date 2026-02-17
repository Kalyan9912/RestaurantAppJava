FROM openjdk:17-jdk-slim

WORKDIR /app

COPY target/restaurant-app-1.0.0.jar app.jar
COPY frontend /frontend

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]

