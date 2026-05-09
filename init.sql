CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    email VARCHAR(100),
    role ENUM('USER', 'ADMIN') DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Passwords are set to 'password' (bcrypt hashed)
INSERT INTO users (username, password, full_name, email, role) VALUES
('admin', '$2a$10$wN1iN6aFqUQUZ1Jz.lYVbOPx4U0/OQc1vG9i9Fz4V1jQkF3nZ1a9e', 'Admin User', 'admin@example.com', 'ADMIN'),
('user', '$2a$10$wN1iN6aFqUQUZ1Jz.lYVbOPx4U0/OQc1vG9i9Fz4V1jQkF3nZ1a9e', 'Normal User', 'user@example.com', 'USER');

