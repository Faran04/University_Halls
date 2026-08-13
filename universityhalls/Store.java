package universityhalls;

import java.io.*;
import java.util.ArrayList;

/**
 * Stores all Student and Employee records.
 */
public class Store {

    private ArrayList<Person> people = new ArrayList<>();
    private int currentRecord = -1;

    public void addPerson(Person person) {
        people.add(person);
    }

    public int size() {
        return people.size();
    }

    public Person nextPerson() {
        if (people.size() == 0) {
            return null;
        }

        currentRecord++;

        if (currentRecord >= people.size()) {
            currentRecord = 0;
        }

        return people.get(currentRecord);
    }

    public Person search(String name) {
        for (Person person : people) {
            if (person.getName().equalsIgnoreCase(name)) {
                return person;
            }
        }

        return null;
    }

    public void save() throws IOException {
        PrintWriter writer = new PrintWriter(new FileWriter("data/people.txt"));

        for (Person person : people) {
            writer.println(person.toFile());
        }

        writer.close();
    }

    public void load() throws IOException {
        people.clear();
        currentRecord = -1;

        File file = new File("data/people.txt");

        if (!file.exists()) {
            return;
        }

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split("\\|");

            if (parts[0].equals("Student")) {
                String name = parts[1];
                String address = parts[2];
                int year = Integer.parseInt(parts[3]);
                double rent = Double.parseDouble(parts[4]);

                people.add(new Student(name, address, year, rent));
            }

            if (parts[0].equals("Employee")) {
                String name = parts[1];
                String address = parts[2];
                String jobTitle = parts[3];

                people.add(new Employee(name, address, jobTitle));
            }
        }

        reader.close();
    }
}
