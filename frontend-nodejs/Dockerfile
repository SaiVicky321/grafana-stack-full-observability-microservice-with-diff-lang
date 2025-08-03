FROM node:18
WORKDIR /app
COPY . .
RUN npm install
ENV OTEL_NODE_AUTO_INSTRUMENTATIONS=all
#ENV OTEL_SERVICE_NAME="frontend-nodejs-service"
ENV NODE_OPTIONS="--require @opentelemetry/auto-instrumentations-node/register"
ENV OTEL_EXPORTER_OTLP_ENDPOINT=http://otel-collector:4318
EXPOSE 3000
CMD ["node", "server.js"]

