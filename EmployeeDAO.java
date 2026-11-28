import java.sql.*;

public class EmployeeDAO {
    Connection con;

    public EmployeeDAO(Connection con) {
        this.con = con;
    }

    // Add Employee
    public boolean addEmployee(Employee e) throws SQLException {
        String q = "INSERT INTO employees VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(q);

        ps.setInt(1, e.id);
        ps.setString(2, e.name);
        ps.setString(3, e.department);
        ps.setString(4, e.email);
        ps.setDouble(5, e.salary);

        return ps.executeUpdate() > 0;
    }

    // View All Employees
    public void viewEmployees() throws SQLException {
        String q = "SELECT * FROM employees";
        PreparedStatement ps = con.prepareStatement(q);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getInt("employee_id") + " | " +
                rs.getString("employee_name") + " | " +
                rs.getString("department") + " | " +
                rs.getString("email") + " | " +
                rs.getDouble("salary")
            );
        }
    }

    // Search Employee
    public void searchEmployee(int id) throws SQLException {
        String q = "SELECT * FROM employees WHERE employee_id=?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Name: " + rs.getString("employee_name"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("Salary: " + rs.getDouble("salary"));
        } else {
            System.out.println("Employee Not Found!");
        }
    }

    // Update Employee Details
    public boolean updateDetails(int id, String name,
            String department, String email) throws SQLException {
        String q = "UPDATE employees SET employee_name=?, department=?, email=? "
                 + "WHERE employee_id=?";

        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, name);
        ps.setString(2, department);
        ps.setString(3, email);
        ps.setInt(4, id);

        return ps.executeUpdate() > 0;
    }

    // Update Salary
    public boolean updateSalary(int id, double salary) throws SQLException {
        String q = "UPDATE employees SET salary=? WHERE employee_id=?";
        PreparedStatement ps = con.prepareStatement(q);

        ps.setDouble(1, salary);
        ps.setInt(2, id);

        return ps.executeUpdate() > 0;
    }

    // Delete Employee
    public boolean deleteEmployee(int id) throws SQLException {
        String q = "DELETE FROM employees WHERE employee_id=?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setInt(1, id);

        return ps.executeUpdate() > 0;
    }

    // Employees by Department
    public void displayDepartment(String dept) throws SQLException {
        String q = "SELECT * FROM employees WHERE department=?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, dept);

        ResultSet rs = ps.executeQuery();
        boolean found = false;

        while (rs.next()) {
            found = true;
            System.out.println(
                rs.getInt("employee_id") + " " +
                rs.getString("employee_name") + " " +
                rs.getDouble("salary")
            );
        }

        if (!found) System.out.println("No Employees Found!");
    }

    // Highest Paid Employee
    public void highestPaid() throws SQLException {
        String q = "SELECT * FROM employees ORDER BY salary DESC LIMIT 1";
        PreparedStatement ps = con.prepareStatement(q);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Highest Paid Employee: " +
                rs.getString("employee_name"));
            System.out.println("Salary: " + rs.getDouble("salary"));
        } else {
            System.out.println("No Employee Records!");
        }
    }

    // Average Salary
    public void averageSalary() throws SQLException {
        String q = "SELECT AVG(salary) AS average_salary FROM employees";
        PreparedStatement ps = con.prepareStatement(q);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Average Salary: Rs." +
                rs.getDouble("average_salary"));
        }
    }
}