import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try (Connection con = DBConnection.getConnection()) {
            EmployeeDAO dao = new EmployeeDAO(con);
            EmployeeService service = new EmployeeService(dao);

            while (true) {
                System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
                System.out.println("1. Add Employee");
                System.out.println("2. View All Employees");
                System.out.println("3. Search Employee");
                System.out.println("4. Update Employee Details");
                System.out.println("5. Update Employee Salary");
                System.out.println("6. Delete Employee");
                System.out.println("7. Display Employees by Department");
                System.out.println("8. Display Highest Paid Employee");
                System.out.println("9. Display Average Salary");
                System.out.println("10. Exit");

                System.out.print("Enter Your Choice: ");
                int ch;

                try {
                    ch = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Enter a valid number!");
                    continue;
                }

                try {
                    switch (ch) {
                        case 1:
                            System.out.print("Employee ID: ");
                            int id = Integer.parseInt(sc.nextLine());

                            System.out.print("Employee Name: ");
                            String name = sc.nextLine();

                            System.out.print("Department: ");
                            String dept = sc.nextLine();

                            System.out.print("Email: ");
                            String email = sc.nextLine();

                            System.out.print("Salary: ");
                            double salary = Double.parseDouble(sc.nextLine());

                            service.add(new Employee(id, name, dept, email, salary));
                            break;

                        case 2:
                            service.view();
                            break;

                        case 3:
                            System.out.print("Enter Employee ID: ");
                            service.search(Integer.parseInt(sc.nextLine()));
                            break;

                        case 4:
                            System.out.print("Enter Employee ID: ");
                            id = Integer.parseInt(sc.nextLine());

                            System.out.print("New Name: ");
                            name = sc.nextLine();

                            System.out.print("New Department: ");
                            dept = sc.nextLine();

                            System.out.print("New Email: ");
                            email = sc.nextLine();

                            service.update(id, name, dept, email);
                            break;

                        case 5:
                            System.out.print("Enter Employee ID: ");
                            id = Integer.parseInt(sc.nextLine());

                            System.out.print("Enter New Salary: ");
                            salary = Double.parseDouble(sc.nextLine());

                            service.salary(id, salary);
                            break;

                        case 6:
                            System.out.print("Enter Employee ID: ");
                            service.delete(Integer.parseInt(sc.nextLine()));
                            break;

                        case 7:
                            System.out.print("Enter Department: ");
                            service.department(sc.nextLine());
                            break;

                        case 8:
                            service.highest();
                            break;

                        case 9:
                            service.average();
                            break;

                        case 10:
                            System.out.println("Thank You!");
                            return;

                        default:
                            System.out.println("Invalid Choice!");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number entered!");
                } catch (SQLException e) {
                    System.out.println("Database Error: " + e.getMessage());
                }
            }

        } catch (SQLException e) {
            System.out.println("Connection Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}