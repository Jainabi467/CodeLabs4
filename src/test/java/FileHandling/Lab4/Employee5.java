package FileHandling.Lab4;

import java.util.Objects;
public class Employee5 {
	    private int id;
	    private String name;
	    private double salary;
	    private String designation;
	    private String insuranceScheme;

	    public Employee5(int id, String name, double salary, String designation, String insuranceScheme) {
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
	        return id + " | " + name + " | " + salary + " | " + designation + " | " + insuranceScheme;
	    }

	    @Override
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (!(o instanceof Employee5)) return false;
	        Employee5 emp = (Employee5) o;
	        return id == emp.id;
	    }

	    @Override
	    public int hashCode() {
	        return Objects.hash(id);
	    }
	}


