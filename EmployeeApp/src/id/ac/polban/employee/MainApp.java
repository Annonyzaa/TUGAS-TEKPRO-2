package id.ac.polban.employee;

import id.ac.polban.employee.model.*;
import id.ac.polban.employee.service.EmployeeService;

public class MainApp {
    public static void main(String[] args) {

        Department it = new Department("IT");
        EmploymentType fulltime = new EmploymentType("Full-Time");

        Employee e1 = new Employee(1, "Andi", it, fulltime, 5000000);
        Employee e2 = new Employee(2, "Budi", it, fulltime, 6000000);

        EmployeeService service = new EmployeeService();
        service.addEmployee(e1);
        service.addEmployee(e2);

        // Tampilkan data sebelum raise salary
        service.displayAllEmployees();

        System.out.println("\n--- Menaikkan gaji Andi sebesar 10% ---");
        service.raiseSalary(1, 10);

        // Tampilkan data setelah raise salary
        service.displayAllEmployees();

        System.out.println("\n=== SUMMARY ===" );
        System.out.println("Total Employee: " + Employee.getTotalEmployee());
        System.out.println("Gaji Andi (setelah kenaikan): Rp" + e1.getSalary());
    }
}
