package FileHandling.Lab4;
import java.util.*;



public class Employee3 {
    private int id;
    private String name;
    private double salary;
    private String designation;
    private String insuranceScheme;

    public Employee3(int id, String name, double salary, String designation, String insuranceScheme) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.designation = designation;
        this.insuranceScheme = insuranceScheme;
    }

    public int getId() {
        return id;
    }

    public String getInsuranceScheme() {
        return insuranceScheme;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + salary + "," + designation + "," + insuranceScheme;
    }

    public static Employee3 fromString(String data) {
        String[] parts = data.split(",");
        return new Employee3(
            Integer.parseInt(parts[0]),
            parts[1],
            Double.parseDouble(parts[2]),
            parts[3],
            parts[4]
        );
    }
}


