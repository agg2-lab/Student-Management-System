# Student Management System (Java, Console App)

A console-based student management system with **role-based login** (Student / Professor / Admin) to manage courses, users, enrollments, and grades.

## Features

### Student
- View course catalog
- Add a course (checks **time conflicts** + **capacity**)
- Drop a course
- View schedule
- View grades

### Professor
- View courses you teach
- View students enrolled in your courses

### Administrator
- View / add / delete courses  
  - Prevents duplicate course IDs  
  - Checks professor time conflicts when adding a course
- View / add / delete students (prevents duplicate IDs + usernames)
- View / add / delete professors (won’t delete if assigned to courses)

## Tech Stack
- Java
- JUnit 4 (tests)

## Project Structure
```text
.
├── Controller.java
├── users/
│   ├── User.java
│   ├── Student.java
│   ├── Professor.java
│   └── Admin.java
├── src/
│   ├── courses/
│   │   └── Course.java
│   └── files/
│       └── FileInfoReader.java
├── courseInfo.txt
├── studentInfo.txt
├── profInfo.txt
├── adminInfo.txt
└── *Test.java
