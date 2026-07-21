# ISP Automation System

A complete Internet Service Provider (ISP) Automation System built with Java Swing and MySQL. This application handles user management, internet plans, billing, and customer complaints.

## Project Structure
- `com.isp`: Main entry point.
- `com.isp.model`: Data classes (User, Plan, Bill, Complaint, Admin).
- `com.isp.dao`: Data Access Objects (JDBC logic).
- `com.isp.service`: Business logic layer.
- `com.isp.ui`: Java Swing UI components.
- `com.isp.util`: Database connection utility.

---

## Prerequisites
1. **Java JDK 8 or higher** installed.
2. **MySQL Server** installed and running.
3. **MySQL Connector/J** (JDBC Driver) JAR file.

---

## Setup Instructions

### 1. Database Setup
1. Open your MySQL client (e.g., MySQL Workbench or Command Line).
2. Create the database and tables using the provided script:
   - File: `sql/database.sql`
3. Execute the script. It will create `isp_db` and the necessary tables.
4. (Optional) Check the `admin` table to confirm the default login:
   - **Username:** `admin`
   - **Password:** `admin123`

### 2. Configure Database Connection
1. Open `src/com/isp/util/DBConnection.java`.
2. Update the `PASSWORD` variable with your MySQL root password.
   ```java
   private static final String PASSWORD = "your_mysql_password";
   ```

### 3. Setup the Project in an IDE (IntelliJ IDEA / Eclipse / VS Code)
1. Create a new Java project.
2. Copy the `src` folder into your project's source directory.
3. **Add the MySQL Connector JAR** to your project's classpath/libraries.
   - For IntelliJ: File > Project Structure > Libraries > + > Java > Select `mysql-connector-java-x.x.x.jar`.
   - For Eclipse: Right-click project > Build Path > Configure Build Path > Libraries > Add External JARs.

### 4. Running the Application
1. Run the `com.isp.ISPAutomationSystem` class.
2. Login with:
   - **User:** `admin`
   - **Pass:** `admin123`

---

## Features
- **Admin Login:** Secure authentication for the system.
- **User Management Add/Edit/Remove/View customers.
- **Plan Management:** Manage internet packages (Speed, Price).
- **Billing System:** Generate monthly bills and track payment status.
- **Complaint ManagementRegister and resolve customer issues.
- **Dashboard OverviewReal-time stats of total users and revenue.

## Technologies Used
- **Backend:** Java (JDK 8+)
- **Database:** MySQL
- **Connection:** JDBC
- **UI:** Java Swing (Desktop App)
