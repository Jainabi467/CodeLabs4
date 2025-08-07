package FileHandling.Lab4;



public interface EmployeeService {
    void addEmployee(Employee3 e);
    void writeEmployeeToFile(Employee3 e, String fileName);
    void readEmployeesFromFile(String fileName);
}



