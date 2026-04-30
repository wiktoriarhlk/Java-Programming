import java.io.*;
import java.util.*;
import java.util.stream.*;

public class GradesStats {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java GradesStats grades.csv");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(args[0]))) {
            List<Double> grades = br.lines()
                    .skip(1)
                    .map(line -> line.split(",")[1])
                    .map(Double::parseDouble)
                    .collect(Collectors.toList());

            System.out.println("Count:   " + grades.stream().count());
            System.out.println("Average: " + grades.stream().mapToDouble(d -> d).average().orElse(0));
            System.out.println("Min:     " + grades.stream().mapToDouble(d -> d).min().orElse(0));
            System.out.println("Max:     " + grades.stream().mapToDouble(d -> d).max().orElse(0));

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + args[0]);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}