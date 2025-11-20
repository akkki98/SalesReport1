# Sales Report API

## Overview
The Sales Report API is a Spring Boot application designed to manage sales reports. It provides a RESTful interface for creating, retrieving, updating, and deleting sales report data. The application is built using Java 17 and Spring Boot 3.2, leveraging Spring Web for handling HTTP requests and Lombok for reducing boilerplate code.

## Features
- Create, read, update, and delete sales reports.
- RESTful API endpoints for easy integration with front-end applications.
- Utilizes Spring Data JPA for database interactions.

## Project Structure
```
sales-report-api
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── salesreportapi
│   │   │               ├── SalesReportApiApplication.java
│   │   │               ├── controller
│   │   │               │   └── SalesReportController.java
│   │   │               ├── service
│   │   │               │   └── SalesReportService.java
│   │   │               ├── repository
│   │   │               │   └── SalesReportRepository.java
│   │   │               └── model
│   │   │                   └── SalesReport.java
│   │   └── resources
│   │       ├── application.properties
│   │       └── application.yml
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── salesreportapi
│                       └── SalesReportApiApplicationTests.java
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites
- Java 17
- Maven

### Installation
1. Clone the repository:
   ```
   git clone <repository-url>
   ```
2. Navigate to the project directory:
   ```
   cd sales-report-api
   ```
3. Build the project using Maven:
   ```
   mvn clean install
   ```

### Running the Application
To run the application, use the following command:
```
mvn spring-boot:run
```

### API Endpoints
- **POST /sales-reports**: Create a new sales report.
- **GET /sales-reports**: Retrieve all sales reports.
- **GET /sales-reports/{id}**: Retrieve a specific sales report by ID.
- **PUT /sales-reports/{id}**: Update an existing sales report.
- **DELETE /sales-reports/{id}**: Delete a sales report by ID.

## License
This project is licensed under the MIT License. See the LICENSE file for more details.