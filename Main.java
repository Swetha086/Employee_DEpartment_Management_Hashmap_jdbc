
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        HashMap<Integer, Employee> employees = dao.getAllEmployees();

        System.out.println("Employees loaded from database: " + employees.size());

        while (true) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Display All Employees");
            System.out.println("2. Search Employee by ID");
            System.out.println("3. Check Employee ID Exists");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Remove Employee");
            System.out.println("6. Display Employees by Department");
            System.out.println("7. Display Total Employees");
            System.out.println("8. Reload Employees from Database");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\n===== ALL EMPLOYEES =====");

                    for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {

                        System.out.println("Key: " + entry.getKey());

                        Employee e = entry.getValue();

                        e.displayDetails();
                    }

                    break;

                case 2:

                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    Employee emp = employees.get(searchId);

                    if (emp != null) {
                        emp.displayDetails();
                    } else {
                        System.out.println("Employee not found!");
                    }

                    break;

                case 3:

                    System.out.print("Enter Employee ID: ");
                    int checkId = sc.nextInt();

                    if (employees.containsKey(checkId)) {
                        System.out.println("Employee ID exists!");
                    } else {
                        System.out.println("Employee ID does not exist!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    Employee updateEmployee = employees.get(updateId);

                    if (updateEmployee == null) {
                        System.out.println("Employee not found!");
                    } else if (newSalary < 0) {
                        System.out.println("Salary cannot be negative!");
                    } else {

                        boolean updated = dao.updateSalaryInDB(updateId, newSalary);

                        if (updated) {
                            updateEmployee.setSalary(newSalary);
                            System.out.println("Salary updated successfully!");
                        } else {
                            System.out.println("Database update failed!");
                        }
                    }

                    break;

                case 5:

                    System.out.print("Enter Employee ID to remove: ");
                    int deleteId = sc.nextInt();

                    if (!employees.containsKey(deleteId)) {
                        System.out.println("Employee not found!");
                    } else {

                        boolean deleted = dao.deleteEmployeeFromDB(deleteId);

                        if (deleted) {
                            employees.remove(deleteId);
                            System.out.println("Employee removed successfully!");
                        } else {
                            System.out.println("Database deletion failed!");
                        }
                    }

                    break;

                case 6:

                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    boolean found = false;

                    for (Employee e : employees.values()) {

                        if (e.getDepartment().equalsIgnoreCase(dept)) {
                            e.displayDetails();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No employees found in this department!");
                    }

                    break;

                case 7:

                    System.out.println("Total Employees: " + employees.size());
                    break;

                case 8:

                    employees = dao.getAllEmployees();

                    System.out.println("Employees reloaded successfully!");
                    System.out.println("Total Employees: " + employees.size());

                    break;

                case 9:

                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}
