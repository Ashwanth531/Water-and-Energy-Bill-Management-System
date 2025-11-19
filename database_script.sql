-- Create database and tables for Bill Management System
CREATE DATABASE IF NOT EXISTS bill_management_system;
USE bill_management_system;

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(15),
    address TEXT,
    user_type ENUM('admin', 'customer') DEFAULT 'customer'
);

-- Create water_bills table
CREATE TABLE IF NOT EXISTS water_bills (
    bill_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    customer_name VARCHAR(100) NOT NULL,
    address TEXT NOT NULL,
    meter_number VARCHAR(50) NOT NULL,
    previous_reading DECIMAL(10,2) NOT NULL,
    current_reading DECIMAL(10,2) NOT NULL,
    consumption DECIMAL(10,2) NOT NULL,
    rate_per_unit DECIMAL(10,2) NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    bill_date DATE NOT NULL,
    due_date DATE NOT NULL,
    status ENUM('paid', 'pending') DEFAULT 'pending',
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Create energy_bills table
CREATE TABLE IF NOT EXISTS energy_bills (
    bill_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    customer_name VARCHAR(100) NOT NULL,
    address TEXT NOT NULL,
    meter_number VARCHAR(50) NOT NULL,
    previous_reading DECIMAL(10,2) NOT NULL,
    current_reading DECIMAL(10,2) NOT NULL,
    consumption DECIMAL(10,2) NOT NULL,
    rate_per_unit DECIMAL(10,2) NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    bill_date DATE NOT NULL,
    due_date DATE NOT NULL,
    status ENUM('paid', 'pending') DEFAULT 'pending',
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Create payments table
CREATE TABLE IF NOT EXISTS payments (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    bill_id INT NOT NULL,
    bill_type ENUM('water', 'energy') NOT NULL,
    user_id INT,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE NOT NULL,
    payment_method VARCHAR(50),
    transaction_id VARCHAR(100),
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Insert default admin user
INSERT INTO users (username, password, full_name, email, user_type) 
VALUES ('admin', 'admin123', 'System Administrator', 'admin@billsystem.com', 'admin');

-- Insert sample customer
INSERT INTO users (username, password, full_name, email, phone, address, user_type) 
VALUES ('john', 'john123', 'John Doe', 'john@email.com', '1234567890', '123 Main St, City', 'customer');

-- Insert sample water bill
INSERT INTO water_bills (user_id, customer_name, address, meter_number, previous_reading, current_reading, consumption, rate_per_unit, total_amount, bill_date, due_date, status) 
VALUES (2, 'John Doe', '123 Main St, City', 'WM12345', 100.00, 150.00, 50.00, 5.00, 250.00, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY), 'pending');

-- Insert sample energy bill
INSERT INTO energy_bills (user_id, customer_name, address, meter_number, previous_reading, current_reading, consumption, rate_per_unit, total_amount, bill_date, due_date, status) 
VALUES (2, 'John Doe', '123 Main St, City', 'EM67890', 200.00, 300.00, 100.00, 8.00, 800.00, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY), 'pending');
