import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TeacherService teacher = new TeacherService();
        StudentService student = new StudentService();

        while (true) {

            System.out.println("===== ONLINE STUDENT RESULT MANAGEMENT SYSTEM =====");
            System.out.println("1.Teacher Login");
            System.out.println("2.Student Login");
            System.out.println("3.Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    teacher.teacherLogin();
                    break;

                case 2:
                    student.studentLogin();
                    break;

                case 3:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}