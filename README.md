# Email Sender Application

A Spring Boot application that demonstrates asynchronous email processing using RabbitMQ.

## Description

This project provides a simple REST API to send email requests. When a request is received, it is published to a RabbitMQ queue. A consumer then listens to this queue and processes the emails asynchronously, simulating the actual sending process.

## Features

- **REST API**: Endpoint to submit email requests.
- **Asynchronous Processing**: Uses RabbitMQ to decouple the request reception from the actual processing.
- **JSON Serialization**: Uses Jackson for message conversion between Java objects and JSON in RabbitMQ.
- **Logging**: Detailed logging of the email processing steps.

## Technologies Used

- **Java 21**
- **Spring Boot 3.5.10**
- **Spring AMQP (RabbitMQ)**
- **Spring Web**
- **Maven**

## Prerequisites

- **JDK 21** or higher.
- **RabbitMQ** server running locally (or accessible via configuration).
- **Maven** 3.8+ (optional, can use provided `./mvnw`).

## Configuration

The application configuration can be found in `src/main/resources/application.properties`:

```properties
spring.application.name=email-sender
spring.rabbitmq.host=localhost
spring.rabbitmq.port=5672
spring.rabbitmq.username=guest
spring.rabbitmq.password=guest

server.port=8081
```

## How to Run

1.  **Start RabbitMQ**: Ensure you have a RabbitMQ instance running on `localhost:5672`.
2.  **Build the project**:
    ```bash
    ./mvnw clean install
    ```
3.  **Run the application**:
    ```bash
    ./mvnw spring-boot:run
    ```
    The application will start on port `8081`.

## API Endpoints

### Send Email

- **URL**: `/api/emails/send`
- **Method**: `POST`
- **Content-Type**: `application/json`
- **Body**:
  ```json
  {
    "to": "recipient@example.com",
    "subject": "Hello from RabbitMQ",
    "body": "This is a test message."
  }
  ```

## Project Structure

- `src/main/java/org/example/emailsender/`
    - `config/`: RabbitMQ configuration (`RabbitConfig.java`).
    - `consumer/`: Message listener that processes emails (`EmailConsumer.java`).
    - `controller/`: REST endpoint (`EmailController.java`).
    - `model/`: Data models (`EmailRequest.java`).
    - `EmailSenderApplication.java`: Main entry point.
- `src/main/resources/`
    - `application.properties`: Application settings.
