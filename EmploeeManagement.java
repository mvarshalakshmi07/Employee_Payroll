import java.util.*;
interface EmployeeOperations {
    void addEmployee();
    void displayEmployee();
}
class Employee implements EmployeeOperations {
    int id;
    String name;
    double salary;
    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public void addEmployee() {
        System.out.println("Employee added: " + name);
    }
    public void displayEmployee() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
    }
}
public class EmployeeManagement {
    public static void main(String[] args) {
 Scanner s = new Scanner(System.in);
        List<Employee> employees = new ArrayList<>();

        System.out.print("Enter number of employees to add: ");
        int n = s.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1) + ":");

            System.out.print("ID: ");
            int id = s.nextInt();
            s.nextLine();

            System.out.print("Name: ");
            String name = s.nextLine();

            System.out.print("Salary: ");
            double salary = s.nextDouble();
            s.nextLine();

            Employee emp = new Employee(id, name, salary);
            emp.addEmployee();
            employees.add(emp);
        }
        System.out.println("\n--- Employee Details ---");
        for (Employee emp : employees) {
            emp.displayEmployee();
        }
    }
}
