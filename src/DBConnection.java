import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

// JDBC connection yahi se milta hai.
// URL, user, password db.properties file se padhe jaate hain
public class DBConnection {

    private static String url = "jdbc:mysql://localhost:3306/placement_db";
    private static String user = "root";
    private static String password = "";

    static {

        Properties props = new Properties();

        try (FileReader reader = new FileReader("db.properties")) {

            props.load(reader);

            url = props.getProperty("db.url", url);
            user = props.getProperty("db.user", user);
            password = props.getProperty("db.password", password);

        } catch (IOException e) {

            System.out.println("db.properties not found, using default settings.");
        }
    }

    public static Connection getConnection() throws SQLException {

        // Driver jar classpath me ho to DriverManager khud driver dhoondh leta hai
        return DriverManager.getConnection(url, user, password);
    }

    public static String getUrl() {
        return url;
    }
}

