# Student Placement Eligibility Checker (Final Evaluation)

Console based Core Java project + JDBC (SQL).

## Run kaise karein
- Windows: `run.bat` double click karo (ya terminal me chalao)
- Linux/Mac: `./run.sh`
- IntelliJ: `src` ko source folder banao, `lib/sqlite-jdbc.jar` ko Libraries me add karo,
  aur working directory project root rakho (taaki db.properties mil jaye). Main run karo.

## Database
- Default: SQLite (`placement.db` file khud ban jaati hai, kuch install nahi karna)
- MySQL: `db.properties` me MySQL wali lines uncomment karo, `schema.sql` run karo,
  aur mysql-connector-j jar `lib/` folder me daalo.
- Agar DB connect na ho to program crash nahi hota, bina save kiye memory me chalta hai.

## Purane project se kya naya aaya
| Feature | File | Syllabus topic |
|---|---|---|
| Update / Delete student | StudentManager, Main | OOP, collections |
| Search by name (stream) | StudentManager | Stream API (filter) |
| Validation (CGPA 0-10, % 0-100 etc.) + custom exception | StudentManager, InvalidStudentException | Exceptions |
| JDBC CRUD (PreparedStatement, ResultSet) | DBConnection, StudentDAO | JDBC |
| Sort by CGPA / Name (lambda) / ID (Comparable) | StudentSorter, Student | Comparable/Comparator, Lambda |
| Multiple companies + add new company | CompanyManager, CompanyCriteria | Inheritance, polymorphism, abstraction |
| Check eligibility for all companies | EligibilityChecker | Polymorphism |
| Report with Stream (filter, map, sorted, average, max, joining) | StudentReport | Streams |
| Report file save in background thread (start, sleep, join, interrupt) | BackgroundTask | Multithreading |
| `synchronized addStudent` | StudentManager | Synchronization |
| CSV export / import (try-with-resources, multi-catch) | FileHandler | File handling |
| Generic method `<T extends Student> printList` | StudentManager | Generics |
| db.properties read karna | DBConnection | File handling |

## Folder structure
```
src/   -> saari .java files
lib/   -> sqlite-jdbc.jar
db.properties, schema.sql, students.csv (sample), run.bat, run.sh
TEAM_WORK_DIVISION.md
```
