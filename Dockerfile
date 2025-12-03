FROM amazoncorretto:17-alpine AS build
RUN apk add --no-cache maven
WORKDIR /workspace
COPY pom.xml mvnw .
COPY .mvn .mvn
COPY src src
RUN mvn -B -e -DskipTests package

FROM amazoncorretto:17-alpine
WORKDIR /app
COPY --from=build /workspace/target/*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java","-jar","-Dspring.profiles.active=docker","/app/app.jar"]
