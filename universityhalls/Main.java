package universityhalls;

import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Simple JavaFX University Halls program.
 */
public class Main extends Application {

    private Store store = new Store();

    private TextField nameField = new TextField();
    private TextField addressField = new TextField();
    private TextField detailField = new TextField();
    private TextField rentField = new TextField();
    private TextField searchField = new TextField();

    private ComboBox<String> typeBox = new ComboBox<>();
    private TextArea output = new TextArea();

    @Override
    public void start(Stage stage) {

        Label title = new Label("University Halls");

        typeBox.getItems().addAll("Student", "Employee");
        typeBox.setValue("Student");

        nameField.setPromptText("Name");
        addressField.setPromptText("Address");
        detailField.setPromptText("Year of study OR job title");
        rentField.setPromptText("Rent - students only");
        searchField.setPromptText("Search exact name");

        Button addButton = new Button("Add");
        Button clearButton = new Button("Clear");
        Button nextButton = new Button("Next");
        Button searchButton = new Button("Search");
        Button saveButton = new Button("Save");
        Button loadButton = new Button("Load");

        output.setEditable(false);

        addButton.setOnAction(e -> addRecord());
        clearButton.setOnAction(e -> clearForm());
        nextButton.setOnAction(e -> showNext());
        searchButton.setOnAction(e -> search());
        saveButton.setOnAction(e -> save());
        loadButton.setOnAction(e -> load());

        VBox root = new VBox(10);

        root.getChildren().addAll(
                title,
                typeBox,
                nameField,
                addressField,
                detailField,
                rentField,
                addButton,
                clearButton,
                nextButton,
                searchField,
                searchButton,
                saveButton,
                loadButton,
                output
        );

        Scene scene = new Scene(root, 400, 600);

        stage.setTitle("University Halls");
        stage.setScene(scene);
        stage.show();
    }

    private void addRecord() {
        try {
            String name = nameField.getText();
            String address = addressField.getText();

            if (name.isEmpty()) {
                output.setText("Please enter a name.");
                return;
            }

            if (typeBox.getValue().equals("Student")) {
                int year = Integer.parseInt(detailField.getText());
                double rent = Double.parseDouble(rentField.getText());

                if (year < 1 || year > 8) {
                    output.setText("Year must be between 1 and 8.");
                    return;
                }

                if (rent < 0) {
                    output.setText("Rent cannot be negative.");
                    return;
                }

                Student student = new Student(name, address, year, rent);
                store.addPerson(student);
                output.setText("Student added.");

            } else {
                String jobTitle = detailField.getText();

                Employee employee = new Employee(name, address, jobTitle);
                store.addPerson(employee);
                output.setText("Employee added.");
            }

        } catch (NumberFormatException e) {
            output.setText("Please enter numbers for year and rent.");
        }
    }

    private void clearForm() {
        nameField.clear();
        addressField.clear();
        detailField.clear();
        rentField.clear();
        searchField.clear();
        output.clear();
    }

    private void showNext() {
        Person person = store.nextPerson();

        if (person == null) {
            output.setText("No records saved.");
        } else {
            output.setText(person.toString());
        }
    }

    private void search() {
        Person person = store.search(searchField.getText());

        if (person == null) {
            output.setText("Person not found.");
        } else {
            output.setText(person.toString());
        }
    }

    private void save() {
        try {
            store.save();
            output.setText("Records saved.");
        } catch (IOException e) {
            output.setText("Error saving file.");
        }
    }

    private void load() {
        try {
            store.load();
            output.setText(store.size() + " records loaded.");
        } catch (Exception e) {
            output.setText("Error loading file.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
