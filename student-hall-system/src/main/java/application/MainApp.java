package application;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Person;
import model.Student;
import model.Store;
import java.time.LocalDate;
import java.io.*;
import model.Employee;
import model.Hall;

public class MainApp extends Application {

    private Store dataStore = new Store();
    private static final String FILE_NAME = "students.txt";


    private Hall hall = new Hall("Main hall");

    @Override
    public void start(Stage stage) {

        TextField nameInputBox = new TextField();
        TextField genderInputBox = new TextField();
        TextField dobInputBox = new TextField();
        TextField yearInputBox = new TextField();
        TextField rentInputBox = new TextField();

        nameInputBox.setPromptText("name");
        genderInputBox.setPromptText("gender");
        dobInputBox.setPromptText("dob (yyyy-mm-dd)");
        yearInputBox.setPromptText("year of study");
        rentInputBox.setPromptText("rent");

        Label infoLabel = new Label("ready");

        Button saveButton = new Button("save");
        Button nextButton = new Button("next");
        Button clearButton = new Button("clear");
        Button loadButton = new Button("load file");


        Employee staff = new Employee("admin", "staff", LocalDate.of(1990,1,1), "manager", 25000.0);
        hall.addPerson(staff);

        saveButton.setOnAction(e ->
                saveStudent(nameInputBox, genderInputBox, dobInputBox, yearInputBox, rentInputBox, infoLabel));
        nextButton.setOnAction(e -> showNext(infoLabel));
        clearButton.setOnAction(e ->
                resetForm(nameInputBox, genderInputBox, dobInputBox, yearInputBox, rentInputBox, infoLabel));

        loadButton.setOnAction(e -> loadFile(infoLabel));

        VBox layoutBox = new VBox(10,
                new Label("student hall system"),
                nameInputBox,
                genderInputBox,
                dobInputBox,
                yearInputBox,
                rentInputBox,
                saveButton,
                nextButton,
                loadButton,
                clearButton,
                infoLabel
        );

        stage.setScene(new Scene(layoutBox, 350, 450));
        stage.setTitle("student hall system");
        stage.show();
    }

    private void saveStudent(TextField nameInputBox, 
                             TextField genderInputBox, 
                             TextField dobInputBox,
                             TextField yearInputBox, 
                             TextField rentInputBox, 
                             Label infoLabel) {

        String fullName = nameInputBox.getText().trim();
        String genderValue = genderInputBox.getText().trim();
        String dobValue = dobInputBox.getText().trim();
        String yearValue = yearInputBox.getText().trim();
        String rentValue = rentInputBox.getText().trim();

        if (fullName.trim().isEmpty() || genderValue.isEmpty() || dobValue.isEmpty()
                || yearValue.isEmpty() || rentValue.isEmpty()) {
            infoLabel.setText("fill in all fields");
            return;
        }

        LocalDate parsedDob;
        try {
            parsedDob = LocalDate.parse(dobValue);
        } catch (Exception ex) {
            infoLabel.setText(" dob should be yyyy-mm-dd");
            return;
        }

        if (parsedDob.isAfter(LocalDate.now()) ||
                parsedDob.isBefore(LocalDate.of(1900, 1, 1))) {
            infoLabel.setText("date not valid");
            return;
        }

        int parsedYear;
        double parsedRent;

        try {
            parsedYear = Integer.parseInt(yearValue);
            parsedRent = Double.parseDouble(rentValue);
        } catch (Exception ex) {
            infoLabel.setText("year and rent need numbers");
            return;
        }
        if (parsedYear < 1 || parsedYear > 10) {
            infoLabel.setText("error");
            return;
        }
        if (parsedRent < 0) {
            infoLabel.setText("rent cant be negative");
            return;
        }

        Student newStudent = new Student(fullName, genderValue, parsedDob, parsedYear, parsedRent);
        dataStore.add(newStudent);


        hall.addPerson(newStudent);

        saveToFile(newStudent);

        infoLabel.setText("saved: " + fullName);
    }

    private void showNext(Label infoLabel) {
        Person nextPerson = dataStore.getNext();

        if (nextPerson != null) {
            infoLabel.setText(nextPerson.toString());
        } else {
            infoLabel.setText("");
        }
    }
    private void resetForm(TextField nameInputBox, TextField genderInputBox, TextField dobInputBox,
                           TextField yearInputBox, TextField rentInputBox, Label infoLabel) {

        nameInputBox.clear();
        genderInputBox.clear();
        dobInputBox.clear();
        yearInputBox.clear();
        rentInputBox.clear();
 
        infoLabel.setText("cleared");
    }

    private void loadFile(Label infoLabel) {

        dataStore = new Store();  
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String currentLine;

            while ((currentLine = reader.readLine()) != null) {

                String[] splitData = currentLine.split(",");

                if (splitData.length != 5) continue;

                Student tempStudent = new Student(
                        splitData[0],
                        splitData[1],
                        LocalDate.parse(splitData[2]),
                        Integer.parseInt(splitData[3]),
                        Double.parseDouble(splitData[4])
                );

                dataStore.add(tempStudent);
                hall.addPerson(tempStudent);
            }

            infoLabel.setText("loaded");

        } catch (Exception e) {
            infoLabel.setText("couldnt load file");
        }
    }

    private void saveToFile(Student studentObj) {

        try (FileWriter fileWriter = new FileWriter(FILE_NAME, true)) {

            fileWriter.write(
                    studentObj.getName() + "," +
                    studentObj.getGender() + "," +
                    studentObj.getDob() + "," +
                    studentObj.getYear() + "," +
                    studentObj.getRent() + "\n"
            );

        } catch (Exception e) {
            System.out.println("file error");
        }
    }
    public static void main(String[] args) {
        launch();
    }
}