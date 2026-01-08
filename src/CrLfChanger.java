import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class CrLfChanger {
    private static final String FILE_NAME = "example.txt";
    private static final String DEFAULT_CONTENT = "Hello world\nHello world\n";

    public static void main(String[] args) {
        Path path = Paths.get(FILE_NAME);

        try {
            if (!Files.exists(path)) {
                System.out.println("File not found. Creating " + FILE_NAME);
                Files.writeString(path, DEFAULT_CONTENT);
            }

            byte[] bytes = Files.readAllBytes(path);
            String content = new String(bytes);
            
            String oldEnding;
            String newEnding;
            String newContent;

            if (content.contains("\r\n")) {
                oldEnding = "CRLF";
                newEnding = "LF";
                newContent = content.replace("\r\n", "\n");
            } else if (content.contains("\n")) {
                oldEnding = "LF";
                newEnding = "CRLF";
                newContent = content.replace("\n", "\r\n");
            } else {
                // If no line endings found, default to adding LF or just report no change
                // But the requirement says "if ending is LF change to CRLF..."
                // For a single line without ending, we might just assume LF if it's the standard.
                // However, the default content has LF.
                System.out.println("No line endings detected or unsupported format.");
                return;
            }

            Files.writeString(path, newContent);
            System.out.println("Old line ending: " + oldEnding);
            System.out.println("New line ending: " + newEnding);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
