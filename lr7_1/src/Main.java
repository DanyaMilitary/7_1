import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        try {
            URL u = new URL("http://dl2.mp3party.net/download/10323628");
            InputStream inputStream = u.openStream();
            Files.copy(inputStream, Paths.get("MASTER BOOT RECORD - VirtuaVerse.mp3"));
            inputStream.close();

            System.out.println("Файл скачан.");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}