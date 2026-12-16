# Assignment 1: Student Management System

Author: Orynbay Sayan, BDA-2604

## A. Project Overview

This project is a console program in Java. It stores students and one course and shows some statistics: the average GPA, the student with the most credits, and the number of honors students. It also prints the course name, the instructor, and the major of each student. The program has three classes: Student, Course, and Main. I used classes, objects, private fields, getters, setters, arrays, loops, and if-else statements.

## B. Class Descriptions

### Student

The Student class stores data about one student. It has five private fields: name, id, major, gpa, and credits. The constructor takes name, id, and major. It sets gpa to 0.0 and credits to 0.

Methods:

- addCredits(int c) adds credits. The number must be positive.
- updateGPA(double newGPA) changes the GPA. The GPA must be from 0.0 to 4.0.
- isHonors() returns true if the GPA is 3.5 or higher.
- toString() returns the text about the student.
- Getters and setters read and change the fields. The setters setGpa and setCredits also check the value.

### Course

The Course class has three private fields: courseName, instructor, and students (an array of Student objects). The constructor takes the course name, the instructor name, and the size of the array.

Methods:

- addStudent(Student s, int index) puts a student into the array. It checks that the index is correct.
- courseAverageGPA() returns the average GPA of the students. It skips empty places in the array.
- highestCreditStudent() returns the student with the most credits.
- toString() returns a short description of the course.

The course has an array of Student objects, so Course is built from students.

### Main

Part 1: The program creates three students, changes their GPA and credits, and prints them. Then it creates a course, adds the students, and prints the course information, the student with the most credits, and the average GPA.

Part 2: The program creates an array of five students and uses three static methods:

- getTopStudent(Student[] arr) returns the student with the highest GPA.
- countHonors(Student[] arr) counts the students with GPA 3.5 or higher.
- totalCredits(Student[] arr) returns the sum of all credits.

## C. How to Compile and Run

Open a terminal in the src folder and run:

```
javac *.java
java Main
```

## D. Screenshots

This screenshot shows the output of the Main program.

![Program output](docs/screenshots/output.png)

## E. Reflection

In this assignment, I learned how classes, objects, private fields, and arrays of objects work. I also learned how to use Git and GitHub and how to make commits. I remembered some parts of C++ and used them here. Now I understand why it is better to divide a Java program into classes.

It was hard for me to understand the word this, why code cannot be written outside main, and how to work with null in an array. Later I understood that private fields are useful, because other classes cannot change them directly. The GPA check (from 0.0 to 4.0) is inside the Student class, so other classes cannot set a wrong GPA.