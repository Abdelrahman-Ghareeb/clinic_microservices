FROM maven:3.9.9-eclipse-temurin-17
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
ENTRYPOINT ["java", "-jar","-Dspring.profiles.active=cloud", "/app.jar"]