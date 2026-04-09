import java.sql.*;
import java.util.Scanner;

public class TeacherService {

    Scanner sc = new Scanner(System.in);

    public void teacherLogin() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter Teacher Email:");
            String email = sc.nextLine();

            System.out.println("Enter Password:");
            String pass = sc.nextLine();

            String query = "SELECT * FROM teachers WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login Success");
                teacherMenu();
            } else {
                System.out.println("Invalid Login");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void teacherMenu() {

        System.out.println("1.Enter Marks");
        System.out.println("2.View Results");

        int ch = sc.nextInt();
        sc.nextLine();   

        if (ch == 1) {
            enterMarks();
        } else if (ch == 2) {
            viewResults();
        }
    }

    public void enterMarks() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter Student ID:");
            int sid = sc.nextInt();

            System.out.println("Subject1:");
            int s1 = sc.nextInt();

            System.out.println("Subject2:");
            int s2 = sc.nextInt();

            System.out.println("Subject3:");
            int s3 = sc.nextInt();
            if (s1 > 100 || s2 > 100 || s3 > 100) {
               System.out.println("Marks should not exceed 100");
               sc.nextLine();
               return;
}

            sc.nextLine();   

            int total = ResultCalculator.total(s1, s2, s3);
            double percentage = ResultCalculator.percentage(total);
            double cgpa = ResultCalculator.cgpa(percentage);
            String grade = ResultCalculator.grade(percentage);

            String query = "INSERT INTO results VALUES(?,?,?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, sid);
            ps.setInt(2, s1);
            ps.setInt(3, s2);
            ps.setInt(4, s3);
            ps.setInt(5, total);
            ps.setDouble(6, percentage);
            ps.setString(7, grade);
            ps.setDouble(8, cgpa);

            ps.executeUpdate();

            System.out.println("Marks Inserted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewResults() {

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM results");

            while (rs.next()) {

                System.out.println("------------------");
                System.out.println("Student ID: " + rs.getInt(1));
                System.out.println("Total: " + rs.getInt(5));
                System.out.println("Percentage: " + rs.getDouble(6));
                System.out.println("Grade: " + rs.getString(7));
                System.out.println("CGPA: " + rs.getDouble(8));
                System.out.println("------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}