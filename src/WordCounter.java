import java.io.*;
public class WordCounter {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java WordCounter filename");
            return;
        }
        int words = 0, chars = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(args[0]))) {
            String line;
            while ((line = br.readLine()) != null) {
                chars += line.length();
                words += line.split("\\s+").length;
            }
            System.out.println("Words: " + words);
            System.out.println("Characters: " + chars);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
