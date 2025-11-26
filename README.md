# Currency Converter – Spring Boot

A simple Spring Boot Currency Converter application that performs currency conversion using a predefined list of dummy exchange rates.  
This project does not call any external APIs; all conversion rates are stored internally.


## Features
- Convert between multiple predefined currencies
- PostgreSQL is used for dummy currency store. No external API calls
- Lightweight and fast
- REST-based endpoints
- Easy to extend with real API integration later


## Tech Stack
- Java 21
- Spring Boot
- Maven
- JSON for request/response


## How to Run

### 1. Clone the repository
git clone https://github.com/iqbalhrasel/currency-converter-spring.git
cd currency-converter-spring

### 2. Build the application
mvn clean install

### 3. Run the application
mvn spring-boot:run

Application will run at:
http://localhost:8080


## API Endpoints

### Get currency list
GET: /currencies

### Convert Currency
GET: /currency/{name}


