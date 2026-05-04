# Maven-learn-and-practice (maven-learn-and-practice)

Project for interns and entry level hires to get onboarded with simple Maven usage

README is still TODO below here. 

## Instructions for Developers
* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)

### Building the application

```shell
mvn clean install
```

### Start Application

IntelliJ should auto-detect the Spring Boot application and create a configuration for you.

* Select the `Application` run configuration, and then `Run` or `Debug`
* Use the `Services` tab to run or debug the application.

The application can also be started with the following command using a terminal from the root of the project.

```shell
cd webapp
mvn spring-boot:run
```

### Run Unit/Component Tests

An IntelliJ run configuration to execute all build-time tests is provided.

* Run `All Unit/Component Tests`

### Run Acceptance Tests

A run configuration for executing acceptance tests is also provided.

* Run `Application`
* Run `All Acceptance Tests`

For more information about running this project and tests, see the [HELP.md][help-md] file.

© 2026 by Intellectual Reserve, Inc. All rights reserved.

[help-md]: HELP.md
