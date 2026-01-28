FROM maven:3.9.4-eclipse-temurin-21 as  build
LABEL authors="steve"
WORKDIR /build
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

#------ RUNTIME -------------
FROM amazoncorretto:21
WORKDIR /app
COPY --from=build /build/target/store-*.jar store.jar
EXPOSE 5001
CMD ["java", "-jar", "store.jar"]