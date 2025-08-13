
```markdown
# HotelApiRestAssured

**A Java Maven project for API automation testing of the Hotel API using Rest Assured, TestNG, and ExtentReports.**

---

## 📁 Project Structure

HotelApiRestAssured/
│── pom.xml
│── testng.xml
│── README.md
│
├── src/
│   └── test/java/
│       ├── base/
│       │   ├── TestBase.java
│       │   └── ExtentManager.java
│       ├── pojo/
│       │   └── User.java
│       └── tests/
│           ├── AuthTests.java
│           ├── AddUserTest.java
│           ├── ViewUserTests.java
│           ├── UpdateUserTest.java
│           └── DeleteUserTest.java
│
└── utils/
│   ├── ConfigLoader.java
│   ├── TokenManager.java
│   └── PayloadBuilder.java
│
└── src/test/resources/
├── config.properties
├── extent-config.xml
└── testdata/
├── addUser.json
└── updateUser.json

---

## ⚙️ Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Internet access (for Maven dependencies)

---

## 🚀 Setup & Execution

### 1. Clone or Extract the Project

Clone the repository or extract the ZIP file to your workspace.

### 2. Configure API & Environment

Edit `src/test/resources/config.properties` with your API details:

```properties
baseUrl=https://webapps.tekstac.com/HotelAPI/UserService
authUrl=https://webapps.tekstac.com/OAuthRestApi/webapi/auth
username=user1
password=pass123
reportDir=target/ExtentReports
```

### 3. Install Dependencies

Run the following command to download all Maven dependencies:

```sh
mvn clean install
```

### 4. Run Tests

- To run all tests via Maven:

  ```sh
  mvn clean test
  ```

- Or, run `testng.xml` directly from your IDE.

### 5. View Test Reports

Open the generated HTML report:

- Path: `target/ExtentReports/HotelApiTestReport.html`

---

## 🛠️ How It Works

### Authentication Flow

- `TokenManager` fetches `auth_code` and `access_token` using `/login` and `/token` endpoints.
- All secured API calls use the latest access token.

### Test Execution

- Tests use Rest Assured’s fluent API for HTTP requests and assertions.
- Test data (payloads) are stored in JSON files under `src/test/resources/testdata/`.
- Responses are validated using Hamcrest matchers.

### Reporting

- ExtentReports generates a detailed HTML report for each test run.
- Each test’s logs and results are included in the report.

---

## 📄 File & Directory Overview

| File/Folder         | Purpose                                                      |
|---------------------|--------------------------------------------------------------|
| `pom.xml`           | Maven configuration and dependencies                         |
| `testng.xml`        | TestNG suite configuration                                   |
| `config.properties` | Stores environment variables (URLs, credentials, etc.)       |
| `ConfigLoader.java` | Reads values from `config.properties`                        |
| `TokenManager.java` | Handles authentication and token management                  |
| `PayloadBuilder.java` | Loads JSON payloads for API requests                      |
| `TestBase.java`     | Sets up RestAssured, initializes ExtentReports              |
| `ExtentManager.java`| Singleton for Extent Spark Reporter                          |
| `User.java`         | POJO for user data mapping                                   |
| `addUser.json`/`updateUser.json` | Sample payloads for POST/PUT APIs              |
| `AuthTests.java`    | Validates authentication flow                                |
| `AddUserTest.java`  | Tests `/addUser` endpoint                                   |
| `ViewUserTests.java`| Tests `/viewUserList`, `/viewUserById`, `/viewUserByGender` |
| `UpdateUserTest.java` | Tests `/updateUserNumber`                                 |
| `DeleteUserTest.java` | Tests `/deleteUserById`                                   |

---

## ✨ Key Features

1. **Modular Structure:** Clean separation of base, utilities, POJOs, and tests.
2. **Data-Driven Testing:** External JSON payloads for flexible test data.
3. **Full Auth Flow:** Automated handling of authentication and token refresh.
4. **Reusable Utilities:** Centralized config, token, and payload management.
5. **Rich Reporting:** Interactive HTML reports with logs and screenshots.
6. **Hamcrest Assertions:** Readable and powerful response validation.

---

## 🔄 Extending the Project

- Add negative/edge test cases by creating new JSON payloads.
- Integrate with CI/CD tools (e.g., Jenkins, GitHub Actions).
- Use TestNG DataProviders for parameterized tests.
- Enhance ExtentReports with request/response logs and screenshots.

