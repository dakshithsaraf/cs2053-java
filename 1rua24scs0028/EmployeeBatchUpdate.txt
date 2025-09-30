import java.util.Scanner;

class Employee {
    private String id;
    private String name;
    private String department;

    // Constructor
    public Employee(String id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // Getters & setters
    public String getId() {
        return id;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name + ", Department: " + department);
    }
}

public class EmployeeBatchUpdate {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many employees do you want to enter? ");
        int n = Integer.parseInt(sc.nextLine());

        Employee[] employees = new Employee[n];

        // Input employee info
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for employee #" + (i + 1));

            System.out.print("ID: ");
            String id = sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Department: ");
            String department = sc.nextLine();

            employees[i] = new Employee(id, name, department);
        }

        // Display all employees before update
        System.out.println("\nEmployees before batch update:");
        for (Employee e : employees) {
            e.displayInfo();
        }

        // Process command-line args for batch updates
        // Format of each arg: id:newDepartment
        for (String arg : args) {
            String[] parts = arg.split(":");
            if (parts.length != 2) {
                System.out.println("Invalid argument format: " + arg);
                continue;
            }
            String empId = parts[0];
            String newDept = parts[1];

            // Find employee by id and update department
            boolean updated = false;
            for (Employee e : employees) {
                if (e.getId().equals(empId)) {
                    e.setDepartment(newDept);
                    updated = true;
                    break;
                }
            }
            if (!updated) {
                System.out.println("No employee found with ID: " + empId);
            }
        }

        // Display employees after update
        System.out.println("\nEmployees after batch update:");
        for (Employee e : employees) {
            e.displayInfo();
        }

        sc.close();
    }
}
