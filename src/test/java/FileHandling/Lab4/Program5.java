package FileHandling.Lab4;

import java.util.*;
public class Program5 {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        HashMap<Integer, Employee5> employeeMap = new HashMap<>();

	        while (true) {
	            System.out.println("\n------ Employee Management ------");
	            System.out.println("1. Add Employee");
	            System.out.println("2. Search by Insurance Scheme");
	            System.out.println("3. Delete Employee by ID");
	            System.out.println("4. Display All Employees");
	            System.out.println("5. Exit");
	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.print("Enter ID: ");
	                    int id = sc.nextInt();
	                    sc.nextLine();  // consume newline
	                    System.out.print("Enter Name: ");
	                    String name = sc.nextLine();
	                    System.out.print("Enter Salary: ");
	                    double salary = sc.nextDouble();
	                    sc.nextLine();
	                    System.out.print("Enter Designation: ");
	                    String designation = sc.nextLine();
	                    System.out.print("Enter Insurance Scheme: ");
	                    String scheme = sc.nextLine();

	                    Employee5 emp = new Employee5(id, name, salary, designation, scheme);
	                    employeeMap.put(id, emp);
	                    System.out.println("Employee added successfully.");
	                    break;

	                case 2:
	                    sc.nextLine(); // consume newline
	                    System.out.print("Enter Insurance Scheme to search: ");
	                    String searchScheme = sc.nextLine();
	                    boolean found = false;

	                    for (Employee5 e : employeeMap.values()) {
	                        if (e.getInsuranceScheme().equalsIgnoreCase(searchScheme)) {
	                            System.out.println(e);
	                            found = true;
	                        }
	                    }

	                    if (!found) {
	                        System.out.println("No employees found with scheme: " + searchScheme);
	                    }
	                    break;

	                case 3:
	                    System.out.print("Enter Employee ID to delete: ");
	                    int deleteId = sc.nextInt();
	                    if (employeeMap.containsKey(deleteId)) {
	                        employeeMap.remove(deleteId);
	                        System.out.println("Employee deleted.");
	                    } else {
	                        System.out.println("Employee ID not found.");
	                    }
	                    break;

	                case 4:
	                    if (employeeMap.isEmpty()) {
	                        System.out.println("No employees to display.");
	                    } else {
	                        System.out.println("All Employee Details:");
	                        for (Employee5 e : employeeMap.values()) {
	                            System.out.println(e);
	                        }
	                    }
	                    break;

	                case 5:
	                    System.out.println("Exiting program.");
	                    sc.close();
	                    return;

	                default:
	                    System.out.println("Invalid choice.");
	            }
	        }
	    }
	}


