import java.sql.*;

public class EmployeeService {
    EmployeeDAO dao;

    public EmployeeService(EmployeeDAO dao) {
        this.dao = dao;
    }

    public void add(Employee e) throws SQLException {
        if (e.id <= 0 || e.salary < 0 || e.name.isBlank()) {
            System.out.println("Invalid Employee Details!");
        } else if (dao.addEmployee(e)) {
            System.out.println("Employee Added Successfully!");
        }
    }

    public void view() throws SQLException {
        dao.viewEmployees();
    }

    public void search(int id) throws SQLException {
        dao.searchEmployee(id);
    }

    public void update(int id, String name, String dept,
                       String email) throws SQLException {
        if (dao.updateDetails(id, name, dept, email))
            System.out.println("Details Updated!");
        else
            System.out.println("Employee Not Found!");
    }

    public void salary(int id, double amount) throws SQLException {
        if (amount < 0) {
            System.out.println("Invalid Salary!");
        } else if (dao.updateSalary(id, amount)) {
            System.out.println("Salary Updated!");
        } else {
            System.out.println("Employee Not Found!");
        }
    }

    public void delete(int id) throws SQLException {
        if (dao.deleteEmployee(id))
            System.out.println("Employee Deleted!");
        else
            System.out.println("Employee Not Found!");
    }

    public void department(String dept) throws SQLException {
        dao.displayDepartment(dept);
    }

    public void highest() throws SQLException {
        dao.highestPaid();
    }

    public void average() throws SQLException {
        dao.averageSalary();
    }
}