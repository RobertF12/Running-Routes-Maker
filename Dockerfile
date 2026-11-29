FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q dependency:go-offline
COPY src ./src
RUN mvn -q package
#Compiles the source code and builds the jar for later

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/rrm-v1.jar rrm.jar
#Copys the jar under the name rrm (Running Route Maker)

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "rrm.jar"]
