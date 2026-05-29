import java.sql.*;
import java.util.Scanner;

public class Studentmanager {

    static void addStudent(Connection con, Scanner sc) {

        try {

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course Name: ");
            String course = sc.nextLine();

            System.out.print("Enter Fees: ");
            int fees = sc.nextInt();

            String query =
            "INSERT INTO students(student_id, student_name, course_name, fees) VALUES (?, ?, ?, ?)";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, course);
            ps.setInt(4, fees);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Student Added Successfully");
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    static void viewStudents(Connection con) {

        try {

            String query = "SELECT * FROM students";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while(rs.next()) {

                System.out.println(
                    rs.getInt("student_id") + " | " +
                    rs.getString("student_name") + " | " +
                    rs.getString("course_name") + " | " +
                    rs.getInt("fees")
                );
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    static void deleteStudent(Connection con, Scanner sc) {

        try {

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            String query =
            "DELETE FROM students WHERE student_id=?";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Student Deleted");
            }
            else {
                System.out.println("Student Not Found");
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb",
                "root",
                "svel@root123"
            );

            System.out.println("Connected to Database");

            Scanner sc = new Scanner(System.in);

            int choice;

            do {

                System.out.println("\n1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Delete Student");
                System.out.println("4. Exit");

                System.out.print("Enter choice: ");

                choice = sc.nextInt();

                switch(choice) {

                    case 1:
                        addStudent(con, sc);
                        break;

                    case 2:
                        viewStudents(con);
                        break;

                    case 3:
                        deleteStudent(con, sc);
                        break;

                    case 4:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while(choice != 4);

            con.close();
            sc.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}