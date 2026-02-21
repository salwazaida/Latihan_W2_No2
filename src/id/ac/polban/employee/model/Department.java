package id.ac.polban.employee.model;

import java.util.ArrayList;
import java.util.List;

public class Department {
 private String name;
 private List<Employee> employees;

 public Department(String name) {
    this.name = name;
    employees = new ArrayList<>();
 }

 public String getName() {
    return name;
 }

 public void setName(String name) {
    this.name = name;
 }

 public void addEmployee(Employee emp) {
   employees.add(emp);
 }
}
