package i2jp.oop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class DemoSortStatsClassic {
    public static void main(String[] args) {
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

        // 1) Classic comparator: lastName, then firstName
        Comparator<Student> byName = new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                int last = s1.getLastName().compareTo(s2.getLastName());
                return (last != 0) ? last : s1.getFirstName().compareTo(s2.getFirstName());
            }
        };

        // 2) Classic comparator: average descending
        Comparator<Student> byAvgDesc = new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                double a1 = s1.average().orElse(0.0);
                double a2 = s2.average().orElse(0.0);
                return Double.compare(a2, a1);
            }
        };

        // 3) Classic comparator: age ascending
        Comparator<Student> byAgeAsc = new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Integer.compare(s1.getAgeYears(), s2.getAgeYears());
            }
        };

        System.out.println("TOP-3 by average:");

        // Copy to list to allow sorting
        List<Student> list = new ArrayList<>(g.getMembers());
        Collections.sort(list, byAvgDesc);

        for (int i = 0; i < list.size() && i < 3; i++) {
            Student s = list.get(i);
            System.out.printf("%d) %s %s avg=%.2f%n",
                    i + 1,
                    s.getFirstName(),
                    s.getLastName(),
                    s.average().orElse(0.0));
        }

        // Compute averages manually (no streams)
        List<Double> avgs = new ArrayList<>();
        for (Student s : g.getMembers()) {
            avgs.add(s.average().orElse(0.0));
        }

        Collections.sort(avgs);

        double sum = 0.0;
        for (double x : avgs) sum += x;

        double groupAvg = avgs.isEmpty() ? Double.NaN : sum / avgs.size();

        double median;
        if (avgs.isEmpty()) {
            median = Double.NaN;
        } else if (avgs.size() % 2 == 1) {
            median = avgs.get(avgs.size() / 2);
        } else {
            int mid = avgs.size() / 2;
            median = (avgs.get(mid - 1) + avgs.get(mid)) / 2.0;
        }

        System.out.printf("Group average=%.2f, median=%.2f%n", groupAvg, median);
    }
}