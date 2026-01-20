# GR8 Test Task

---

## Technologies and Tools

- **Java 21**
- **Maven** – dependency management and build tool
- **TestNG** – testing framework
- **RestAssured** – for REST API requests
- **Allure Test Report** – for interactive and detailed test reports
- **SLF4J + Logback** – logging
- **Jackson** – JSON serialization/deserialization

---

## Project Structure

```text
src/
├─ main/
│  ├─ java/
│  │  ├─ api/
│  │  ├─ dto/
│  │  │  ├─ request/
│  │  │  └─ response/
│  │  └─ helpers/
│  └─ resources/
├─ test/
│  ├─ java/
│  │  ├─ dataProviders/
│  │  └─ helpers/
│  └─ resources/
pom.xml
testng.xml
AdditionalTestCasesForSearchBrewMethod.md
ListBreweriesApproach.md
readMe.md
```

## Project Details

- **`AdditionalTestCasesForSearchBrewMethod.md`**  
  A text file containing a list of additional test cases for search brew method which can be automated next.

- **`ListBreweriesApproach`**  
  A text file containing list brew method approach and estimation

### Resources

- **`src/test/resources`**  
  Contains JSON files with user templates for search brew method which used in test via data Provider


- **`src/main/resources`**  
  Contains a `properties` file with configuration parameters:
    - `baseURI` – the base URL of the API under test

## Running Tests and Allure Reports

### Prerequisites

- Ensure **Maven** is installed on your system.
- Make sure **Maven is added to your system PATH** so that `mvn` commands can be executed from the terminal.
- Java 21 (or the configured version in `pom.xml`) must be installed.

### Running

1. Open a terminal in the project root directory.
2. Run the following command to execute the tests:

```
mvn clean test
```

- Tests are configured to run in **3 parallel threads**, as specified in the `testng.xml` file.

3. After tests finish, generate and view the Allure report:

```
mvn allure:serve