package FileHandling.Lab4;
import java.util.Scanner;
public class Program3 {

	    public static void main(String[] args) {
	        EmployeeService service = new Employee3ServiceImpl();
	        Scanner sc = new Scanner(System.in);

	        // ✅ Use correct relative file path
	        String fileName = "Lab4/Employee.txt";

	        while (true) {
	            System.out.println("\n==== Employee System Menu ====");
	            System.out.println("1. Add Employee");
	            System.out.println("2. Read Employees from File");
	            System.out.println("3. Exit");
	            System.out.print("Enter your choice: ");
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

	                    Employee3 emp = new Employee3(id, name, salary, designation, scheme);
	                    service.addEmployee(emp);
	                    service.writeEmployeeToFile(emp, fileName);
	                    break;

	                case 2:
	                    service.readEmployeesFromFile(fileName);
	                    break;

	                case 3:
	                    System.out.println("Exiting program.");
	                    sc.close();
	                    return;

	                default:
	                    System.out.println("Invalid choice.");
	            }
	        }
	    }
	}


