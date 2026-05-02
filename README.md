# FSADENSEMEXAM Hibernate Maven Project

## Overview
This project demonstrates basic Hibernate operations (insert and update) on a `Product` entity using a MySQL database named `fsadendexam`.

## Structure
- **Entity:** `Product` (fields: ID, Name, Description, Date, Status, Price, Quantity)
- **Client:** `ClientDemo` (insert and update operations)
- **Package:** `com.klef.fsad.exam`

## Setup
1. Ensure MySQL is running and a database named `fsadendexam` exists.
2. Update `hibernate.cfg.xml` with your MySQL username and password if needed.
3. Build the project:
   ```
mvn clean compile
   ```
4. Run the demo:
   ```
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
   ```

## Notes
- The first run will create the `product` table automatically.
- The demo inserts a sample product, then prompts for an ID to update its name and status.
