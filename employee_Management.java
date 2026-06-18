import java.util.Scanner;
import java.util.ArrayList;

class Employee {
    private String empId;
    private String name;
    private String department;
    private double salary;

    public Employee(String empId, String name, String department, double salary) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public void display() {
        System.out.println("ID: " + empId + ", Name: " + name +
                ", Department: " + department + ", Salary: " + salary);
    }
}

class EmployeeManagement {
    private ArrayList<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee emp) {
        employees.add(emp);
        System.out.println("Employee " + emp.getName() + " added successfully!");
    }

    public void displayAll() {
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }
        for (Employee emp : employees) emp.display();
    }

    public void searchEmployee(String empId) {
        for (Employee emp : employees) {
            if (emp.getEmpId().equals(empId)) {
                emp.display();
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    public void updateEmployee(String empId, String name, String department, Double salary) {
        for (Employee emp : employees) {
            if (emp.getEmpId().equals(empId)) {
                if (name != null && !name.isEmpty()) emp.setName(name);
                if (department != null && !department.isEmpty()) emp.setDepartment(department);
                if (salary != null) emp.setSalary(salary);
                System.out.println("Employee details updated!");
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    public void deleteEmployee(String empId) {
        for (Employee emp : employees) {
            if (emp.getEmpId().equals(empId)) {
                employees.remove(emp);
                System.out.println("Employee deleted successfully!");
                return;
            }
        }
        System.out.println("Employee not found!");
    }
}

public class Main {
    public static void main(String[] args) {
        EmployeeManagement system = new EmployeeManagement();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            String choiceInput = sc.nextLine();
            int choice;

            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary;
                    try {
                        salary = Double.parseDouble(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid salary! Setting to 0.");
                        salary = 0;
                    }

                    system.addEmployee(new Employee(id, name, dept, salary));
                    break;

                case 2:
                    system.displayAll();
                    break;

                case 3:
                    System.out.print("Enter Employee ID to search: ");
                    system.searchEmployee(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter Employee ID to update: ");
                    String updateId = sc.nextLine();

                    System.out.print("Enter new name (or leave blank): ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new department (or leave blank): ");
                    String newDept = sc.nextLine();

                    System.out.print("Enter new salary (or leave blank): ");
                    String salaryInput = sc.nextLine();

                    Double newSalary = null;
                    if (!salaryInput.isEmpty()) {
                        try {
                            newSalary = Double.parseDouble(salaryInput);
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid salary input!");
                        }
                    }

                    system.updateEmployee(updateId, newName, newDept, newSalary);
                    break;

                case 5:
                    System.out.print("Enter Employee ID to delete: ");
                    system.deleteEmployee(sc.nextLine());
                    break;

                case 6:
                    System.out.println("Exiting system...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}