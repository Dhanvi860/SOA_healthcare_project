
# ==========================================
# STAGE 1: BUILD SPRING BOOT APPLICATION
# ==========================================

FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copy Maven configuration
COPY pom.xml .

# Download project dependencies
RUN mvn dependency:go-offline

# Copy application source code
COPY src ./src

# Build executable Spring Boot JAR
RUN mvn clean package -DskipTests


# ==========================================
# STAGE 2: RUN SPRING BOOT APPLICATION
# ==========================================

FROM eclipse-temurin:17-jre

WORKDIR /app

# Copy generated JAR from build stage
COPY --from=build /app/target/*.jar app.jar

# Appointment Service port
EXPOSE 8082

# Start Appointment Service
ENTRYPOINT ["java", "-jar", "app.jar"]
