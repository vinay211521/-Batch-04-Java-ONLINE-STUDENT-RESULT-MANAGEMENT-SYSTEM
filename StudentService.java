import java.sql.*;
import java.util.Scanner;

public class StudentService {

    Scanner sc = new Scanner(System.in);

    public void studentLogin() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter Student Email:");
            String email = sc.nextLine();

            System.out.println("Enter Password:");
            String pass = sc.nextLine();

            String query = "SELECT * FROM students WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int studentId = rs.getInt("id");  

                System.out.println("Login Success");

                viewMyResult(studentId);

            } else {
                System.out.println("Invalid Login");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewMyResult(int studentId) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM results WHERE student_id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Student ID: " + studentId);
                System.out.println("Total: " + rs.getInt("total"));
                System.out.printf("Percentage: %.2f\n", rs.getDouble("percentage"));
                System.out.println("Grade: " + rs.getString("grade"));
                System.out.printf("CGPA: %.2f\n", rs.getDouble("cgpa"));

            } else {
                System.out.println("Result Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}