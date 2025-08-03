FROM openjdk:17
WORKDIR /bff
COPY target/bff-java-0.0.1-SNAPSHOT.jar app.jar
COPY opentelemetry-javaagent.jar .
#ENV JAVA_TOOL_OPTIONS="-javaagent:/opentelemetry-javaagent.jar"
ENV OTEL_EXPORTER_OTLP_ENDPOINT="http://otel-collector:4318"
#ENV OTEL_SERVICE_NAME="Bff-java-service"
EXPOSE 8080
CMD ["java", "-javaagent:opentelemetry-javaagent.jar", "-jar", "app.jar"]
