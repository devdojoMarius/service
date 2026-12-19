# DevDojo Service

The DevDojo backend manages programming exercises, scores and learner progress.
It sends submissions through RabbitMQ to Java, JavaScript and Python workers,
checks the results against the exercise tests and delivers feedback over WebSocket.

## Modules

- [backend](backend/) contains the Spring Boot application, REST endpoints for
  submissions and the [GraphQL API](backend/service-api/src/main/resources/graphql/).
- [compiler](compiler/) contains the workers that run submitted code.
- [service-schema](service-schema/) defines the data types and messages shared
  by the backend and workers.

## Build and test

Use JDK 21 and Maven from the repository root. Run `mvn compile` to build all
modules or `mvn test` to run the tests. The full suite also needs Docker,
Node.js and Python 3. Check each module's `target/surefire-reports/` for
failures, as Maven can report success even when tests fail.

## Runtime configuration

The backend uses PostgreSQL, Redis, RabbitMQ and LDAP. Set the environment
variables listed in [application.properties](backend/service-logic/src/main/resources/application.properties)
and keep credentials out of Git. Before starting the workers, replace the
`xxx` placeholders in [ServerConfig.java](compiler/service-compiler/src/main/java/devdojo/compiler/config/ServerConfig.java)
with separate environment variable lookups for the language ID and RabbitMQ credentials.
