# Patient Record System

The **Patient Record System** is a Java console-based application designed to manage basic hospital records for patients. It uses **Object-Oriented Programming (OOP)** concepts such as **inheritance, encapsulation, and polymorphism** to model real-world entities like patients, inpatients, and outpatients.

## Project Overview

* The system defines a base class `Person` with common attributes (name, age, gender).
* A `Patient` class extends `Person` and adds patient-specific details (ID, disease, admission date).
* Specialized classes `InPatient` and `OutPatient` extend `Patient` to represent different categories of patients.
* The application allows admitting patients, recording their details, and displaying structured information.

## Key Features

* Create patient records with personal and medical details.
* Support for both **InPatients** (room number, days admitted) and **OutPatients** (appointment, consulting doctor).
* Admit and discharge patients.
* Display complete details in a structured format.

## OOP Concepts Applied

* **Inheritance** → `Person` → `Patient` → `InPatient` and `OutPatient`.
* **Encapsulation** → Getters and Setters for controlled access to attributes.
* **Polymorphism** → Method overriding to display different patient details.
* **Abstraction of real-world entities** into classes.

## Technologies & Tools

* **Java** (Core Java, OOP)
* **IDE / Text Editor**: IntelliJ IDEA, Eclipse, Netbeans or VS Code
* **Console Output** for interaction

## How to Run

1. Clone the repository:

   ```bash
   https://github.com/rawahazkhan/Patient-Record-System.git
   ```
2. Open the project in your IDE (or VS Code).
3. Compile the program:

   ```bash
   javac PatientRecordSystem.java
   ```
4. Run the program:

   ```bash
   java PatientRecordSystem
   ```

## Usage Example

When executed, the program outputs patient records like this:

```text
Patient Aysha admitted on 01-05-2025  
***** Patient Information *****  
- Name: Aysha  
- Patient ID: IP123  
- Disease: Flu  
- Admission Date: 01-05-2025  
- Room Number: 123  
- Days Admitted: 5  

***** Patient Information *****  
- Name: Zara  
- Patient ID: OP456  
- Disease: Stomach ache  
- Admission Date: 02-05-2025  
- Appointment Date: 05-05-2025  
- Consulting Doctor: Dr. Ahmed  
```
