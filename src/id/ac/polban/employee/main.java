package id.ac.polban.employee;

import id.ac.polban.employee.model.Department;
import id.ac.polban.employee.model.Employee;
import id.ac.polban.employee.model.EmployementType;

public class main {
    public static void main(String[] args) {

        Department dept = new Department("IT");
        EmployementType type = new EmployementType("Full Time");

        Employee emp1 = new Employee(1, "Budi",dept, type, 5000000);
        Employee emp2 = new Employee(2, "Siti",dept, type, 6000000);

        dept.addEmployee(emp1);
        dept.addEmployee(emp2);

        System.out.println("Total Employee: " + Employee.getTotalEmployee());
        System.out.println("Relasi aggregation berhasil");
    }
}
