# Getting Started

## Reference Documentation

For general guidance, please see the [Java Stack Starter Documentation][java-stack-starter-docs].

For further reference, please consider the following sections:

## Building

From the root project folder, execute the following command:

```shell
mvn clean install
```

## Locally Simulating our Continuous Delivery Pipelines' Acceptance Execution

The validation pipeline stands up the application under test and then executes `mvn verify`
using the `acceptance.testing` Maven profile. Environment variables, as
specified in your blueprint's `validate` section, are passed to the process.

The following command line executions simulate the pipeline execution.

* Build the application locally
  * `mvn clean install`
* In one terminal, run the application locally
  * `cd ./webapp/target/`
  * `java -jar maven-learn-and-practice-webapp.jar`
* In another terminal
  * `cd ./acceptance`
  * `mvn -Dacceptance.testing verify`
  * For debug, add the following to the command line: ` -Dmaven.failsafe.debug`

