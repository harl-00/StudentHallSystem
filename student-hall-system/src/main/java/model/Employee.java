package model;

import java.time.LocalDate;

public class Employee extends Person {

    private String role; private double salary;
    public Employee(String name, String gender, LocalDate dob, String role, double salary) {
        super(name, gender, dob);
        this.role = role;
        this.salary = salary;
    }
    public String toString() {
        return super.toString() + " | Role: " + role + " | Salary: " + salary;
    }
}