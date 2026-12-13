# Assignment 1: Object-Oriented Student Management System

**Author:** Orynbay Sayan, BDA-2604

## A. Project Overview

This project is a console program in Java that stores students and a course and calculates statistics. It shows the average GPA, the best student, credits, honors students, the instructor, the course name, and majors. The program has three classes: `Student`, `Course`, and `Main`. In this program, we used classes, objects, private fields, getters, setters, arrays, loops, and if-else statements. We used topics from the first week of study at AITU.

## B. Class Descriptions

### Student

The `Student` class stores the most important data about a student. It stores credits and GPA, and it detects honors students. The class has five private fields: `name`, `id`, `major`, `gpa`, and `credits`. The constructor takes `name`, `id`, and `major`, and it sets `gpa` to 0.0 and `credits` to 0. The class also has these methods:

- `addCredits(int c)` increases the credits.
- `updateGPA(double newGPA)` changes the GPA (it must be from 0.0 to 4.0).
- `isHonors()` returns `true` if the GPA is 3.5 or higher.
- `toString()` returns text about the student.
- Getters and setters read and change the fields.

### Course

The `Course` class stores three private fields: `courseName`, `instructor`, and the array `students` of type `Student[]`. The constructor takes the course name, the instructor name, and the array size, and it creates an empty array of that size. The class also has these methods:

- `addStudent(Student s, int index)` puts a student into the array and checks that the index is valid.
- `courseAverageGPA()` returns the average GPA of all students in the course and skips empty places.
- `highestCreditStudent()` returns the student with the most credits.
- `toString()` returns a short description of the course.

**Composition:** the course contains an array of `Student` objects, so a `Course` is built from students.

### Main

**Part 1:** The program creates three students, changes their GPA and credits, and prints them on the screen. Then it creates a course, adds the students to it, and prints information about the course, the student with the most credits, and the average GPA.

**Part 2:** The program creates an array of five students and processes it with three static methods:

- `getTopStudent(Student[] arr)` returns the student with the highest GPA.
- `countHonors(Student[] arr)` counts the students with a GPA of 3.5 or higher.
- `totalCredits(Student[] arr)` returns the sum of the credits of all students.
- 
## C. Instructions to Compile and Run
Open a terminal in the `src` folder and run:

```
javac *.java
java Main
```

## D. Screenshots

The screenshot below shows the output of the `Main` program. It includes the students, the course information, the student with the most credits, the average GPA, and the results of the three static methods.
![Program output](docs/screenshots/output.png) 

## E. Reflection

In this assignment, I learned how classes, objects, private fields, and arrays of objects work. I also learned how to use Git and GitHub and how to make commits. I remembered some parts of C++ and used them in this project. I understood how important it is to divide a Java program into classes instead of putting all the code in one place.

I also had some difficulties. It was hard for me to understand `this`, why commands cannot be written outside `main`, and how to work with `null` in an array. Later, I understood that encapsulation is useful because the fields are private, so other classes cannot change them directly. The checks (for example, GPA from 0.0 to 4.0) are written only once, inside the class. OOP makes the code easier to read, change, and reuse.