# Restful Booker Playwright API Suite

API test automation project built with Playwright Java (`APIRequestContext`), TestNG, and Gson targeting the Restful Booker endpoints.

## Tech Stack
- Java 17
- Playwright for Java (1.49.0) — `APIRequestContext`
- TestNG (7.10.2)
- Gson (2.11.0)
- Maven

## Project Structure
- [pom.xml](pom.xml) - Maven dependencies and Surefire configuration
- [testng.xml](testng.xml) - TestNG suite file
- [ApiBaseTest.java](src/test/java/tests/ApiBaseTest.java) - Shared `APIRequestContext` setup and teardown
- [AuthTokenTest.java](src/test/java/tests/AuthTokenTest.java) - Positive and negative `/auth` token validation
- [BookingCrudTest.java](src/test/java/tests/BookingCrudTest.java) - End-to-end POST, GET, PUT (with Cookie token), DELETE, and 404 post-delete verification

## Running Tests
```bash
mvn clean test
```
