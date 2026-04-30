package model;

import java.util.ArrayList;

public class Hall {

    private String hallName;
    private ArrayList<Person> residents = new ArrayList<>();
    public Hall(String hallName) {
        this.hallName = hallName;
    }
    public void addPerson(Person p) {
        residents.add(p);
    }
    public String toString() {
        return hallName + " Residents: " + residents.size();
    }
}