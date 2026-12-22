# assignment2_oop
A. Project Overview
This project, which is a vehicle management system, has an abstract class Vehicle, three subclasses (Car, Motorcycle and Truck), a Driver class, and a Main class that tests them.

Vehicle stores the data that all vehicles share (brand, year and driver). Car, Motorcycle and Truck add their own data and start and stop their engines in their own way. Driver stores a name and a license number. Main creates vehicles and drivers, assigns the drivers, puts the vehicles into an array and processes it with a loop.

Topics from class used in this project:
Data types: String, int, double, boolean
Conditions: if statements for checking null values
Loops: a for loop to go through the array
Arrays: Vehicle[] in Main
Inheritance: Car, Motorcycle and Truck extend Vehicle, and use super
Abstraction: Vehicle is an abstract class with abstract methods
Method overriding and polymorphism: each subclass has its own version of the methods
Encapsulation: private and protected fields
Association: each Vehicle has a Driver, and one Driver can have several vehicles

B. Class Hierarchy
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck

Vehicle is the superclass. Car, Motorcycle and Truck are its direct subclasses.

Vehicle Fields: brand, year, driver. Constructor: Vehicle(String brand, int year). Methods: startEngine() and stopEngine() are abstract. displayInfo() prints the brand and year. getYear(), getDriver() and setDriver() give access to the private fields. showDriver() prints the driver, or a message if there is no driver.

Car Fields: doors, fuelType. Constructor: calls super(brand, year), then sets its own fields.

Motorcycle Field: hasSidecar. Constructor: calls super(brand, year), then sets its own field.

Truck Fields: capacity, numAxles. Constructor: calls super(brand, year), then sets its own fields.

Driver Fields: name, licenseNumber, vehicleCount. Method: displayDriverInfo() prints the name and license number.

Overridden methods Each subclass overrides startEngine() and stopEngine() to print its own message. Each also overrides displayInfo(): it calls super.displayInfo() and then prints its own fields.

Access modifiers
private: year, driver, the subclass fields, name and licenseNumber can be used only inside their own class.
protected: brand can be used directly by the subclasses (and by classes in the same package).
default (no modifier): vehicleCount can be used only by classes in the same package.
public: constructors and methods that other classes call.

Composition and aggregation The assignment describes the Vehicle and Driver link as composition. In this code the drivers are created in Main and can exist without a vehicle, so strictly it is aggregation. One driver can be assigned to several vehicles.

C. How to Compile and Run
cd src
javac *.java
java Main

D. Screenshots
I uploaded PDF files with screenshots and the UML diagram separately.

E. Reflection
In this assignment I learned how to build a class hierarchy. Inheritance made the design simpler, because brand, year, driver and the common methods are written only once in Vehicle, and the three subclasses reuse them. Method overriding helped to customize behavior: each vehicle starts and stops in its own way, but Main can treat all of them as Vehicle objects and call their methods in one loop.
The hardest part was choosing access modifiers. A private field cannot be used directly in a subclass, so I made brand protected. However, protected also allows access from other classes in the same package. Default access was confusing because it has no keyword, so it is easy to use it by accident. I also had to check for null, because a vehicle may have no driver.
