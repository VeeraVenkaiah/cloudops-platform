#dockerfile for java springboot app
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/cloudops-platform-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=10s --start-period=60s --retries=3 CMD curl -f http://172.17.85.80:8081/actuator/health || exit 1

ENTRYPOINT ["java", "-jar", "app.jar"]

