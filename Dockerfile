FROM maven:3.9-eclipse-temurin-25 AS build

WORKDIR /app

COPY . .

RUN chmod +x mvnw
RUN ./mvnw clean package -DskipTests

FROM eclipse-temurin:25-jre

WORKDIR /app

COPY --from=build /app/target/mishnet-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8081

RUN mkdir -p /app/data

ENTRYPOINT ["java", "-jar", "app.jar"]