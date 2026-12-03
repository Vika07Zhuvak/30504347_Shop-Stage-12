package models;

/**
 *
 * @author 30504347
 */


public class Staff extends User {

    // Private attributes
    private String position;
    private double salary;


    // Getter methods
    public String greeting()
    {
        return "Welcome, " + getFirstName() + " " + getLastName() + "!";
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }


    // Setter methods

    public void setPosition(String positionIn) {
        position = positionIn;
    }

    public void setSalary(double salaryIn) {
        salary = salaryIn;
    }


    // Constructor - 0 input parameters

    public Staff() {
        super();

        position = "";
        salary = 0;
    }


    // Constructor - 6 input parameters
    // Everything

    public Staff(String usernameIn, String passwordIn,
                 String firstNameIn, String lastNameIn,
                 String positionIn, double salaryIn) {

        super(usernameIn, passwordIn, firstNameIn, lastNameIn);

        position = positionIn;
        salary = salaryIn;
    }
}
    

