FROM eclipse-temurin:17-jdk

WORKDIR /usr/app_aaee_arf

COPY target/gescon_arf-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]