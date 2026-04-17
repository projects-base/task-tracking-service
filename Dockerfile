#
# Build stage
#
FROM maven:3.9.6-eclipse-temurin-21 AS build
COPY . .
RUN mvn clean package -DskipTests

#
# Package stage
#
FROM eclipse-temurin:21-jre-jammy
COPY --from=build /target/task-tracking-service.jar task-tracking-service.jar
# ENV PORT=8080
EXPOSE 8080
ENTRYPOINT ["java","-jar","task-tracking-service.jar"]