package model;

import java.time.LocalDate;

public class Student extends Person {

    private int year;
    private double rent;

    public Student(String name, String gender, LocalDate dob, int year, double rent) {
        super(name, gender, dob);
        this.year = year;
        this.rent = rent;
    }

    public int getYear() {
        return year;
    }

    public double getRent() {
        return rent;
    }

    @Override
    public String toString() {
        return super.toString() + " | Year: " + year + " | Rent: " + rent;
    }
}