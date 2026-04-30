# Programming – Java (i2jp)

Laboratory project for a Java programming course.

---

## Project Structure

    src/
    ├── Hello.java, HelloDate.java, HelloDate2.java    – first programs
    ├── BMI.java                                        – BMI calculator
    ├── BirthdayCalc.java, BirthdayInfo.java            – birthday calculations
    ├── DayNumber.java, DayOfWeek.java, Weekend.java    – day-related operations
    ├── Factorial.java, FizzBuzz.java, PrimeCheck.java  – algorithms
    ├── LeapYear.java                                   – leap year check
    ├── LoopNumbers.java, SumNumbers.java               – loops and sums
    ├── MultiplicationTable.java                        – multiplication table
    ├── SafeDivision.java                               – division with exception handling
    ├── WordCounter.java                                – word counter
    ├── GradesStats.java                                – grade statistics
    ├── NumberFile.java, FileReaderExample.java         – file operations
    ├── CopyFile.java                                   – file copying
    └── i2jp/
        ├── log/                                        – logging demos (log4j2)
        └── oop/                                        – OOP project (lab 5–6+)
            ├── Person.java            – base class with auto-generated ID
            ├── Student.java           – extends Person, stores grades
            ├── Group.java             – student group, CSV import/export
            ├── GroupRegistry.java     – tracks student-to-group assignments
            ├── GroupRepository.java   – group repository
            ├── StudentRepository.java – student repository
            ├── AppConfig.java         – application configuration
            ├── CsvFormatException.java – custom exception for CSV errors
            └── Main.java              – interactive console menu

---

## Running the Project

Requirements: Java 17+, IntelliJ IDEA (or any other IDE).

Libraries (in `lib/`):
- log4j-api-2.25.4.jar
- log4j-core-2.25.4.jar

Open the project in IntelliJ, set `src` as the source root,
add the jars from `lib/` to the classpath, and run `Main.java`.

---

## OOP Module – Student & Group Manager

An interactive console application for managing students and groups.

Menu options:

    1)  Load students from CSV
    2)  Load groups from CSV
    3)  Save students to CSV
    4)  Save groups to CSV
    5)  Add new student
    6)  Add new group
    7)  Assign student to group
    8)  Remove student from group
    9)  Show all students
    10) Show all groups
    11) Show group details
    0)  Exit

Student CSV format (delimiter from AppConfig, default `;`):

    id;index;firstName;lastName;DD.MM.YYYY;GENDER;[grade1,grade2,...]

Group CSV format:

    name;description;[id1,id2,...]

---

## Logging

The project uses log4j2. Configuration file: `src/log4j2.xml`.
Logs are written to `logs/app.log` and printed to the console.

---

## Lab Progress

- Lab 1 — first programs, types, input/output
- Lab 2 — conditionals, dates
- Lab 3 — loops, arrays, algorithms
- Lab 4 — files, exceptions, error handling
- Lab 5 — OOP: classes, inheritance, collections, CSV export
- Lab 6 — OOP: CSV import, custom exceptions, log4j2 logging