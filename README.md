# Hotel Reservation System

A simple Java console application for managing hotel room reservations using JDBC and MySQL.

## Features

- Reserve a room
- View all reservations
- Retrieve room number by reservation ID and guest name
- Update reservation details
- Delete a reservation

## Prerequisites

- Java JDK 8 or newer
- MySQL server
- MySQL JDBC driver on the classpath

## Database Setup

Create the database and table before running the application.

```sql
CREATE DATABASE IF NOT EXISTS hotel_db;
USE hotel_db;

CREATE TABLE IF NOT EXISTS reservations (
  reservation_id INT AUTO_INCREMENT PRIMARY KEY,
  guest_name VARCHAR(100) NOT NULL,
  room_number INT NOT NULL,
  contact_number VARCHAR(50),
  reservation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## Configuration

Update the JDBC connection settings in `HotelReservationSystem.java` if needed:

- `url` = `jdbc:mysql://localhost:3306/hotel_db`
- `username` = `root`
- `password` = `""` (or your MySQL password)

## Run the Application

Compile and run from the project folder:

```bash
javac HotelReservationSystem.java
java HotelReservationSystem
```

Then choose options from the menu to manage reservations.

## Notes

- The app uses `Scanner` for console input.
- Ensure the MySQL server is running before starting the app.
- Adjust the database connection credentials if your environment differs.
