# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
This project implements a console-based **Student Management System** in Java to practice object-oriented programming (OOP) fundamentals, arrays of objects, input validation, and Git workflow. It models individual students and academic courses, computes GPA and credit metrics, and processes a roster of students using static utility methods.

By combining `Student`, `Course`, and `Main`, the program shows how fields, constructors, encapsulation, composition, loops, and conditional checks work together in a structured Java application.

## B. Class Descriptions

### `Student`
* **Private fields:** `name` (`String`), `id` (`String`), `major` (`String`), `gpa` (`double`), and `credits` (`int`).
* **Constructor:** Accepts `name`, `id`, and `major`, validates non-empty inputs, and initializes `gpa` to `0.0` and `credits` to `0`.
* **Methods:**
  * Getters and setters for all fields with validation (GPA must be in `0.0`–`4.0`; credits cannot be negative).
  * `addCredits(int c)` adds positive credit values and rejects non-positive inputs.
  * `updateGPA(double newGPA)` updates the student's GPA through validation.
  * `isHonors()` returns `true` when `gpa >= 3.5`.
  * `toString()` returns a readable summary of the student's details.

### `Course`
* **Private fields:** `courseName` (`String`), `instructor` (`String`), and `students` (`Student[]`).
* **Constructor:** Accepts `courseName`, `instructor`, and array capacity, initializing `students = new Student[capacity]`.
* **Composition:** A `Course` *has-a* collection of `Student` objects stored in its internal `students` array.
* **Methods:**
  * `addStudent(Student s, int index)` places a `Student` into the given index while handling out-of-range indices and `null` values.
  * `courseAverageGPA()` computes the average GPA across non-null `Student` entries and safely returns `0.0` if none exist.
  * `highestCreditStudent()` iterates through enrolled students and returns the one with the highest credit count.
  * `toString()` returns a summary of the course, enrollment count, and average GPA.

### `Main`
Serves as the driver program for Part 1 (creating students, updating GPAs and credits, printing details via `toString()`, populating a `Course`, and printing course metrics) and Part 2 (processing an array of students with `getTopStudent`, `countHonors`, and `totalCredits`).

## C. Instructions to Compile and Run

From the `src` directory:

```bash
javac *.java
java Main