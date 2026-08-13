package universityhalls;

/**
 * Employee class. Employee extends Person.
 */
public class Employee extends Person {

    private String jobTitle;

    public Employee(String name, String address, String jobTitle) {
        super(name, address);
        this.jobTitle = jobTitle;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    @Override
    public String toString() {
        return "Employee\n"
                + "Name: " + getName() + "\n"
                + "Address: " + getAddress() + "\n"
                + "Job title: " + jobTitle;
    }

    @Override
    public String toFile() {
        return "Employee|" + getName() + "|" + getAddress() + "|" + jobTitle;
    }
}
