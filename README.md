# CSA09 – Programming in Java (Assignment 1 – CO1)

**Student Name:** N. Jashwanth Royal  
**Register Number:** 192424256  
**Course:** CSA0904 – Programming in Java (Slot D, HS1 Dec – Mar 2027)  
**Scenario:** Community Health-Centre Appointment and Queue Management System  

## Environment
- **Java Version:** OpenJDK 21 (LTS)
- **OS:** Windows

## Repository Structure
- `Q1/` – Problem analysis, candidate classes, responsibilities, and business rules (`analysis.md`)
- `Q2/` – Data types, jagged-array schedule representation, and sample data (`DataRepresentationDemo.java`)
- `Q3/` – SIMATS-standard pseudocode for slot allocation & priority queue selection (`pseudocode.md`)
- `Q4/` – `Patient`, `Doctor`, `Appointment`, `Bill` classes and constructor overloading (`Q4Demo.java`)
- `Q5/` – `static` members, multi-branch analysis, and object life cycle (`Q5StaticLifecycleDemo.java`)
- `Q6/` – Inheritance hierarchy (`WalkInPatient`, `AppointmentPatient`, `EmergencyPatient`) (`Q6InheritanceDemo.java`)
- `Q7/` – Method overriding, overloading, runtime polymorphism, `equals`/`hashCode` (`Q7PolymorphismDemo.java`)
- `Q8/` – Abstract class & interfaces (`Notifiable`, `Payable`, `QueueEligible`) (`Q8AbstractionDemo.java`)
- `Q9/` – Encapsulation, packages (`model`, `service`, `application`), and validation (`src/`)
- `Q10/` – Integrated prototype, test suite, and tele-consultation + subsidised fee extension (`src/`)
- `CSA09_Assignment1_CO1_Report.docx` – Complete written report with diagrams, pseudocode, test tables, and evidence

## Compilation & Execution
For standalone demos (Q2, Q4–Q8):
```powershell
javac Q4/Q4Demo.java
java -cp Q4 Q4Demo
```

For packaged projects (Q9 and Q10):
```powershell
javac -d Q10/out (Get-ChildItem -Recurse -Filter *.java Q10/src | ForEach-Object FullName)
java -cp Q10/out application.HealthCentreApp
```
