# # Use OpenJDK 17 (since you have Java 17)
# FROM eclipse-temurin:17-jdk-alpine

# # Set working directory
# WORKDIR /app

# # Copy the built jar file from the target folder
# # Note: The * wildcard matches whatever version Maven generates
# COPY target/*.jar app.jar

# # Run the application
# CMD ["java", "-jar", "app.jar"]

FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

COPY target/*.jar app.jar

CMD ["java", "-jar", "app.jar"]