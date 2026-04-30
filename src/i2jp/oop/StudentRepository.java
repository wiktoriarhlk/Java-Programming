package i2jp.oop;

import java.util.*;

public class StudentRepository {
    private final Map<String, Student> students = new LinkedHashMap<>();

    public void add(Student s) {
        students.put(s.getId(), s);
    }

    public Student findById(String id) {
        return students.get(id);
    }

    public Collection<Student> getAll() {
        return Collections.unmodifiableCollection(students.values());
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }

    public int size() {
        return students.size();
    }
}