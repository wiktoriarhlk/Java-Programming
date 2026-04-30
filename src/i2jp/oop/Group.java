package i2jp.oop;

import java.util.*;

//zad 5
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

//zad 6
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Group {
    private static final Logger log = LogManager.getLogger(Group.class);

    private final String name;
    private String description;
    private final Set<Student> members = new LinkedHashSet<>();

    public Group(String name, String description) {
        this.name = name;
        this.description = description;
        log.info("Group created: name='{}', description='{}'", name, description);
    }

    public boolean addStudent(Student s) {
        if (GroupRegistry.isAssigned(s.getId())) {
            String assigned = GroupRegistry.assignedGroup(s.getId());
            log.warn("Cannot add student id={} to group='{}' — already in group='{}'",
                    s.getId(), name, assigned);
            return false;
        }
        boolean ok = members.add(s);
        if (ok) {
            GroupRegistry.assign(s.getId(), name);
            log.info("Student index={} added to group='{}'", s.getIndexNumber(), name);
        }
        return ok;
    }

    public boolean removeStudent(Student s) {
        boolean ok = members.remove(s);
        if (ok) {
            GroupRegistry.unassign(s.getId());
            log.info("Student index={} removed from group='{}'", s.getIndexNumber(), name);
        } else {
            log.warn("Attempt to remove not-member index={} from group='{}'",
                    s.getIndexNumber(), name);
        }
        return ok;
    }

    public Set<Student> getMembers() {
        return Collections.unmodifiableSet(members);
    }

    @Override
    public String toString() {
        return "Group " + name + " (" + description + ") size=" + members.size();
    }

    // zad 5
    private static final DateTimeFormatter DMY = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public void exportToCsv(Path file) throws IOException {
        exportToCsv(file, ";");
    }

    public void exportToCsv(Path file, String delimiter) throws IOException {
        log.info("Exporting {} students from group='{}' to file={}", members.size(), name, file);

        List<String> lines = members.stream()
                .map(s -> String.join(delimiter,
                        s.getId(),
                        s.getIndexNumber(),
                        s.getFirstName(),
                        s.getLastName(),
                        s.getBirthDate().format(DMY),
                        s.getGrades().stream()
                                .map(Object::toString)
                                .collect(Collectors.joining(",", "[", "]"))))
                .peek(line -> log.debug("CSV line: {}", line))
                .collect(Collectors.toList());

        try {
            Files.write(file, lines);
            log.info("Export successful: {} lines written to {}", lines.size(), file);
        } catch (IOException e) {
            log.error("Export failed for file={}: {}", file, e.getMessage());
            throw e;
        }
    }

    // zad 6
    public void importFromCsv(Path file) throws IOException, CsvFormatException {
        importFromCsv(file, ";");
    }

    public void importFromCsv(Path file, String delimiter) throws IOException, CsvFormatException {
        log.info("Importing students into group='{}' from file={}", name, file);

        List<String> lines = Files.readAllLines(file);
        int imported = 0;

        for (String line : lines) {
            log.debug("Raw CSV line: {}", line);

            String[] f = line.split(Pattern.quote(delimiter));
            if (f.length != 6) {
                String msg = "Malformed CSV line (expected 6 fields): " + line;
                log.error(msg);
                throw new CsvFormatException(msg);
            }

            String index    = f[1];
            String first    = f[2];
            String last     = f[3];
            String birthDmy = f[4];
            String inner    = f[5].replace("[", "").replace("]", "").trim();

            Student s = new Student(first, last, birthDmy, Person.Gender.OTHER, index);

            if (!inner.isBlank()) {
                for (String part : inner.split(",")) {
                    s.addGrade(Double.parseDouble(part.trim()));
                }
            }

            if (addStudent(s)) imported++;
        }

        log.info("Import finished: {} students imported into group='{}'", imported, name);
    }

    // gettery
    public String getName() { return name; }
    public String getDescription() { return description; }
}