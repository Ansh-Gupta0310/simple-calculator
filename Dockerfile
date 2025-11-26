# Use OpenJDK 17 (since you have Java 17)
FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy the built jar file from the target folder
# Note: The * wildcard matches whatever version Maven generates
COPY target/*.jar app.jar

# Run the application
CMD ["java", "-jar", "app.jar"]