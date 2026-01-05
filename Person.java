package week_03;

public abstract class Person implements Payable, Comparable<Person> {
    private int id;
    private String name;
    private String surname;

    private static int idCounter = 0;

    public Person() {
        this.id = ++idCounter;
    }

    public Person(String name, String surname) {
        this();
        this.name = name;
        this.surname = surname;
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public String getSurname() { return surname; }

    public void setName(String name) { this.name = name; }

    public void setSurname(String surname) { this.surname = surname; }

    public abstract String getPosition();

    @Override
    public String toString() {
        return String.format("Person: %d. %s %s", id, name, surname);
    }

    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }
}
