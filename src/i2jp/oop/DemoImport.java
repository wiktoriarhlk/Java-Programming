// File: src/i2jp/oop/DemoImport.java
package i2jp.oop;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DemoImport {
    public static void main(String[] args) throws IOException, CsvFormatException {
        Group g = new Group("G1", "Java Monday");

        Path file = Paths.get("group.csv");
        g.importFromCsv(file);

        System.out.println("Imported " + g.getMembers().size() + " students from " + file);
        System.out.println();

        for (Student s : g.getMembers()) {
            System.out.println(s + " grades=" + s.getGrades());
        }
    }
}