
FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/employee-salary-calculator-1.0.jar app.jar

EXPOSE 8090

ENTRYPOINT ["java", "-jar", "app.jar"]
