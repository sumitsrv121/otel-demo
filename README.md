# OpenTelemetry Demo - Spring Boot Application

A demonstration Spring Boot 4.0.6 application showcasing OpenTelemetry integration for distributed tracing, metrics collection, and structured logging. This project provides a hands-on example of observability in modern cloud-native applications.

## 📋 Table of Contents

- [Features](#features)
- [Prerequisites](#prerequisites)
- [Quick Start](#quick-start)
- [Building the Project](#building-the-project)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [OpenTelemetry Configuration](#opentelemetry-configuration)
- [Docker Compose Setup](#docker-compose-setup)
- [Monitoring & Observability](#monitoring--observability)
- [Project Structure](#project-structure)
- [Technologies](#technologies)
- [Testing](#testing)
- [Development](#development)

## ✨ Features

- **OpenTelemetry Integration**: Full instrumentation for tracing, metrics, and logging
- **Distributed Tracing**: Automatic span creation and context propagation
- **Metrics Collection**: Application metrics exported to OpenTelemetry collector
- **Structured Logging**: Logback integration with OpenTelemetry appender
- **Grafana LGTM Stack**: Local development environment with Grafana, Loki, Tempo, and Mimir
- **AspectJ Support**: Method-level observability with `@Observed` annotations
- **RESTful API**: Example endpoints demonstrating tracing and logging
- **Docker Compose**: Pre-configured local development stack

## 📦 Prerequisites

- **Java 21** or higher
- **Maven 3.6+**
- **Docker** and **Docker Compose** (for observability stack)
- **Git**

## 🚀 Quick Start

### 1. Clone and Build

```bash
cd otel-demo
mvn clean package
```

### 2. Start the Observability Stack

```bash
docker-compose up -d
```

This starts the Grafana LGTM stack (Grafana, Loki, Tempo, Mimir) listening on:
- Grafana UI: http://localhost:3000
- OTEL Collector (gRPC): localhost:4317
- OTEL Collector (HTTP): localhost:4318

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Access Observability

Open your browser to [http://localhost:3000](http://localhost:3000) to access the Grafana dashboard.

## 🔨 Building the Project

### Build JAR

```bash
mvn clean package
```

Output: `target/otel-demo-0.0.1-SNAPSHOT.jar`

### Build Docker Image

```bash
mvn spring-boot:build-image
```

### Run Tests

```bash
mvn test
```

## ▶️ Running the Application

### Option 1: Maven

```bash
mvn spring-boot:run
```

### Option 2: Standalone JAR

```bash
java -jar target/otel-demo-0.0.1-SNAPSHOT.jar
```

### Option 3: Docker

```bash
docker run -p 8080:8080 -e MANAGEMENT_OTLP_METRICS_EXPORT_URL=http://host.docker.internal:4318/v1/metrics otel-demo:latest
```

## 🔌 API Endpoints

### 1. Home Endpoint

```
GET /
```

Returns a simple greeting message. This endpoint is annotated with `@Observed(name = "my-operation")` for custom span creation.

**Response:**
```
Hello World!
```

### 2. Greeting Endpoint

```
GET /greet/{name}
```

Greets a user by name and simulates a 50ms operation to demonstrate tracing of work duration.

**Example:**
```bash
curl http://localhost:8080/greet/John
```

**Response:**
```
Hello, John
```

### 3. Slow Operation Endpoint

```
GET /slow
```

Simulates a slower operation (500ms) to demonstrate tracing of longer-running operations.

**Response:**
```
Done!
```

## ⚙️ OpenTelemetry Configuration

The application is configured via `application.yml` for OpenTelemetry:

### Tracing Configuration

- **Sampling Probability**: 100% (for development)
- **OTLP Exporter**: Configured to export traces to `http://localhost:4318/v1/traces`
- **Instrumentation**: Automatic instrumentation of HTTP requests, database calls, and custom methods

### Metrics Configuration

- **OTLP Exporter**: Configured to export metrics to `http://localhost:4318/v1/metrics`
- **Available Metrics**: JVM metrics, HTTP metrics, custom application metrics

### Logging Configuration

- **Logback Integration**: Uses OpenTelemetry logback appender (version 2.21.0-alpha)
- **Log Export**: Logs are exported to `http://localhost:4318/v1/logs`
- **Debug Logging**: Additional debug logging for Spring Boot actuator and Docker Compose

## 🐳 Docker Compose Setup

### Services Included

**grafana-lgtm** - Grafana LGTM stack (all-in-one observability backend)
- Grafana: Web UI for dashboards and visualization
- Loki: Log aggregation
- Tempo: Distributed tracing backend
- Mimir: Time-series metrics database

### Port Mappings

| Service | Port | Protocol | Purpose |
|---------|------|----------|---------|
| Grafana UI | 3000 | HTTP | Dashboard access |
| OTEL Collector | 4317 | gRPC | OTLP gRPC export |
| OTEL Collector | 4318 | HTTP | OTLP HTTP export |

### Start/Stop Stack

```bash
# Start
docker-compose up -d

# Stop
docker-compose down

# View logs
docker-compose logs -f grafana-lgtm
```

## 📊 Monitoring & Observability

### Accessing Dashboards

1. Open http://localhost:3000
2. Default credentials: `admin` / `admin` (if required)
3. Explore pre-built dashboards for:
   - Application metrics
   - Logs
   - Traces

### Viewing Traces

1. Make API calls to generate traces
2. Access Tempo in Grafana
3. Search for traces by service name, tags, or duration

### Viewing Logs

1. Access Loki in Grafana
2. Query logs using LogQL
3. Filter by service, level, or custom labels

### Viewing Metrics

1. Access Mimir in Grafana
2. Create dashboards using PromQL
3. Explore built-in JVM and Spring metrics

## 📁 Project Structure

```
otel-demo/
├── src/
│   ├── main/
│   │   ├── java/org/sumit/srv/otel/
│   │   │   ├── OtelDemoApplication.java      # Spring Boot application entry point
│   │   │   ├── HomeController.java           # REST endpoints
│   │   │   └── InstallOpenTelemetryAppender.java  # Custom logback appender setup
│   │   └── resources/
│   │       ├── application.yml               # Application configuration
│   │       └── logback-spring.xml            # Logging configuration
│   └── test/
│       └── java/org/sumit/srv/otel/
│           └── OtelDemoApplicationTests.java # Application tests
├── compose.yaml                              # Docker Compose configuration
├── pom.xml                                   # Maven configuration
├── mvnw / mvnw.cmd                          # Maven wrapper scripts
└── README.md                                 # This file
```

## 🛠️ Technologies

| Technology | Version | Purpose |
|-----------|---------|---------|
| Spring Boot | 4.0.6 | Framework |
| Java | 21 | Language |
| OpenTelemetry | Latest (Spring Boot managed) | Observability |
| Micrometer | Latest (Spring Boot managed) | Metrics |
| AspectJ | Latest (Spring Boot managed) | AOP/Interception |
| Logback | Latest (Spring Boot managed) | Logging |
| Grafana LGTM | Latest | Observability backend |
| Maven | 3.6+ | Build tool |
| Docker Compose | Latest | Container orchestration |

## 🧪 Testing

### Run All Tests

```bash
mvn test
```

### Run Specific Test

```bash
mvn test -Dtest=OtelDemoApplicationTests
```

### With Coverage

```bash
mvn test jacoco:report
```

## 👨‍💻 Development

### Building with IDEs

- **IntelliJ IDEA**: Open project and use built-in Maven support
- **Eclipse**: Import as Maven project
- **VS Code**: Use Maven for Java extension

### Debugging

Set environment variables for debug output:

```bash
export MANAGEMENT_TRACING_SAMPLING_PROBABILITY=1.0
export DEBUG=true
```

### Hot Reload

Using Spring Boot DevTools (add to pom.xml if needed):

```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.devtools.restart.enabled=true"
```

### Key Configuration Files

- **application.yml**: Main application configuration and OpenTelemetry endpoints
- **logback-spring.xml**: Logging configuration with OpenTelemetry appender
- **pom.xml**: Project dependencies and build configuration
- **compose.yaml**: Local development environment setup

## 📝 Environment Variables

| Variable | Default | Description |
|----------|---------|-------------|
| `MANAGEMENT_TRACING_SAMPLING_PROBABILITY` | 1.0 | Trace sampling (0.0-1.0) |
| `MANAGEMENT_OTLP_METRICS_EXPORT_URL` | http://localhost:4318/v1/metrics | Metrics export endpoint |
| `MANAGEMENT_OPENTELEMETRY_TRACING_EXPORT_OTLP_ENDPOINT` | http://localhost:4318/v1/traces | Traces export endpoint |
| `MANAGEMENT_OPENTELEMETRY_LOGGING_EXPORT_OTLP_ENDPOINT` | http://localhost:4318/v1/logs | Logs export endpoint |

## 🔗 Useful Links

- [Spring Boot OpenTelemetry Documentation](https://docs.spring.io/spring-boot/4.0.6/reference/actuator/observability.html#actuator.observability.opentelemetry)
- [OpenTelemetry Official Documentation](https://opentelemetry.io/docs/)
- [Grafana LGTM Docker Image](https://hub.docker.com/r/grafana/otel-lgtm)
- [Spring Boot 4.0.6 Documentation](https://docs.spring.io/spring-boot/4.0.6/reference/)

## 📄 License

This project is provided as-is for educational and demonstration purposes.

## 👤 Author

Sumit Singh

---

## 📞 Support

For issues or questions:
1. Check the logs: `mvn spring-boot:run` or `docker-compose logs`
2. Verify the observability stack is running: `docker-compose ps`
3. Check application configuration in `application.yml`
4. Review OpenTelemetry configuration in Spring Boot docs

Happy observability! 🚀

