import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static String url = "jdbc:mysql://localhost:3306/student_result_db";
    static String username = "root";
    static String password = "Hazeedsha@1421.,"; 
    public static Connection getConnection() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, username, password);
        } 
        catch (Exception e) {
            System.out.println("Database Connection Error");
            e.printStackTrace();
        }

        return con;
    }
}