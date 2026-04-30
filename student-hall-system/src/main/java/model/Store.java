package model;
import java.util.ArrayList;
import java.io.*;

public class Store {

    private ArrayList<Person> list = new ArrayList<>();
    private int index = 0;

    public void add(Person p) {
        list.add(p);
    }

    public Person getNext() {
        if (list.isEmpty()) return null;

        Person p = list.get(index);
        index = (index + 1) % list.size();
        return p;
    }

    public void saveToFile(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (Person p : list) {
                pw.println(p.toString());
            }
        } catch (Exception e) {
            System.out.println("Save failed");
        }
    }

    public void loadFromFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Loaded: " + line);
            }

        } catch (Exception e) {
            System.out.println("Load failed");
        }
    }
}