import java.io.*;
import java.util.*;

public class FileManager {
    public List<String> readWordList() {
        List<String> words = new ArrayList<>();
        try (Scanner s = new Scanner(new File("wordle-words.txt"))) {
            while (s.hasNextLine())
                words.add(s.nextLine().trim());
        } catch (FileNotFoundException e) {
        }
        return words;
    }
}