FROM eclipse-temurin:latest
ADD target/inventory-api.jar inventory-api.jar

ENTRYPOINT ["java", "-jar", "/inventory-api.jar"]