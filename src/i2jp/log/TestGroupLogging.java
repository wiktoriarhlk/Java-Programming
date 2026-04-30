package i2jp.log;

import i2jp.oop.*;

public class TestGroupLogging {
    public static void main(String[] args) {

        // Tworzenie grup
        Group g1 = new Group("Java-A", "Grupa poranna");
        Group g2 = new Group("Java-B", "Grupa wieczorna");

        // Tworzenie studentów
        Student s1 = new Student("Anna", "Nowak", "01.01.2000", Person.Gender.FEMALE, "s001");
        Student s2 = new Student("Jan", "Kowalski", "02.02.2001", Person.Gender.MALE, "s002");
        Student s3 = new Student("Ewa", "Wiśniewska", "03.03.2002", Person.Gender.FEMALE, "s003");

        // Dodawanie do grupy
        g1.addStudent(s1);
        g1.addStudent(s2);

        // Próba dodania do drugiej grupy (WARN - już przypisany)
        g2.addStudent(s1);

        // Usunięcie i przeniesienie
        g1.removeStudent(s2);
        g2.addStudent(s2);

        // Próba usunięcia kogoś kto nie jest w grupie (WARN)
        g2.removeStudent(s3);

        // Próba unassign nieistniejącego (WARN w GroupRegistry)
        i2jp.oop.GroupRegistry.unassign("nieistniejące-id");
    }
}