package i2jp.log;

import i2jp.oop.*;
import java.nio.file.Path;

public class TestCsvLogging {
    public static void main(String[] args) {

        // Przygotuj grupę ze studentami
        Group g = new Group("Java-A", "Grupa testowa");

        Student s1 = new Student("Anna", "Nowak", "01.01.2000", Person.Gender.FEMALE, "s001");
        Student s2 = new Student("Jan", "Kowalski", "02.02.2001", Person.Gender.MALE, "s002");
        s1.addGrade(4.0);
        s1.addGrade(5.0);
        s2.addGrade(3.5);

        g.addStudent(s1);
        g.addStudent(s2);

        Path file = Path.of("test_group.csv");

        // Test 1: poprawny export
        try {
            g.exportToCsv(file);
        } catch (Exception e) {
            System.out.println("Błąd exportu: " + e.getMessage());
        }

        // Test 2: poprawny import
        Group g2 = new Group("Java-B", "Grupa importowana");
        try {
            g2.importFromCsv(file);
            System.out.println("Zaimportowano: " + g2);
        } catch (Exception e) {
            System.out.println("Błąd importu: " + e.getMessage());
        }

        // Test 3: import złego pliku (CsvFormatException)
        Path badFile = Path.of("bad.csv");
        try {
            java.nio.file.Files.writeString(badFile, "za;mało;pól\n");
            Group g3 = new Group("Java-C", "Zły plik");
            g3.importFromCsv(badFile);
        } catch (CsvFormatException e) {
            System.out.println("Złapano CsvFormatException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Inny błąd: " + e.getMessage());
        }
    }
}