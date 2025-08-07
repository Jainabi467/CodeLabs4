package FileHandling.Lab4;
import java.io.*;
import java.util.*;


import java.io.*;
import java.util.HashMap;

public class Employee3ServiceImpl implements EmployeeService {

    private HashMap<Integer, Employee3> employeeMap = new HashMap<>();

    @Override
    public void writeEmployeeToFile(Employee3 e, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(e.toString());
            writer.newLine();
            System.out.println("Employee written to file successfully.");
        } catch (IOException ex) {
            System.out.println("Error writing to file: " + ex.getMessage());
        }
    }

    @Override
    public void readEmployeesFromFile(String fileName) {
        System.out.println("\n--- Reading Employees from File ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Employee3 emp = Employee3.fromString(line);
                System.out.println(emp);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

	@Override
	public void addEmployee(Employee3 e) {
		
		
	}
}
