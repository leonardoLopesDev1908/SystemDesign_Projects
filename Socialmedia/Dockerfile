FROM maven:3.9.6-eclipse-temurin-21 AS build

WORKDIR /build

COPY . .

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21
WORKDIR /socialmedia
COPY --from=build /build/target/*.jar ./socialmedia.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "socialmedia.jar"]