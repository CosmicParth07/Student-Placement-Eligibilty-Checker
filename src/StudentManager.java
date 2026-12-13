import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    private StudentDAO dao = new StudentDAO();

    // false ho to program sirf memory me chalega (DB band ho tab bhi crash nahi)
    private boolean dbAvailable = false;

    // Program start hote hi database se students load karo
    public void loadFromDatabase() {

        try {

            dao.createTable();

            students.addAll(dao.getAll());

            dbAvailable = true;

            System.out.println("Database connected. Students loaded: "
                    + students.size());

        } catch (SQLException e) {

            System.out.println("Database not available: " + e.getMessage());
            System.out.println("Running without database (data will not be saved).");
        }
    }

    // Common validation - Add, Update aur CSV import teeno me use hoti hai
    private void validate(Student s) throws InvalidStudentException {

        if (s.getStudentId() <= 0) {
            throw new InvalidStudentException("Student ID must be positive!");
        }

        if (s.getName() == null || s.getName().trim().isEmpty()) {
            throw new InvalidStudentException("Name cannot be empty!");
        }

        if (s.getCgpa() < 0 || s.getCgpa() > 10) {
            throw new InvalidStudentException("CGPA must be between 0 and 10!");
        }

        if (s.getTenthPercentage() < 0 || s.getTenthPercentage() > 100
                || s.getTwelfthPercentage() < 0
                || s.getTwelfthPercentage() > 100) {
            throw new InvalidStudentException(
                    "Percentage must be between 0 and 100!");
        }

        if (s.getBacklogs() < 0) {
            throw new InvalidStudentException("Backlogs cannot be negative!");
        }
    }

    // synchronized: do threads ek saath add karein to list kharab na ho
    public synchronized void addStudent(Student student)
            throws InvalidStudentException {

        validate(student);

        if (searchStudent(student.getStudentId()) != null) {

            throw new InvalidStudentException(
                    "Student ID already exists!"
            );
        }

        if (dbAvailable) {

            try {

                dao.insert(student);

            } catch (SQLException e) {

                throw new InvalidStudentException(
                        "Database error: " + e.getMessage());
            }
        }

        students.add(student);
    }

    public void updateStudent(Student student)
            throws InvalidStudentException {

        validate(student);

        if (dbAvailable) {

            try {

                dao.update(student);

            } catch (SQLException e) {

                throw new InvalidStudentException(
                        "Database error: " + e.getMessage());
            }
        }
    }

    public boolean deleteStudent(int id) {

        Student s = searchStudent(id);

        if (s == null) {
            return false;
        }

        if (dbAvailable) {

            try {

                dao.delete(id);

            } catch (SQLException e) {

                System.out.println("Database error: " + e.getMessage());
                return false;
            }
        }

        students.remove(s);

        return true;
    }

    public void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        printList(students);
    }

    // Generic method: Student ya uski kisi bhi subclass ki list print karega
    public <T extends Student> void printList(List<T> list) {

        for (T s : list) {

            System.out.println("\n-------------------");

            s.displayDetails();
        }
    }

    public Student searchStudent(int id) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getStudentId() == id) {
                return students.get(i);
            }
        }

        return null;
    }

    // Naam se search (Stream + filter use kiya hai)
    public List<Student> searchByName(String keyword) {

        return students.stream()
                .filter(s -> s.getName().toLowerCase()
                        .contains(keyword.toLowerCase()))
                .toList();
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public boolean isDbAvailable() {
        return dbAvailable;
    }
}
