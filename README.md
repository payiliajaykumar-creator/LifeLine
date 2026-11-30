# 🩸 LifeLine – Intelligent Blood Donation & Emergency Coordination Platform

### Connecting blood donors with people in need through location-based donor matching.

LifeLine is a Java Spring Boot-based backend application designed to simplify blood donation and emergency coordination. It connects people requiring blood with nearby registered donors by using geographical distance calculations and donor matching logic.

The application provides RESTful APIs to manage users, donor profiles, blood requests, nearby donor searches, and donor responses.

---

## 🚀 Key Features

- **User Management:** Register users and manage user information.
- **Donor Profile Management:** Create, retrieve, and manage donor profiles.
- **Blood Request Management:** Create and manage blood donation requests.
- **Location-Based Donor Matching:** Find nearby donors based on geographical coordinates and search radius.
- **Haversine Distance Calculation:** Calculate geographical distance between requesters and donors using latitude and longitude.
- **Donor Notification Matching:** Identify matching donors and create notification response records.
- **Donor Response Management:** Allow donors to accept or reject blood donation requests.
- **RESTful API Architecture:** Organized APIs for communication between application components.
- **Swagger API Documentation:** Explore and test endpoints through Swagger UI.

---

## 🌍 Special Technical Highlight – Haversine Formula

One of the important features of LifeLine is its location-based donor matching system.

The application uses the **Haversine Formula** to calculate the great-circle distance between two geographical locations using their latitude and longitude coordinates.

### How it works

1. Get the latitude and longitude of the blood requester.
2. Retrieve the geographical coordinates of registered donors.
3. Calculate the distance between the requester and each donor using the Haversine Formula.
4. Compare the calculated distance with the specified search radius.
5. Identify and return donors who fall within that radius.

### Mathematical Formula

\[
a = \sin^2\left(\frac{\Delta\phi}{2}\right)
+\cos(\phi_1)\cos(\phi_2)
\sin^2\left(\frac{\Delta\lambda}{2}\right)
\]

\[
d = 2R \cdot \operatorname{atan2}
(\sqrt{a},\sqrt{1-a})
\]

**Where:**

- \(R\) = Earth's mean radius (6,371 km)
- \(\phi_1,\phi_2\) = Latitudes in radians
- \(\Delta\phi\) = Difference between latitudes
- \(\Delta\lambda\) = Difference between longitudes
- \(d\) = Distance between two geographical locations

**Implementation:** Custom Java distance calculation using the Haversine Formula to support nearby donor identification based on a configurable search radius.

---

## 🛠️ Technology Stack

| Technology | Usage |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Application development |
| Spring Web | REST API development |
| Spring Data JPA | Database interaction |
| Hibernate | Object-relational mapping |
| MySQL | Relational database |
| Maven | Dependency and build management |
| Swagger / OpenAPI | API documentation and testing |
| Git & GitHub | Version control |

---

## 🏗️ Project Architecture

LifeLine follows a layered architecture to separate API handling, business logic, database operations, and data models.

```text
LifeLine
│
└── src/main/java/com/example/demo/lifeline/
    │
    ├── controller/
    │   └── Handles REST API requests
    │
    ├── dto/
    │   └── Transfers data between application layers
    │
    ├── model/
    │   └── Contains JPA entity classes
    │
    ├── repository/
    │   └── Handles database operations
    │
    ├── service/
    │   └── Contains business logic
    │
    └── Application.java
        └── Main Spring Boot application
```

### Architecture Flow

```text
Client / Swagger UI
        |
        v
   Controller
        |
        v
     Service
        |
        v
   Repository
        |
        v
      MySQL
```

---

## 🔄 Application Workflow

1. **User Registration:** A user registers with the application.
2. **Donor Registration:** A registered user creates a donor profile.
3. **Blood Request:** A requester creates a blood donation request.
4. **Nearby Donor Search:** The application identifies potential donors using geographical coordinates.
5. **Distance Calculation:** The Haversine Formula calculates distances between the requester and donors.
6. **Donor Matching:** Donors within the specified radius are identified.
7. **Donor Notification:** Notification response records are created for matching donors.
8. **Donor Response:** Donors can accept or reject the request.

---

## ⚙️ Installation and Setup

### Prerequisites

Make sure you have installed:

- Java JDK 21
- MySQL 8.x
- Maven
- Eclipse / IntelliJ IDEA / VS Code
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/payiliajaykumar-creator/LifeLine.git
```

### 2. Open the Project

Import the cloned folder into Eclipse as an existing Maven project.

### 3. Create MySQL Database

Open MySQL and execute:

```sql
CREATE DATABASE lifeline_db;
```

### 4. Configure Database Connection

Navigate to:

`src/main/resources/`

Create a file named `application.properties` using `application.properties.example` as a template.

Add your local database credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/lifeline_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace `YOUR_MYSQL_PASSWORD` with your own MySQL password.

**Security Note:** Never commit your actual database credentials to GitHub.

### 5. Run the Application

Using Eclipse, run:

`Application.java`

Or use Git Bash / terminal:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

---

## 📖 API Documentation

LifeLine uses Swagger UI to explore and test REST API endpoints.

After successfully starting the application, open:

**http://localhost:8080/swagger-ui/index.html**

You can use Swagger UI to:

- View available REST API endpoints.
- Send GET, POST, and PUT requests.
- Provide request parameters and JSON data.
- Inspect API responses and HTTP status codes.

---

## 💡 Key Learning Outcomes

Through this project, I gained practical experience in:

- Developing REST APIs using Spring Boot.
- Implementing layered architecture.
- Working with Spring Data JPA and MySQL.
- Managing entity relationships and database operations.
- Using DTOs for data transfer.
- Implementing custom business logic.
- Performing geographical distance calculations using the Haversine Formula.
- Building location-based donor matching functionality.
- Testing APIs using Swagger UI.
- Managing source code using Git and GitHub.

---

## 🔮 Future Enhancements

- Spring Security with JWT authentication and authorization.
- Real-time donor notifications using WebSocket.
- Redis caching for improved performance.
- React-based frontend application.
- Map integration for visualizing nearby donors.
- Advanced donor eligibility and availability management.

---

## 👨‍💻 Developer

**PAYILI AJAY KUMAR**

Java Backend Developer | Spring Boot | REST APIs | MySQL

- **GitHub:** [payiliajaykumar-creator](https://github.com/payiliajaykumar-creator)
- **Project Repository:** [LifeLine](https://github.com/payiliajaykumar-creator/LifeLine)

---

### 🩸 LifeLine – Every Donor Can Make a Difference.

*Built with Java and Spring Boot to make blood donation coordination easier and more accessible.*
