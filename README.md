\# Shopping Cart - Cucumber BDD



\## Setup

\- Java 17+, Maven, Cucumber 7, JUnit 5

\- Dependencies: cucumber-java, cucumber-junit-platform-engine, cucumber-picocontainer, junit-platform-suite, junit-jupiter



\## Run all tests

mvn clean test



\## Run by tag

mvn test -Dcucumber.filter.tags="@smoke"

mvn test -Dcucumber.filter.tags="@regression"

mvn test -Dcucumber.filter.tags="@negative"

mvn test -Dcucumber.filter.tags="not @negative"



\## Reports

HTML report: target/cucumber-reports/report.html

JSON report: target/cucumber-reports/report.json

