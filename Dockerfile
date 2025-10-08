FROM eclipse-temurin:22-jdk

WORKDIR /app

COPY target/VStore_EurekaServer-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8761

ENTRYPOINT ["java", "-jar", "app.jar"]