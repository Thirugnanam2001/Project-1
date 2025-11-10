# Build stage
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Copy pom.xml first to leverage Docker cache
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code and build
COPY src ./src
RUN mvn clean package -DskipTests

# Check if templates are included
RUN jar tf /app/target/onlinecourse-0.0.1-SNAPSHOT.jar | grep templates/ || echo "WARNING: No templates found in JAR!"

# Runtime stage
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copy the built jar
COPY --from=build /app/target/onlinecourse-0.0.1-SNAPSHOT.jar app.jar

# Create directories with proper permissions
RUN mkdir -p /app/file-repo /app/logs && \
    chmod 755 /app/file-repo /app/logs

# Create non-root user
RUN addgroup -S spring && adduser -S spring -G spring
RUN chown -R spring:spring /app
USER spring

EXPOSE 8090

# Health check (only if you have Spring Boot Actuator)
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
    CMD wget --no-verbose --tries=1 --spider http://localhost:8090/actuator/health || exit 1

ENTRYPOINT ["java", "-jar", "app.jar"]


## Use Maven with OpenJDK to build the project
#FROM maven:3.9.6-eclipse-temurin-17 AS build
#
#WORKDIR /app
#
## Copy the pom.xml first and download dependencies
#COPY pom.xml .
#RUN mvn dependency:go-offline -B
#
## Copy the rest of the source code
#COPY src ./src
#
## Build the jar file
#RUN mvn clean package -DskipTests
#
## Use a smaller JDK image to run the app
#FROM eclipse-temurin:17-jre-alpine
#
#WORKDIR /app
#
## Copy the jar built in the previous stage - FIXED JAR NAME
#COPY --from=build /app/target/onlinecourse-0.0.1-SNAPSHOT.jar app.jar
#
## Create a non-root user to run the application
#RUN addgroup -S spring && adduser -S spring -G spring
#USER spring
#
#EXPOSE 8090
#
## Health check (optional - remove if you don't have actuator)
#HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
#    CMD wget --no-verbose --tries=1 --spider http://localhost:8090/actuator/health || exit 1
#
#ENTRYPOINT ["java", "-jar", "app.jar"]





