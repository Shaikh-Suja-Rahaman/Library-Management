# Corporate HR & Department Management System

**Developed By:** Shaikh Suja Rahaman

A comprehensive enterprise web application built using the Spring Boot framework to seamlessly manage organizational structures. The system tracks multiple distinct departments and their respective employees, offering full CRUD (Create, Read, Update, Delete) capabilities.

---

## 🏗️ Architectural Overview

The core domain consists of two primary entities that model a real-world corporate structure. 

### Domain Models

#### 1. Department Entity
Represents an organizational unit within the company.
* **Fields:** `id` (Primary Key), `name` (String, required), `location` (String, required), `establishedYear` (Integer), `description` (String, max 500 chars).
* **Constraints:** Names and locations cannot be null.

#### 2. Employee Entity
Represents an individual staff member working for the company.
* **Fields:** `id` (Primary Key), `name` (String, required), `role` (String, required), `joinedYear` (Integer), `email` (String, unique identifier), `salary` (Integer).
* **Constraints:** The `email` field is strictly unique to prevent duplicate employee records.

### Relational Mapping
The project utilizes a strict **One-To-Many** relationship:
* A single **Department** can house multiple **Employees**.
* An **Employee** is assigned to one and only one **Department**.
* **JPA Implementation:** The `Department` class uses `@OneToMany(mappedBy="department", cascade=ALL)` while the `Employee` class enforces the relationship with `@ManyToOne` and `@JoinColumn(name="department_id")`.

---

## 🛠️ Tech Stack & Technologies Used

* **Framework:** Spring Boot 3.5
* **Persistence:** Spring Data JPA / Hibernate
* **Database:** H2 In-Memory Database (for rapid testing and deployment)
* **View Layer:** JSP (JavaServer Pages) and JSTL
* **Testing:** JUnit 5, Mockito, Spring Boot Test

---

## ⚙️ Core Application Features

### 1. Automated Data Initialization
To facilitate immediate testing, the system automatically seeds the database upon startup via the `CommandLineRunner` interface. 
* It generates **10 diverse departments** (e.g., Engineering, Sales, Human Resources, Legal, R&D).
* It registers **10 sample employees**, distributed across the various departments, ensuring that relationships and foreign keys are validated right from boot.

### 2. Form Submission & Record Creation
Users can register new Departments or Employees via dedicated JSP forms.
* **Validation:** Spring's `@Valid` annotation guarantees that no empty forms are submitted.
* **Error Handling:** If an administrator attempts to register an employee with an `email` that already exists, the controller intercepts the `DataIntegrityViolationException` and gracefully returns an error message to the user interface.

### 3. Record Display & Advanced Queries
The dashboard lists all registered entities. A significant highlight is the use of Custom JPQL Queries.
* **The Challenge:** Fetching employees and their respective department details usually requires multiple queries.
* **The Solution:** The `EmployeeRepository` features a custom `@Query` that executes an `INNER JOIN` between the `Employee` and `Department` tables. It constructs and returns a specialized `EmployeeDepartmentDTO` object, significantly optimizing rendering performance on the JSP views.

### 4. Modifying Existing Records
The application supports robust updates. When an admin selects an employee to edit, the controller fetches the existing data and pre-fills the form. The system dynamically adjusts the form's `POST` action endpoint to route the request to the update handler rather than the creation handler.

---

## 🧪 Testing Methodology

Ensuring data integrity is paramount. The project includes a comprehensive test suite resulting in a **100% pass rate across 42 distinct unit tests**.

* **Data Access Layer:** Evaluated using `@DataJpaTest`. The in-memory H2 database is leveraged to test custom queries (like the inner join) and repository methods without affecting production data.
* **Business Logic:** Evaluated using `Mockito`. The service layer components (`EmployeeService` and `DepartmentService`) are tested in isolation by mocking the underlying JPA repositories, ensuring that custom exceptions (like `ResourceNotFoundException`) are thrown when expected.

---

## 🚀 Installation & Running the Application

1. **Clone the project repository** from GitHub.
2. Ensure you have **Java 17+** and **Maven** installed.
3. Open your terminal in the project's root directory and build the application:
   ```bash
   mvn clean package
   ```
4. Start the Spring Boot application:
   ```bash
   mvn spring-boot:run
   ```
5. **Access the application:**
   * Homepage / Dashboard: `http://localhost:8080/`
   * Employee Management: `http://localhost:8080/employees`
   * Department Management: `http://localhost:8080/departments`
   * H2 Database Console: `http://localhost:8080/h2-console`

---

## 🔗 Project Link
**GitHub Repository:** `https://github.com/sujarahaman/company-management`
# Library-Management
