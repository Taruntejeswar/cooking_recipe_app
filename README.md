# Lab Booking System

Java Swing desktop app with a MySQL database. Register and log in, book a lab slot, and view or cancel your bookings. Clashing bookings and timetabled classes are blocked.

## Setup
1. Install JDK 21 and MySQL.
2. Download MySQL Connector/J and put `mysql-connector-j-9.4.0.jar` in `lib/`.
3. Set your MySQL username and password in `src/labbooking/Conn.java`.
4. Import into Eclipse and run `Splash.java`. The database is created on the first run.

## Adding the class timetable
The timetable starts empty. Add your classes in MySQL, for example:

```sql
INSERT INTO labbooking.Timetable (Lab_ID, Day, Start_Time, End_Time, Status)
VALUES (1, 'MONDAY', '09:00', '11:00', 'occupied');
```
