// File: src/i2jp/oop/DemoExport.java
package i2jp.oop;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DemoExport {
    public static void main(String[] args) throws IOException {
        Group g = new Group("G1", "Java Monday");

        Student a = new Student("Anna", "Kowalska", "15.03.2003", Person.Gender.FEMALE, "S1");
        a.addGrade(5.0); a.addGrade(4.5); a.addGrade(4.5);

        Student p = new Student("Piotr", "Nowak", "02.09.2002", Person.Gender.MALE, "S2");
        p.addGrade(4.0); p.addGrade(4.0); p.addGrade(4.0);

        Student j = new Student("Julia", "Mazur", "01.01.2004", Person.Gender.FEMALE, "S3");
        j.addGrade(3.5); j.addGrade(3.5);

        g.addStudent(a);
        g.addStudent(p);
        g.addStudent(j);

        Path file = Paths.get("groups.csv");
        g.exportToCsv(file);

        System.out.println("Exported " + g.getMembers().size() + " students to " + file);
    }
}