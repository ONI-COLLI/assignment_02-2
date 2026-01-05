package week_03;

import java.util.ArrayList;
import java.util.Collections;

public class App {

    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Employee("Ерасыл", "Казбекулы", "doctor", 64644.61));
        people.add(new Student("Альмира", "Уразбаева", 3.5));
        people.add(new Employee("Алдияр", "Дарибаев", "chef", 50000.00));
        people.add(new Student("Толганай", "Байкадамова", 2.2));

        Collections.sort(people);

        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.printf(
                "%s: %s earns %.2f tenge%n",
                p.getPosition(),
                p.toString(),
                p.getPaymentAmount()
            );
        }
    }
}
