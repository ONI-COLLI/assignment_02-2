package week_03;

public class Employee extends Person {

    private String position;
    private double salary;

    public Employee() {
        super();
    }

    public Employee(String name, String surname, String position, double salary) {
        super(name, surname);
        this.position = position;
        this.salary = salary;
    }

    public String getEmployeePosition() { return position; }

    public void setEmployeePosition(String position) { this.position = position; }

    public double getSalary() { return salary; }

    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String getPosition() {
        return "Employee";
    }

    @Override
    public double getPaymentAmount() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee " + super.toString();
    }
}
