# ISP Automation System Walkthrough

This project is a comprehensive Java-based desktop application for managing Internet Service Provider operations.

## Key Modules

### 1. User Management
The `UserPanel` allows administrators to register new customers, assign them to internet plans, and manage their contact details. All operations are backed by `UserDAO`.

### 2. Plan Management
The `PlanPanel` provides a simple interface to define internet speeds and pricing. These plans are dynamically loaded into the user registration form.

### 3. Billing & Payments
The `BillingPanel` enables manual bill generation for users. It also tracks the status of payments (`PAID` vs `UNPAID`), which directly influences the system's revenue reports.

### 4. Complaint Tracking
Customers can have complaints registered via the `ComplaintPanel`. Admins can transition the status from `OPEN` to `IN_PROGRESS` or `RESOLVED`.

### 5. Analytics Dashboard
The `DashboardPanel` provides high-level metrics like **Total User Count** and **Total Revenue** (calculated from all 'PAID' bills).

## Implementation Details

- **Design Pattern:** The project follows the **DAO (Data Access Object)** pattern to separate database logic from business logic.
- **Service Layer:** An intermediate layer that handles validation and extra business rules before reaching the database.
- **JDBC:** Standard Java Database Connectivity is used with `DBConnection.java` ensuring singleton-like connection handling.
- **Swing UI:** Uses `GridBagLayout` and `BorderLayout` for a responsive-ish and clean desktop interface.

## Database Schema Highlights

- **`plans` Table**: Stores the core service offerings.
- **`users` Table**: Linked to plans via `plan_id`.
- **`bills` Table**: Linked to users; tracks monetary transactions.
- **`complaints` Table**: Linked to users; tracks service tickets.

> [!TIP]
> Make sure to add the `mysql-connector-java` library to your classpath. Without this, the application will not be able to connect to the database.

> [!IMPORTANT]
> The default credentials for the system are `admin` / `admin123`. These are inserted into the database via the `sql/database.sql` script.
