# Student Placement Eligibility Checker (Final Evaluation)

Console based Core Java project + JDBC (SQL).

## Run kaise karein
- Windows: `run.bat` double click karo (ya terminal me chalao)
- Linux/Mac: `./run.sh`
- IntelliJ: `src` ko source folder banao, `lib/sqlite-jdbc.jar` ko Libraries me add karo,
  aur working directory project root rakho (taaki db.properties mil jaye). Main run karo.

## Database
- Student records are stored through JDBC in the configured SQL database.
- Default configuration: SQLite (`placement.db` database file automatically create hoti hai).
- MySQL use karne ke liye `db.properties` me MySQL settings configure karo, `schema.sql` run karo, aur MySQL Connector/J jar `lib/` folder me add karo.
- Agar database connect na ho to program crash nahi hota; woh temporary in-memory mode me chalta hai.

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
| Generic method `<T extends Student> printList` | StudentManager | Generics |
| db.properties read karna | DBConnection | File handling |

## Folder structure
```
src/   -> saari .java files
lib/   -> sqlite-jdbc.jar
db.properties, schema.sql, run.bat, run.sh
TEAM_WORK_DIVISION.md
```
