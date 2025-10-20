# Use an official lightweight JDK runtime as a base
FROM openjdk:21-jdk-slim

# Expose the port your app runs on
EXPOSE 8080

# Argument for JAR file (from Maven target folder)
ARG JAR_FILE=target/*.jar

# Copy that JAR into the image
COPY ${JAR_FILE} app.jar

# Command to run the JAR file
ENTRYPOINT ["java","-jar","/app.jar"]
