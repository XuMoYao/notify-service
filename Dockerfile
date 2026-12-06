FROM eclipse-temurin:21-jre
WORKDIR /app
COPY notify-application/target/*.jar app.jar
EXPOSE 8091
ENTRYPOINT ["java", "-jar", "app.jar"]