import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

// DAO = Data Access Object. Saara SQL (CRUD) sirf is class me hai.
public class StudentDAO {

    // Table banao agar pehle se nahi hai
    public void createTable() throws SQLException {

        String sql = "CREATE TABLE IF NOT EXISTS students ("
                + "student_id INT PRIMARY KEY, "
                + "name VARCHAR(100) NOT NULL, "
                + "cgpa DOUBLE, "
                + "tenth DOUBLE, "
                + "twelfth DOUBLE, "
                + "backlogs INT)";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            st.executeUpdate(sql);
        }
    }

    // CREATE
    public void insert(Student s) throws SQLException {

        String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getName());
            ps.setDouble(3, s.getCgpa());
            ps.setDouble(4, s.getTenthPercentage());
            ps.setDouble(5, s.getTwelfthPercentage());
            ps.setInt(6, s.getBacklogs());

            ps.executeUpdate();
        }
    }

    // READ (saare students)
    public ArrayList<Student> getAll() throws SQLException {

        ArrayList<Student> list = new ArrayList<>();

        String sql = "SELECT * FROM students ORDER BY student_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            // ResultSet ke har row ko Student object me convert karo
            while (rs.next()) {

                list.add(new Student(
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getDouble("cgpa"),
                        rs.getDouble("tenth"),
                        rs.getDouble("twelfth"),
                        rs.getInt("backlogs")));
            }
        }

        return list;
    }

    // UPDATE
    public void update(Student s) throws SQLException {

        String sql = "UPDATE students SET name=?, cgpa=?, tenth=?, "
                + "twelfth=?, backlogs=? WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setDouble(2, s.getCgpa());
            ps.setDouble(3, s.getTenthPercentage());
            ps.setDouble(4, s.getTwelfthPercentage());
            ps.setInt(5, s.getBacklogs());
            ps.setInt(6, s.getStudentId());

            ps.executeUpdate();
        }
    }

    // DELETE
    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM students WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
        }
    }
}
