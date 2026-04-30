package model;

import java.time.LocalDate;

public class Person {

    private String name;
    private String gender;
    private LocalDate dob;

    public Person(String name, String gender, LocalDate dob) {
        this.name = name;
        this.gender = gender;
        this.dob = dob;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getDob() {
        return dob;
    }

    @Override
    public String toString() {
        return name + " | " + gender + " | " + dob;
    }
}