package i2jp.log;

import i2jp.oop.Person;
import i2jp.oop.Student;

public class TestLogging {
    public static void main(String[] args) {

        // Test Person
        Person p = new Person("Jan", "Kowalski", "01.01.1990", Person.Gender.MALE);
        System.out.println(p);

        // Test Student - poprawne oceny
        Student s = new Student("Anna", "Nowak", "15.03.2000", Person.Gender.FEMALE, "s123456");
        s.addGrade(4.0);
        s.addGrade(5.0);
        s.addGrade(3.5);
        System.out.println(s);
        System.out.println("Średnia: " + s.average());

        // Test Student - zła ocena (powinna pojawić się ERROR)
        try {
            s.addGrade(6.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Złapano wyjątek: " + e.getMessage());
        }
    }
}