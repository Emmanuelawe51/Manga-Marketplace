FROM eclipse-temurin:21-jdk-jammy

WORKDIR /project

COPY pom.xml .
COPY src ./src
COPY mvnw .
COPY .mvn .mvn

RUN ./mvnw clean package -DskipTests

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "target/demo-0.0.1-SNAPSHOT.jar"]
