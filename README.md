# Email Campaign Manager

A simple, robust email campaign management application with SES integration.

## Features

- **Campaign Management** - Create, edit, send email campaigns
- **Email Tracking** - Track sent, opened, clicked, and replied emails
- **CSV Import** - Import email lists from CSV
- **Template System** - Use variables in email templates
- **AWS SES Integration** - Send emails via SES with rate limiting

## Tech Stack

- **Backend:** Spring Boot 3.x, Java 17, PostgreSQL
- **Frontend:** React (or use ukata-ui pattern)
- **Email:** AWS SES
- **Deployment:** Docker

## Quick Start

### Prerequisites

- Java 17+
- PostgreSQL 14+
- AWS Account with SES configured

### Configuration

Copy `application.example.yml` to `application.yml` and fill in:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/email_campaigns
    username: postgres
    password: your_password
  
aws:
  ses:
    region: us-east-1
    access-key: YOUR_ACCESS_KEY
    secret-key: YOUR_SECRET_KEY
```

### Build & Run

```bash
./mvnw clean package
java -jar target/email-campaign-app.jar
```

### Docker

```bash
docker-compose up -d
```

## API Documentation

See [API.md](docs/API.md) for full API documentation.

## License

MIT
