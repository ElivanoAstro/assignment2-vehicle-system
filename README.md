# Assignment 2: Vehicle Management System

Author: Orynbay Sayan, BDA-2604

## A. Project Overview
This project is a Vehicle Management System in Java. It stores different vehicles (a car, a motorcycle, and a truck) and their drivers. For each vehicle, the program starts the engine, prints the vehicle information, stops the engine, and prints the driver information. The program has six classes: Vehicle, Car, Motorcycle, Truck, Driver, and Main.

I used three main ideas in this project. Inheritance: Car, Motorcycle, and Truck extend the class Vehicle, so they get its fields and methods. Abstraction: Vehicle is an abstract class. It has two abstract methods, and every subclass writes its own version. Composition and aggregation: each Vehicle has a Driver, and one Driver can be used by many vehicles (for example, one driver drives a car and a motorcycle).

## B. Class Hierarchy

### Vehicle (superclass)

Vehicle is an abstract class, so we cannot create an object of it. It has two protected fields, brand and year, and one private field, driver. The constructor takes brand and year, and at the start the driver is null.

Methods:

- startEngine() and stopEngine() are abstract. They have no body, and every subclass must write them.
- displayInfo() prints the brand and the year. It is the same for all vehicles.
- setDriver() and getDriver() change and read the driver.
- showDriver() prints the driver information. If there is no driver, it prints "No driver assigned", so the program does not crash on null.

### Car, Motorcycle, and Truck (subclasses)

Each subclass extends Vehicle and has its own private fields:

- Car: doors and fuelType
- Motorcycle: hasSidecar
- Truck: capacity and numAxles

Each constructor calls super(brand, year) to send the brand and the year to the constructor of Vehicle. Then it sets its own fields.

### Overridden methods

Each subclass overrides startEngine() and stopEngine() with @Override:

- Car prints the fuel type and the number of doors when the engine starts.
- Motorcycle prints a different message if it has a sidecar.
- Truck prints the capacity and the number of axles.
- stopEngine() in each class prints that the engine is off.

### Driver

The Driver class has two private fields, name and licenseNumber, a constructor, and the method displayDriverInfo().

### Main
The Main class creates four vehicles and two drivers, assigns the drivers, and puts all vehicles in an array of Vehicle. Then a loop calls startEngine(), displayInfo(), stopEngine(), and showDriver() for each vehicle. One car has no driver on purpose, to check the null case.

The Main class creates four vehicles and two drivers, assigns the drivers, and puts all vehicles in an array of Vehicle. Then a loop calls startEngine(), displayInfo(), stopEngine(), and showDriver() for each vehicle. One car has no driver on purpose, to check the null case.

### Access modifiers

- private: the driver field in Vehicle, the fields of the subclasses, and the fields of Driver. Only the same class can use them.
- protected: brand and year in Vehicle. Vehicle and its subclasses can use them.
- public: the classes, constructors, and methods.

## C. Instructions to Compile and Run

Open a terminal in the src folder and run:

```
javac *.java
java Main
```

## D. Screenshots

This screenshot shows the output of the Main program.

![Program output](docs/screenshots/output.png)

This screenshot shows the output of the Main program.

## E. Reflection
In this assignment, I learned how inheritance works in Java. Car, Motorcycle, and Truck use the fields and methods of Vehicle, so I did not need to write the brand, the year, and displayInfo() three times. This made the design shorter and simpler. Method overriding helped me to give each vehicle its own behavior: all vehicles have startEngine() and stopEngine(), but a car, a motorcycle, and a truck print different messages. Because of this, one loop over an array of Vehicle can work with all vehicle types.

I also had some difficulties. It was hard for me to understand why we cannot create an object of an abstract class and why abstract methods have no body. At first, I did not understand super(brand, year) in the constructors of the subclasses. The difference between protected and private was also difficult: brand and year are protected, so the subclasses can use them, but the other fields are private, so only their own class can use them. It also took time to understand the link between Vehicle and Driver, and how one driver can be used by two vehicles. I learned to check null, so a vehicle without a driver does not crash the program.