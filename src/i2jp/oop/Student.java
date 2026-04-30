package i2jp.oop;

import java.util.*;
import java.util.stream.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Student extends Person {

    private static final Logger log = LogManager.getLogger(Student.class);

    private final String indexNumber;
    private final List<Double> grades = new ArrayList<>();
    private static final Set<Double> ALLOWED = Set.of(2.0, 3.0, 3.5, 4.0, 4.5, 5.0);

    // do dodawania w terminalu
    public Student(String firstName, String lastName, String birthDmy, Gender gender, String indexNumber) {
        super(firstName, lastName, birthDmy, gender);
        this.indexNumber = indexNumber;

        log.info("New Student created: index={} personId={}", indexNumber, getId());
    }

    // do wczytywania z csv
    public Student(String id, String firstName, String lastName, String birthDmy, Gender gender, String indexNumber) {
        super(id, firstName, lastName, birthDmy, gender);
        this.indexNumber = indexNumber;
    }

    public String getIndexNumber() { return indexNumber; }

    public void addGrade(double g) {
        if (!ALLOWED.contains(g)) {
            log.error("Invalid grade={} for student index={}", g, indexNumber);
            throw new IllegalArgumentException("Grade not allowed: " + g);
        }
        grades.add(g); // najpierw dodaj
        log.debug("Added grade={} for student index={}, total grades={}", g, indexNumber, grades.size()); // potem loguj
    }

    public OptionalDouble average() {
        return grades.stream().mapToDouble(Double::doubleValue).average();
    }

    public List<Double> getGrades() {
        return Collections.unmodifiableList(grades);
    }

    @Override
    public String toString() {
        return super.toString() + " [index=" + indexNumber + "]";
    }
}