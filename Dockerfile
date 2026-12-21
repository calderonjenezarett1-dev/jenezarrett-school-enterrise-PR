From maven:3.9-eclipse-temurin-17 AS bulid
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests
From eclipse -temurin:17-jre
WORKDIR /app
COPY --from=bulid /app/target/*.jar app.jar
EXPOSE 10000
ENTRUPOINT ["java", "jar", "app.jar"]

