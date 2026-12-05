# AutoDrive

AutoDrive is a Java console application for managing a car rental operation. It supports
customer and vehicle registration, rental contracts, payments, rental closure, and database
transactions through MySQL.

## Project structure

```text
src/com/autodrive/
  Main.java                 Console entry point and menu
  dao/                      JDBC database operations
  models/                   Domain models and validation
  services/                 Business-rule validation
  utils/                    Password hashing utilities
  views/                    Placeholder GUI view classes
lib/
  mysql-connector-j-26.10.0.jar
  jbcrypt-0.4.jar
out/                        Compiled classes (generated locally)
```

## Prerequisites

- Java JDK 17 or newer
- MySQL 8 or a compatible MySQL server
- A database and account with permissions to read and write the `cars`, `customers`,
  `rentals`, `payments`, and `users` tables

## Database configuration

When omitted or blank, connection settings default to `localhost:3306`, database
`autodrive`, user `root`, and an empty password. No environment setup is required for a
local MySQL installation configured with those defaults.

Override any setting when needed by defining environment variables before launch:

```powershell
$env:DB_HOST = "localhost"
$env:DB_PORT = "3306"
$env:DB_NAME = "autodrive"
$env:DB_USER = "<database-user>"
$env:DB_PASSWORD = "<database-password>"
```

The empty password is intended only for local development. Use a dedicated database
account and protected password outside local development. Do not commit credentials.

The database must already exist and have the schema below. A baseline user, customer,
and available car are included in the live development database used for this project;
new installations must create equivalent records before creating rentals.

The database schema must provide these column names:

- `cars`: `Car_ID`, `Plate_Number`, `Brand_Model`, `Daily_Rate`, `Current_Mileage`, `Status`
- `customers`: `Customer_ID`, `National_ID`, `Full_Name`, `Phone_Number`, `License_Number`
- `rentals`: `Rental_ID`, `Customer_ID`, `Car_ID`, `User_ID`, `Planned_Pickup_At`,
  `Planned_Return_At`, `Actual_Pickup_At`, `Actual_Return_At`, `Start_Mileage`,
  `End_Mileage`, `Agreed_Daily_Rate`, `Rental_Status`
- `payments`: `Payment_ID`, `Rental_ID`, `Amount`, `Late_Fee`, `Payment_Date`,
  `Payment_Method`, `Payment_Status`
- `users`: `User_ID`, `Username`, `Password_Hash`, `Role`

## Compile

From the project root:

```powershell
javac -encoding UTF-8 -Xlint:all -cp "lib/mysql-connector-j-26.10.0.jar;lib/jbcrypt-0.4.jar" -d out (Get-ChildItem -Path src -Filter *.java -Recurse).FullName
```

## Run

```powershell
java -cp "out;lib/mysql-connector-j-26.10.0.jar;lib/jbcrypt-0.4.jar" com.autodrive.Main
```