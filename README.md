# Student Grade Tracker

A console-based Java program for entering and managing student grades.

## Features
- Add and remove students
- Add grades (0-100) to any student
- Average, highest and lowest score for each student, with a letter grade
- Class-wide average, highest and lowest score, plus top and lowest student
- Summary report table of all students
- Input validation (invalid numbers, empty or duplicate names, out-of-range grades)

## Data Structures
- `ArrayList<Student>` stores all students
- `ArrayList<Double>` inside each `Student` stores that student's grades

## Requirements
- Java 14 or newer (the program uses `switch` with `->`)

## How to Run
```
javac StudentGradeTracker.java
java StudentGradeTracker
```

## Usage
The program shows a menu:

```
1. Add a student
2. Add grades to a student
3. View a student's details
4. Summary report (all students)
5. Remove a student
6. Exit
```

Type the number of an option and press Enter. When entering grades, type `-1` to finish.

## Letter Grade Scale (based on average)
| Average | Grade |
|---------|-------|
| 90+     | A     |
| 80-89   | B     |
| 70-79   | C     |
| 60-69   | D     |
| below 60| F     |

## Sample Summary Report
```
+----------------------+--------+---------+---------+---------+-------+
| Student              | Grades | Average | Highest | Lowest  | Grade |
+----------------------+--------+---------+---------+---------+-------+
| Asha                 |      3 |   82.50 |   90.00 |   72.00 |     B |
| Rahul                |      2 |   77.50 |   95.00 |   60.00 |     C |
| Meera                |      0 |       - |       - |       - |     - |
+----------------------+--------+---------+---------+---------+-------+
```

## Notes
Data is held in memory only and is lost when the program exits.
