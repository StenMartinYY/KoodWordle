import java.util.*;

public class WordleGame {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide a number as command line argument");
            return;
        }
        try {
            int idx = Integer.parseInt(args[0]);
            new WordleGame().run(idx);
        } catch (NumberFormatException e) {
            System.out.println("Invalid command-line argument. Please launch with a valid number.");
        }
    }

    public void run(int idx) {
        Scanner scanner = new Scanner(System.in);
        FileManager fm = new FileManager();
        List<String> words = fm.readWordList();

        if (words.isEmpty() || idx < 0 || idx >= words.size()) {
            System.out.println("Press Enter to exit...");
            return;
        }

        String secret = words.get(idx).toLowerCase();
        System.out.print("Enter your username: ");

        // Turvaline username lugemine
        if (!scanner.hasNextLine())
            return;
        String username = scanner.nextLine();

        System.out.println("Welcome to Wordle! Guess the 5-letter word.");

        GameLogic logic = new GameLogic(secret);
        UserStats stats = new UserStats(username);
        boolean won = false;

        while (logic.getAttemptsRemaining() > 0) {
            System.out.print("Enter your guess:  "); // Topelttühik!

            // Turvaline guessi lugemine
            if (!scanner.hasNextLine())
                return;
            String guess = scanner.nextLine().toLowerCase();

            if (guess.length() != 5) {
                System.out.println("Your guess must be exactly 5 letters long.");
                continue;
            }
            if (!guess.matches("[a-z]+")) {
                System.out.println("Your guess must only contain lowercase letters.");
                continue;
            }
            if (!words.contains(guess)) {
                System.out.println("Word not in list. Please enter a valid word.");
                continue;
            }

            if (guess.equals(secret)) {
                won = true;
                logic.decrementAttempts();
                break;
            }

            String feedback = logic.checkGuess(guess);
            System.out.println("Feedback: " + feedback);
            System.out.println("Remaining letters: " + logic.getRemainingLetters());
            System.out.println("Attempts remaining: " + logic.getAttemptsRemaining());
        }

        if (won) {
            System.out.println("Congratulations! You've guessed the word correctly.");
        } else {
            System.out.println("Game over. The correct word was: " + secret);
        }

        stats.updateStats(won, 6 - logic.getAttemptsRemaining());
        System.out.print("Do you want to see your stats? (yes/no): ");

        // Turvaline stats vastuse lugemine
        if (scanner.hasNextLine()) {
            if (scanner.nextLine().equalsIgnoreCase("yes")) {
                stats.printStats();
            }
        }
    }
}