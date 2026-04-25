FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY . .
RUN chmod +x mvnw
RUN ./mvnw clean package -DskipTests
RUN mv target/*.jar target/app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "target/app.jar"]
