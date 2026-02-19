package id.ac.polban.employee.model;

public class Employee {

    private static int totalEmployee = 0; // static field

    private int id;
    private String name;
    private Department department; // Aggregation
    private EmploymentType type;
    private double salary;

    public Employee(int id, String name, Department department,
                    EmploymentType type, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.type = type;
        this.salary = salary;
        totalEmployee++;
    }

    public static int getTotalEmployee() { // static method
        return totalEmployee;
    }

    public int getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    public EmploymentType getType() {
        return type;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Nama: %s | Departemen: %s | Tipe: %s | Gaji: Rp%.0f",
                id, name, department.getName(), type.getType(), salary);
    }
}
