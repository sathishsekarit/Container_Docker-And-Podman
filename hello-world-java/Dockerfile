

# --- STAGE 1: Build Environment ---
# Use the JDK (Java Development Kit) to compile the source code
FROM eclipse-temurin:25-jdk-alpine AS build

# Set the working directory for the build process
WORKDIR /build

# Copy the entire project into the container
COPY . .

# Run the Maven wrapper to build the JAR, skipping tests for speed
RUN ./mvnw clean package -DskipTests

# --- STAGE 2: Runtime Environment ---
# Use the JRE (Java Runtime Environment) for the final image to keep it lightweight and secure
FROM eclipse-temurin:25-jre-alpine

# Set the working directory for the running application
WORKDIR /app

# Copy only the compiled JAR from the 'build' stage to this fresh image
# This discards source code and build tools, reducing the final image size
COPY --from=build /build/target/*.jar app.jar

# Define the command to start the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]