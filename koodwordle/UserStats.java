import java.io.*;
import java.util.*;

public class UserStats {
    private String username;
    private int played, won;
    private double avgAttempts;

    public UserStats(String username) {
        this.username = username;
        loadStats();
    }

    private void loadStats() {
        File file = new File(username + ".txt");
        if (file.exists()) {
            try (Scanner s = new Scanner(file)) {
                if (s.hasNextLine())
                    played = Integer.parseInt(s.nextLine().split(": ")[1]);
                if (s.hasNextLine())
                    won = Integer.parseInt(s.nextLine().split(": ")[1]);
                if (s.hasNextLine())
                    avgAttempts = Double.parseDouble(s.nextLine().split(": ")[1].replace(",", "."));
            } catch (Exception e) {
            }
        }
    }

    public void updateStats(boolean isWin, int attempts) {
        double totalAttempts = avgAttempts * played;
        played++;
        if (isWin)
            won++;
        avgAttempts = (totalAttempts + attempts) / (double) played;
        saveStats();
    }

    private void saveStats() {
        try (PrintWriter out = new PrintWriter(new FileWriter(username + ".txt"))) {
            out.println("Games played: " + played);
            out.println("Games won: " + won);
            out.printf(Locale.US, "Average attempts per game: %.1f\n", avgAttempts);
        } catch (IOException e) {
        }
    }

    public void printStats() {
        System.out.println("Stats for " + username + ":");
        System.out.println("Games played: " + played);
        System.out.println("Games won: " + won);
        System.out.printf(Locale.US, "Average attempts per game: %.1f\n", avgAttempts);
    }
}