import java.util.*;

public class EmployeeService {
    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee emp) {
        employees.add(emp);
        System.out.println("Employee added successfully!");
    }

    public void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    public void deleteEmployee(int id) {
        employees.removeIf(e -> e.getId() == id);
        System.out.println("Employee deleted (if existed).");
    }

    public void updateEmployee(int id, String name, double salary, String dept) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                e.setName(name);
                e.setSalary(salary);
                e.setDepartment(dept);
                System.out.println("Employee updated!");
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> list) {
        employees = list;
    }
}