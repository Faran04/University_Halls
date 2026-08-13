package universityhalls;

/**
 * Student class. Student extends Person.
 */
public class Student extends Person {

    private int yearOfStudy;
    private double rent;

    public Student(String name, String address, int yearOfStudy, double rent) {
        super(name, address);
        this.yearOfStudy = yearOfStudy;
        this.rent = rent;
    }

    public int getYearOfStudy() {
        return yearOfStudy;
    }

    public double getRent() {
        return rent;
    }

    @Override
    public String toString() {
        return "Student\n"
                + "Name: " + getName() + "\n"
                + "Address: " + getAddress() + "\n"
                + "Year: " + yearOfStudy + "\n"
                + "Rent: £" + rent;
    }

    @Override
    public String toFile() {
        return "Student|" + getName() + "|" + getAddress() + "|"
                + yearOfStudy + "|" + rent;
    }
}
