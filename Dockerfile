FROM eclipse-temurin:21-jre-alpine

RUN apk update && apk add traceroute && apk add --no-cache curl && rm -rf /var/cache/apk/*

ARG JAR_FILE=./network-topology-app-0.0.1-SNAPSHOT.jar

WORKDIR /app

COPY target/${JAR_FILE} app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]

EXPOSE 8080