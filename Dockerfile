FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/ci-cd-demo-1.0.jar app.jar

EXPOSE 8081

CMD ["java", "-cp", "app.jar", "com.devops.App"]
