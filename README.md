# OOP2AssignmentPet
The Pet Management System is a Java application that demonstrates the main principles of object-oriented programming
The application represents different types of pets and their owners. Each pet has personal information and a medical record.

**OOP Concepts**

1.Encapsulation

All fields are private. Getters and setters provide controlled access to data. Validation prevents invalid values.

2.Inheritance

Dog and Cat extend Pet. Puppy extends Dog.

3.Method Overriding

Dog, Cat and Puppy override inherited methods such as calculateCareCost().

4.Composition

Pet owns a MedicalRecord object, which is created inside its constructor.

5.Aggregation

Pet references an Owner object created outside the Pet class. One owner can be shared by multiple pets.

6.Polymorphism

Different pet objects provide different implementations of calculateCareCost().



**How to Run**

Open the project in IntelliJ IDEA.

Open Main.java.

Run the main() method to see the application demonstration.

Open PetTest.java.

Run its main() method to execute the tests.

**Testing**

The PetTest class contains nine checks covering:

Method overriding.

Inheritance.

Aggregation.

Composition.

Boundary validation.

Exception handling.

Unique ID generation.