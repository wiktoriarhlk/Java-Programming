package i2jp.oop;

import java.io.*;
import java.nio.file.*;
import java.util.Properties;

public class AppConfig {
    private String delimiter = ";";
    private String studentsFile = "students.csv";
    private String groupsFile = "groups.csv";

    public void load() throws IOException {
        Path config = Path.of("console.properties");
        Properties props = new Properties();

        if (!Files.exists(config)) {
            props.setProperty("delimiter", delimiter);
            props.setProperty("students", studentsFile);
            props.setProperty("groups", groupsFile);
            props.store(Files.newBufferedWriter(config), "Config");
            System.out.println("[INFO] Created default configuration: console.properties");
        } else {
            props.load(Files.newBufferedReader(config));
            delimiter    = props.getProperty("delimiter", delimiter);
            studentsFile = props.getProperty("students", studentsFile);
            groupsFile   = props.getProperty("groups", groupsFile);
            System.out.println("[INFO] Loaded configuration: " + config);
        }
    }

    public String getDelimiter()    { return delimiter; }
    public String getStudentsFile() { return studentsFile; }
    public String getGroupsFile()   { return groupsFile; }
}