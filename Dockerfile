FROM openjdk:24
WORKDIR /app

COPY target/jpaIn28Minutes-0.0.1-SNAPSHOT.jar /app/jpaIn28Minutes-0.0.1-SNAPSHOT.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "jpaIn28Minutes-0.0.1-SNAPSHOT.jar"]
