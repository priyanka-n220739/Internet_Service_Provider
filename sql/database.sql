CREATE DATABASE IF NOT EXISTS isp_db;
USE isp_db;

-- Table for Admin login
CREATE TABLE IF NOT EXISTS admin (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

-- Table for Internet Plans
CREATE TABLE IF NOT EXISTS plans (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    speed VARCHAR(20) NOT NULL,
    price DOUBLE NOT NULL
);

-- Table for Users (Customers)
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    email VARCHAR(100),
    address TEXT,
    plan_id INT,
    FOREIGN KEY (plan_id) REFERENCES plans(id) ON DELETE SET NULL
);

-- Table for Billing
CREATE TABLE IF NOT EXISTS bills (
    bill_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    month VARCHAR(20) NOT NULL,
    amount DOUBLE NOT NULL,
    status ENUM('PAID', 'UNPAID') DEFAULT 'UNPAID',
    generation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Table for Complaints
CREATE TABLE IF NOT EXISTS complaints (
    complaint_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    description TEXT NOT NULL,
    status ENUM('OPEN', 'IN_PROGRESS', 'RESOLVED') DEFAULT 'OPEN',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Insert sample Admin
INSERT INTO admin (username, password) VALUES ('admin', 'admin123');

-- Insert sample Plans
INSERT INTO plans (name, speed, price) VALUES ('Basic', '10 Mbps', 499.0);
INSERT INTO plans (name, speed, price) VALUES ('Standard', '50 Mbps', 799.0);
INSERT INTO plans (name, speed, price) VALUES ('Premium', '100 Mbps', 1299.0);
