FROM eclipse-temurin:21-jdk

WORKDIR /app
COPY target/socket-console-app-1.0.0.jar app.jar

EXPOSE 5000
ENTRYPOINT ["java", "-jar", "app.jar"]