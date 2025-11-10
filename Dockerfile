# ==============================================
# Stage 1: Build the application using Gradle
# ==============================================
FROM gradle:8.10.2-jdk17 AS build

# Set working directory
WORKDIR /app

# Copy Gradle wrapper and project files
COPY build.gradle settings.gradle gradlew ./
COPY gradle ./gradle

# Download dependencies first (for layer caching)
RUN ./gradlew dependencies --no-daemon || return 0

# Copy source code
COPY src ./src

# Build Spring Boot fat jar (skip tests for speed)
RUN ./gradlew bootJar --no-daemon -x test

# ==============================================
# Stage 2: Run the application
# ==============================================
FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

# Copy the built jar from the previous stage
COPY --from=build /app/build/libs/*.jar app.jar

# Expose port 8080 (default for Spring Boot)
EXPOSE 8080

# Start the app
ENTRYPOINT ["java","-jar","app.jar"]
