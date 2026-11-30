
# Campus Lost & Found Registry

A simple terminal-based Java application that helps manage lost and found items within a college campus. Students can register lost or found items, search for items, submit claims, and track claim requests.

## About the Project

Campus Lost & Found Registry is a Java-based project developed to make the process of reporting and finding lost items easier in a college campus.

Instead of managing lost and found information manually, this application stores item records in an SQLite database. Users can register items, search for found items, and submit claims. Staff can also review pending claim requests.

The project is terminal-based and uses a menu-driven interface.

## Features

- Register Lost Items
- Register Found Items
- View Unclaimed Items
- Search Found Items
- Submit Claims for Items
- Review Pending Claims (Staff)
- View Reports
- Store records permanently using SQLite
- Simple menu-driven terminal interface

## Technologies Used

- **Java 17** – Main programming language
- **SQLite** – Database for storing items and claims
- **JDBC** – Connecting Java with SQLite
- **Maven** – Project management and dependency handling
- **Eclipse / VS Code** – Development environment

## Project Structure

```text
CampusLostFoundRegistry/
│
├── pom.xml
├── README.md
├── run.bat
│
└── src/
    └── main/
        └── java/
            └── com/
                └── campus/
                    └── registry/
                        ├── Main.java
                        ├── Item.java
                        ├── Claim.java
                        ├── Database.java
                        └── RegistryService.java
```

## Database

The project uses SQLite, which stores the data in a local database file named:

`campus_registry.db`

### Items Table

Stores information about lost and found items.

| Column | Description |
|---|---|
| id | Unique ID of the item |
| name | Name of the item |
| category | Item category |
| description | Item details |
| date | Date of loss or finding |
| location | Location where the item was lost or found |
| type | Lost or Found |
| status | Current status of the item |

### Claims Table

Stores claim requests submitted by users.

| Column | Description |
|---|---|
| id | Unique claim ID |
| item_id | ID of the related item |
| claimant | Name of the person submitting the claim |
| details | Claim details |
| status | Pending or other claim status |
| submitted_on | Claim submission date |

## How to Run the Project

### Requirements

- Java JDK 17 or above
- Maven
- Eclipse or VS Code


## Application Menu

The application provides options such as:

1. Register Lost Item
2. Register Found Item
3. View Unclaimed Items
4. Search Found Items
5. Submit a Claim
6. Review Pending Claims
7. View Reports
0. Exit

## Concepts Used

- Object-Oriented Programming (OOP)
- Java Classes and Objects
- Encapsulation
- Methods
- Conditional Statements
- Loops
- Exception Handling
- JDBC Database Connectivity
- SQL Queries
- Maven Project Management

## Future Improvements

- Add user authentication
- Add email notifications
- Create a graphical user interface
- Add image upload for found items
- Improve claim verification
- Add an admin dashboard

## Project Purpose

This project was developed as a college-level Java project to understand how Java applications work with databases and how real-world problems can be solved using programming.

---

**Developed as a college Java project.**
