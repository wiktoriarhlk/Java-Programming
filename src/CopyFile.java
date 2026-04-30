import java.io.*;
import java.net.*;

public class CopyFile {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java CopyFile source destination");
            return;
        }

        String source = args[0];
        String destination = args[1];

        try {
            InputStream in;
            if (source.startsWith("http://") || source.startsWith("https://")) {
                in = new URI(source).toURL().openStream();
            } else {
                in = new FileInputStream(source);
            }

            OutputStream out = new FileOutputStream(destination);
            in.transferTo(out);
            in.close();
            out.close();

            if (source.startsWith("http://") || source.startsWith("https://")) {
                System.out.println("Downloaded and saved to " + destination);
            } else {
                System.out.println("File copied successfully.");
            }

        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        } catch (URISyntaxException e) {
            System.out.println("Invalid URL: " + source);
        }
    }
}