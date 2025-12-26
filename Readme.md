# End-to-End Observability & Logging with Spring Boot 4.x

A comprehensive implementation guide demonstrating distributed tracing, logging, and APM monitoring using Spring Boot 4.x, OpenTelemetry, and the ELK Stack.

## Prerequisites

- **JDK 25** - Ensure it is installed and properly configured for Gradle
- **Docker & Docker Compose** - For running the ELK stack infrastructure
- **Bash Terminal** - Recommended for Windows users (e.g., Git Bash)

## Getting Started

### 1. Verify Java Installation

From the root directory, verify your Java and Gradle configuration:

```bash
./gradlew -v
```

### 2. Start Infrastructure Services

Navigate to the infrastructure deployments directory and start the ELK stack:

```bash
cd infrastructure/deployments
docker compose up -d
cd ../..
```

### 3. Build Application JARs

Build both microservices using Gradle:

```bash
./gradlew :apps:main-app:bootJar
./gradlew :apps:other-app:bootJar
```

### 4. Run Applications with OpenTelemetry Agent

#### Main Application

```bash
java -javaagent:"./infrastructure/agents/opentelemetry-javaagent.jar" \
  -Dotel.service.name=main-app \
  -Dotel.traces.exporter=otlp \
  -Dotel.metrics.exporter=otlp \
  -Dotel.exporter.otlp.endpoint=http://localhost:8200 \
  -Dotel.logs.exporter=otlp \
  -jar ./apps/main-app/build/libs/main-app-0.0.1-SNAPSHOT.jar
```

#### Other Application

```bash
java -javaagent:"./infrastructure/agents/opentelemetry-javaagent.jar" \
  -Dotel.service.name=other-app \
  -Dotel.traces.exporter=otlp \
  -Dotel.metrics.exporter=otlp \
  -Dotel.exporter.otlp.endpoint=http://localhost:8200 \
  -Dotel.logs.exporter=otlp \
  -jar ./apps/other-app/build/libs/other-app-0.0.1-SNAPSHOT.jar
```

**Note:** For Windows users, it is recommended to use a Bash terminal (such as Git Bash) for executing the above commands.

### 5. Alternative: Run with IntelliJ IDEA

If you are using IntelliJ IDEA, pre-configured run configurations with the OpenTelemetry Java agent are available in the [.run](.run) directory. Simply open the project and use these configurations to run the applications.

## Testing the Implementation

### Access Swagger UI

Once the applications are running, access the interactive API documentation:

- **Swagger UI:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

### View Observability Data

After generating some API traffic through Swagger UI, you can view traces, metrics, and logs in the Kibana dashboard:

- **Kibana Dashboard:** [http://localhost:5601](http://localhost:5601)

For detailed guidance on configuring and using Kibana dashboards for APM and log visualization, refer to the comprehensive blog post linked below.

## Additional Resources

For detailed tutorials and implementation guides, visit:

- [Instrumenting Your Spring Boot 4.0 with ELK APM & Zipkin](https://backendking.com/blog/instrumenting-your-spring-boot-4.0-with-elk-apm-zipkin)
- [Visualize Logs and APM Metrics](https://backendking.com/blog/visualize-logs-and-apm-metrics)

## Architecture Overview

This project demonstrates:

- **Distributed Tracing** - Track requests across multiple microservices
- **Centralized Logging** - Aggregate logs from all services in Elasticsearch
- **Application Performance Monitoring (APM)** - Monitor application health and performance metrics
- **OpenTelemetry Integration** - Industry-standard observability framework
- **ELK Stack** - Elasticsearch, Logstash, and Kibana for data storage and visualization
