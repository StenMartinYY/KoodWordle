import java.util.*;

public class GameLogic {
    private String secret;
    private int attemptsRemaining = 6;
    private Set<Character> remainingLetters;

    public GameLogic(String secret) {
        this.secret = secret;
        this.remainingLetters = new TreeSet<>();
        for (char c = 'A'; c <= 'Z'; c++)
            remainingLetters.add(c);
    }

    public String checkGuess(String guess) {
        StringBuilder sb = new StringBuilder();
        attemptsRemaining--;
        for (int i = 0; i < 5; i++) {
            char g = guess.charAt(i);
            // Eemaldame tähe ainult siis, kui teda pole saladuses üldse olemas
            if (secret.indexOf(g) == -1) {
                remainingLetters.remove(Character.toUpperCase(g));
            }

            if (g == secret.charAt(i)) {
                sb.append("\u001B[32m").append(Character.toUpperCase(g)).append("\u001B[0m");
            } else if (secret.contains(String.valueOf(g))) {
                sb.append("\u001B[33m").append(Character.toUpperCase(g)).append("\u001B[0m");
            } else {
                sb.append("\u001B[37m").append(Character.toUpperCase(g)).append("\u001B[0m");
            }
        }
        return sb.toString();
    }

    public void decrementAttempts() {
        attemptsRemaining--;
    }

    public String getRemainingLetters() {
        List<String> letters = new ArrayList<>();
        for (Character c : remainingLetters)
            letters.add(c.toString());
        return String.join(" ", letters);
    }

    public int getAttemptsRemaining() {
        return attemptsRemaining;
    }
}