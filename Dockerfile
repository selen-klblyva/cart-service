FROM amazoncorretto:21.0.7
WORKDIR /app
COPY build/libs/cart-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
