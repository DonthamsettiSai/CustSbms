FROM amazoncorretto:17
WORKDIR /app
COPY target/*.jar app.jar
EXPOSE 1010
RUN echo "Java appliaction starting"
ENTRYPOINT ["java","-jar","app.jar"]