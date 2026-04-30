package i2jp.oop;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {

    private static final Logger log = LogManager.getLogger(Main.class);

    private static final Scanner sc = new Scanner(System.in);
    private static final AppConfig config = new AppConfig();
    private static final StudentRepository studentRepo = new StudentRepository();
    private static final GroupRepository groupRepo = new GroupRepository();

    public static void main(String[] args) {
        log.info("Application starting...");
        try {
            config.load();
            boolean running = true;

            while (running) {
                printMenu();
                String choice = sc.nextLine().trim();
                log.debug("User selected menu option '{}'", choice);

                switch (choice) {
                    case "1"  -> loadStudentsFromCsv();
                    case "2"  -> loadGroupsFromCsv();
                    case "3"  -> saveStudentsToCsv();
                    case "4"  -> saveGroupsToCsv();
                    case "5"  -> addStudent();
                    case "6"  -> addGroup();
                    case "7"  -> assignStudentToGroup();
                    case "8"  -> removeStudentFromGroup();
                    case "9"  -> showAllStudents();
                    case "10" -> showAllGroups();
                    case "11" -> showGroupDetails();
                    case "0"  -> running = false;
                    default   -> {
                        System.out.println("[!] Unknown option.");
                        log.warn("Unknown menu option: '{}'", choice);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Unexpected fatal error in main()", e);
            System.err.println("Fatal error, see logs for details: " + e.getMessage());
        }
        log.info("Application exiting.");
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n=== Student & Group Manager ===");
        System.out.println("1)  Load students from CSV");
        System.out.println("2)  Load groups from CSV");
        System.out.println("3)  Save students to CSV");
        System.out.println("4)  Save groups to CSV");
        System.out.println("5)  Add new student");
        System.out.println("6)  Add new group");
        System.out.println("7)  Assign student to group");
        System.out.println("8)  Remove student from group");
        System.out.println("9)  Show all students");
        System.out.println("10) Show all groups");
        System.out.println("11) Show group details");
        System.out.println("0)  Exit");
        System.out.print("Select option: ");
    }

    private static void syncCounter() {
        Person.setCounter(studentRepo.size() + 1);
    }

    private static void loadStudentsFromCsv() {
        Path file = Path.of(config.getStudentsFile());
        if (!Files.exists(file)) {
            log.warn("Students file not found: {}", file);
            System.out.println("[!] File not found: " + file);
            return;
        }
        try {
            List<String> lines = Files.readAllLines(file);
            int count = 0;
            for (String line : lines) {
                if (line.isBlank()) continue;
                line = line.replace("\"", "");
                String[] f = line.split(java.util.regex.Pattern.quote(config.getDelimiter()));
                if (f.length != 7) {
                    log.warn("Invalid CSV line (expected 7 fields): {}", line);
                    System.out.println("[!] Invalid line: " + line);
                    continue;
                }

                String id       = f[0];
                String index    = f[1];
                String first    = f[2];
                String last     = f[3];
                String birthDmy = f[4];
                Person.Gender gender = Person.Gender.valueOf(f[5].trim().toUpperCase());
                String inner    = f[6].replace("[", "").replace("]", "").trim();

                List<Double> grades = new ArrayList<>();
                if (!inner.isBlank())
                    for (String part : inner.split(","))
                        grades.add(Double.parseDouble(part.trim()));

                Student s = new Student(id, first, last, birthDmy, gender, index);
                for (double g : grades) s.addGrade(g);
                studentRepo.add(s);
                count++;
            }
            log.info("Loaded {} students from file={}", count, file);
            System.out.println("[OK] Loaded " + count + " students.");
            syncCounter();
        } catch (IOException e) {
            log.error("Read error for file={}", file, e);
            System.out.println("[!] Read error: " + e.getMessage());
        }
    }

    private static void loadGroupsFromCsv() {
        if (studentRepo.isEmpty()) {
            log.warn("Attempted to load groups before loading students");
            System.out.println("[!] Load students first.");
            return;
        }
        Path file = Path.of(config.getGroupsFile());
        if (!Files.exists(file)) {
            log.warn("Groups file not found: {}", file);
            System.out.println("[!] File not found: " + file);
            return;
        }
        try {
            List<String> lines = Files.readAllLines(file);
            int count = 0;
            for (String line : lines) {
                if (line.isBlank()) continue;
                line = line.replace("\"", "");
                String[] f = line.split(java.util.regex.Pattern.quote(config.getDelimiter()));
                if (f.length < 2) continue;
                String name = f[0];
                String desc = f[1];
                String ids  = f.length > 2 ? f[2].replace("[","").replace("]","").trim() : "";

                Group g = new Group(name, desc);
                if (!ids.isBlank())
                    for (String id : ids.split(",")) {
                        Student s = studentRepo.findById(id.trim());
                        if (s != null) g.addStudent(s);
                        else {
                            log.warn("Student not found during group import: ID={}", id.trim());
                            System.out.println("[!] Student not found: ID=" + id.trim());
                        }
                    }
                groupRepo.add(g);
                count++;
            }
            log.info("Loaded {} groups from file={}", count, file);
            System.out.println("[OK] Loaded " + count + " groups.");
        } catch (IOException e) {
            log.error("Read error for file={}", file, e);
            System.out.println("[!] Read error: " + e.getMessage());
        }
    }

    private static void saveStudentsToCsv() {
        if (studentRepo.isEmpty()) {
            log.warn("Attempted to save students but repository is empty");
            System.out.println("[!] No students to save.");
            return;
        }
        try {
            java.time.format.DateTimeFormatter DMY =
                    java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy");
            List<String> lines = studentRepo.getAll().stream()
                    .map(s -> String.join(config.getDelimiter(),
                            s.getId(), s.getIndexNumber(), s.getFirstName(), s.getLastName(),
                            s.getBirthDate().format(DMY), s.getGender().toString(),
                            s.getGrades().stream().map(Object::toString)
                                    .collect(Collectors.joining(",", "[", "]"))))
                    .collect(Collectors.toList());
            Files.write(Path.of(config.getStudentsFile()), lines);
            log.info("Saved {} students to file={}", lines.size(), config.getStudentsFile());
            System.out.println("[OK] Saved " + lines.size() + " students to " + config.getStudentsFile());
        } catch (IOException e) {
            log.error("Write error for file={}", config.getStudentsFile(), e);
            System.out.println("[!] Write error: " + e.getMessage());
        }
    }

    private static void saveGroupsToCsv() {
        if (groupRepo.isEmpty()) {
            log.warn("Attempted to save groups but repository is empty");
            System.out.println("[!] No groups to save.");
            return;
        }
        try {
            List<String> lines = new ArrayList<>();
            for (Group g : groupRepo.getAll()) {
                String ids = g.getMembers().stream()
                        .map(Student::getId)
                        .collect(Collectors.joining(",", "[", "]"));
                lines.add(g.getName() + config.getDelimiter()
                        + g.getDescription() + config.getDelimiter() + ids);
            }
            Files.write(Path.of(config.getGroupsFile()), lines);
            log.info("Saved {} groups to file={}", lines.size(), config.getGroupsFile());
            System.out.println("[OK] Saved " + lines.size() + " groups to " + config.getGroupsFile());
        } catch (IOException e) {
            log.error("Write error for file={}", config.getGroupsFile(), e);
            System.out.println("[!] Write error: " + e.getMessage());
        }
    }

    private static void addStudent() {
        System.out.print("First name: ");  String first = sc.nextLine().trim();
        System.out.print("Last name: ");   String last  = sc.nextLine().trim();

        String birth;
        while (true) {
            System.out.print("Birth date (DD.MM.YYYY): ");
            birth = sc.nextLine().trim();
            try {
                java.time.LocalDate.parse(birth,
                        java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy"));
                break;
            } catch (Exception e) {
                System.out.println("[!] Invalid date. Use DD.MM.YYYY (e.g. 15.03.2003)");
            }
        }

        Person.Gender gender;
        while (true) {
            System.out.print("Gender (MALE/FEMALE/OTHER): ");
            try {
                gender = Person.Gender.valueOf(sc.nextLine().trim().toUpperCase());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("[!] Invalid gender. Use MALE, FEMALE or OTHER.");
            }
        }

        System.out.print("Index number: ");
        String idx = sc.nextLine().trim();
        Student s = new Student(first, last, birth, gender, idx);
        studentRepo.add(s);
        log.info("Added new student: index={} id={}", s.getIndexNumber(), s.getId());
        System.out.println("[OK] Added: " + s + " ID=" + s.getId());
    }

    private static void addGroup() {
        System.out.print("Group name: ");  String name = sc.nextLine().trim();
        System.out.print("Description: "); String desc = sc.nextLine().trim();

        if (groupRepo.contains(name)) {
            log.warn("Attempted to add duplicate group: name={}", name);
            System.out.println("[!] Group already exists.");
            return;
        }
        groupRepo.add(new Group(name, desc));
        log.info("Added new group: name={}", name);
        System.out.println("[OK] Added group: " + name);
    }

    private static void assignStudentToGroup() {
        Student s;
        while (true) {
            System.out.print("Student ID: ");
            s = studentRepo.findById(sc.nextLine().trim());
            if (s != null) break;
            System.out.println("[!] Student not found. Try again.");
        }
        Group g;
        while (true) {
            System.out.print("Group name: ");
            g = groupRepo.findByName(sc.nextLine().trim());
            if (g != null) break;
            System.out.println("[!] Group not found. Try again.");
        }
        boolean ok = g.addStudent(s);
        if (ok) {
            log.info("Assigned student id={} to group={}", s.getId(), g.getName());
            System.out.println("[OK] Assigned " + s.getFirstName() + " to " + g.getName());
        } else {
            System.out.println("[!] Student already in group: " + GroupRegistry.assignedGroup(s.getId()));
        }
    }

    private static void removeStudentFromGroup() {
        Student s;
        while (true) {
            System.out.print("Student ID: ");
            s = studentRepo.findById(sc.nextLine().trim());
            if (s != null) break;
            System.out.println("[!] Student not found. Try again.");
        }
        Group g;
        while (true) {
            System.out.print("Group name: ");
            g = groupRepo.findByName(sc.nextLine().trim());
            if (g != null) break;
            System.out.println("[!] Group not found. Try again.");
        }
        boolean ok = g.removeStudent(s);
        if (ok) {
            log.info("Removed student id={} from group={}", s.getId(), g.getName());
            System.out.println("[OK] Removed.");
        } else {
            System.out.println("[!] Student was not in this group.");
        }
    }

    private static void showAllStudents() {
        if (studentRepo.isEmpty()) {
            System.out.println("[!] No students.");
            return;
        }
        System.out.println("\n--- All students ---");
        for (Student s : studentRepo.getAll())
            System.out.printf("ID=%-8s %s avg=%.2f%n",
                    s.getId(), s, s.average().orElse(Double.NaN));
    }

    private static void showAllGroups() {
        if (groupRepo.isEmpty()) {
            System.out.println("[!] No groups.");
            return;
        }
        System.out.println("\n--- All groups ---");
        groupRepo.getAll().forEach(System.out::println);
    }

    private static void showGroupDetails() {
        System.out.print("Group name: ");
        Group g = groupRepo.findByName(sc.nextLine().trim());
        if (g == null) {
            System.out.println("[!] Group not found.");
            return;
        }
        System.out.println("\n" + g);
        System.out.println("Members:");
        for (Student s : g.getMembers())
            System.out.printf(" - %s %s (index=%s) avg=%.2f%n",
                    s.getFirstName(), s.getLastName(),
                    s.getIndexNumber(), s.average().orElse(Double.NaN));
    }
}