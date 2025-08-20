FROM openjdk:21-jdk-slim

WORKDIR /app

COPY build/libs/_250820_docker_practice_newspringdockerdemo-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]