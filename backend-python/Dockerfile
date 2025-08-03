FROM python:3.10
WORKDIR /app
COPY . .
RUN pip install -r requirements.txt
ENV OTEL_EXPORTER_OTLP_ENDPOINT=http://otel-collector:4318
#ENV OTEL_SERVICE_NAME=Backend-python-service
CMD ["opentelemetry-instrument", "python", "app.py"]
