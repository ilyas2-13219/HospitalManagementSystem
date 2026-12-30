# Hospital Management System

A Java console application demonstrating data abstraction, encapsulation, inheritance, polymorphism, interfaces, and object relationships.

## Requirements
- Java JDK 17 or later
- IntelliJ IDEA (or another Java IDE)

## Run
1. Open the `HospitalManagementSystem` folder in IntelliJ IDEA.
2. Set the project SDK to JDK 17 or later.
3. Open `Main.java`.
4. Run `Main.main()`.

All Java files use the default package, so they can be compiled together:
```bash
javac *.java
java Main
```

## Classes and design
- `Person` is the superclass of `Patient` and `Doctor`.
- `Patient` implements the `Billable` interface.
- `Department` aggregates existing `Doctor` objects; doctors can exist independently.
- `Appointment` associates existing `Patient` and `Doctor` references.
- `Appointment` creates and owns its `AppointmentDetails` object (composition).
- `Person[]` demonstrates runtime polymorphism through `displayInfo()`.

`Person` is the direct superclass of `Patient` and `Doctor`. `Object` is their indirect superclass because every Java class ultimately inherits from `Object`. The overridden `toString()` method demonstrates overriding an `Object` method.

## Access modifiers
- `id` is `protected` and is used by `Patient.getPatientCode()`.
- `name` and `age` are `private` and accessed through getters.
- A package-private `Person.personSummary()` helper is called by `Department` in the same package.
- Object state is exposed through public methods, not public mutable fields.

## Sample data
The application starts with three patients, three doctors, two departments, and three appointments. IDs are generated centrally by `Person`, so they are unique across patients and doctors.
