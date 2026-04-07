# Shopping Cart Microservices

Microservices-based shopping cart solution built with Spring Boot 3 and Java 17.

## Architecture

The solution is composed of the following microservices:

- **products-service**: Proxy to the external [FakeStoreAPI](https://fakestoreapi.com) to retrieve product information.
- **orders-service**: Manages customer orders and order details.
- **payments-service**: Handles payment processing simulation.

## Tech Stack

- Java 17
- Spring Boot 3.3.x
- Maven
- H2 Database (in-memory)
- Lombok

## Project Structure

shopping-cart-microservices/
├── products-service/
├── orders-service/
└── payments-service/

## Getting Started

Instructions for running each service will be added as they are implemented.

## Author

Garby Edenilson Alvarez Velasquez