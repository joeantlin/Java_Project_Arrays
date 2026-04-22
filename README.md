# Java Console Systems: Hotel Booking and Inventory Management

## Overview

This repository contains a Java console application that combines **two menu-driven systems** in one program:

* a **Hotel Booking System** for reserving, canceling, and checking out rooms
* an **Inventory Management System** for viewing stock, adding products, and updating quantities

The project was built as coursework in Java and focuses on core programming fundamentals such as **arrays, methods, loops, input validation, formatted console output, and simple data management without external libraries or databases**.

This project demonstrates how I designed user-focused terminal programs that guide the user through clear prompts, validate incorrect input, and manage changing data in memory.

## Why This Project Matters

This project shows my ability to:

* build **interactive console applications** in Java
* break a larger problem into **reusable methods**
* manage application state using **parallel arrays**
* protect a program from bad input with **validation methods**
* present data clearly using **formatted terminal tables and menus**
* think through tradeoffs when working within the concepts covered in an introductory programming course

## Project Components

### 1) Hotel Booking System

The hotel module allows a user to:

* view available rooms
* book one or more rooms
* cancel an existing reservation
* check out and receive a final bill
* answer discount questions for member, senior, and student pricing

#### How it works

* The program begins by asking the user whether they want to **book a room** or **manage inventory**.
* If the user selects the hotel path, the program initializes:

  * an array of available room types
  * a second array that tracks booked rooms
* When a room is booked, that room is copied into the booked array and marked unavailable in the available-room array.
* The user can keep booking, cancel a reservation, or check out.
* During checkout, the program counts booked rooms, applies qualifying discounts, and prints a formatted cost breakdown.

#### Key technical ideas used

* arrays for tracking room availability and reservations
* methods to separate booking, canceling, menu handling, and checkout logic
* input validation for menu choices and numeric room selection
* conditional discount calculations
* formatted output for readable terminal interaction

### 2) Inventory Management System

The inventory module allows a user to:

* display products in a formatted table
* sort inventory by quantity
* identify low-stock items
* add a new item with validated inputs
* update the quantity of an existing product

#### How it works

* The inventory system starts with three parallel arrays:

  * product names
  * quantities
  * prices
* The program sorts inventory by quantity using a **bubble sort** so lower-stock items appear first.
* It prints the inventory in table form and flags items with low quantity.
* A user can add a new item, which creates larger arrays and copies existing data into them.
* A user can also update stock by selecting an item number and entering a new quantity.

#### Key technical ideas used

* parallel arrays to simulate table-like columns
* bubble sort applied across multiple related arrays
* copying arrays into larger arrays when adding items
* validation for price and quantity input
* reusable display logic for inventory output

## Technical Highlights

### Strong input validation

A major strength of this project is that the application does not assume the user always enters correct input. The program includes shared validator methods for integers and doubles to reduce crashes and keep the user on track.

### Modular design

The project is organized into methods for each major task. For example, room booking, room cancelation, checkout, inventory display, item addition, and stock updates are handled separately. This makes the program easier to read, test, and improve.

### User-friendly terminal output

A lot of attention was given to printed menus, prompts, separators, and tables so the program feels organized and easy to follow in the console.

### Problem-solving within course constraints

Instead of classes, objects, or databases, the program uses arrays and method-based logic to manage changing program state. That shows the ability to work effectively within the tools and topics available at the time while still producing a complete interactive program.

## Example User Flows

### Hotel flow

1. User chooses **Book a Room**
2. User selects an available room number
3. User books another room
4. User cancels one reservation
5. User checks out
6. User answers discount questions
7. Program prints cost, discount, and final total

### Inventory flow

1. User chooses **Manage Inventory**
2. Program displays products sorted by quantity
3. User adds a new item
4. Program validates name, price, and quantity
5. User updates an existing product's stock
6. Program redisplays the sorted inventory and low-stock warnings

## Skills Demonstrated

* Java
* console application development
* arrays and parallel arrays
* loops and conditionals
* method decomposition
* input validation
* formatted output with `printf`
* sorting logic
* data synchronization across related structures
* debugging and iterative improvement

## What I Learned

Through this project, I strengthened my ability to build interactive programs that maintain changing state and respond safely to user input. I also learned the importance of structuring code into focused methods, especially as a project grows longer and more complex.

The inventory portion especially reinforced the challenge of keeping multiple arrays synchronized, while the hotel portion helped me practice program flow, branching logic, and calculation-based output.

## Future Improvements

If I continue developing this project, I would improve it by:

* splitting the two systems into separate classes or separate projects
* replacing parallel arrays with custom objects such as `Room` or `Product`
* storing data in files or a database so information persists between runs
* adding room-specific pricing instead of a single room rate
* improving the cancellation and booking experience with clearer status tracking
* adding unit tests for validation and calculation methods
* creating a graphical interface or web version in the future

## How to Run

1. Open the project in a Java IDE such as Eclipse.
2. Run `Main.java`.
3. At launch, choose one of the following:

   * `B` for the Hotel Booking System
   * `M` for the Inventory Management System
4. Follow the prompts in the console.

## File Structure

```text
src/
└── Main.java
```

## Notes

This repository reflects an early Java project designed to practice core programming concepts. One design decision I would change in a later version is separating the hotel and inventory systems into different files or classes for better maintainability as the codebase grows.

## Author

**Joe Linares**

Course project for **CIS 2900**
