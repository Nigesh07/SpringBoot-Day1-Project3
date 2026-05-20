# day1proj3

A simple Java Maven project demonstrating basic classes for `User` and `Ticket` management.

## Project Structure

- `pom.xml` - Maven project definition
- `src/main/java/com/day1/` - application source code
  - `App.java` - default Hello World entry point
  - `main.java` - current executable class for running the ticket demo
  - `User.java` - user model class
  - `Ticket.java` - ticket model class
- `src/test/java/com/day1/` - unit tests

## Requirements

- Java 17
- Apache Maven

## Build

```bash
mvn compile
```

## Run

```bash
mvn exec:java
```

## Notes

- The Maven `exec-maven-plugin` is configured to run `com.day1.main`.
- `User` objects are created in `main.java` and assigned to `Ticket` objects.
- `Ticket.displayTicketDetails()` prints details including the assigned user.
