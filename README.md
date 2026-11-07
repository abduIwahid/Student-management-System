# Student Management System

A console-based **Java** application built for the Programming Fundamentals (PF) course, using basic programming constructs, collections, and file handling.

## Features

Menu-driven program:

1. **Add Student** — register a new student (ID, name, age, program, semester, marks)
2. **View All Students** — list every stored record
3. **Search Student by ID** — find a single record instantly
4. **Delete Student by ID** — remove a record
5. **Exit**

## Implementation notes

- Student fields are stored in parallel `ArrayList` collections (IDs, names, ages, programs, semesters, and per-student marks arrays)
- Input validation with exception handling around menu choices and numeric input
- Single-file program: `pfproject.java`

## Repository contents

```
Student Management System/
├── pfproject.java                          # Complete application (single file)
├── Student_Management_System_Report.pdf    # Project report
└── Student_Management_System_Report.docx   # Project report (editable)
```

## Run locally

```bash
javac pfproject.java
java pfproject
```

## Author

**Abdul Wahid** — BS Artificial Intelligence, COMSATS University Islamabad (Attock Campus)
GitHub: [github.com/abduIwahid](https://github.com/abduIwahid)
