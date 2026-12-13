import java.util.HashSet;
import java.util.Scanner;

public class PasswordChecker {

    public static boolean isGood(String password,
                                 HashSet<String> dictionary) {

        // Rule 1: At least 8 characters
        if (password.length() < 8)
            return false;

        // Rule 2: Cannot be a dictionary word
        if (dictionary.contains(password))
            return false;

        int n = password.length();

        // Rule 3: Cannot be a word followed by a digit
        if (Character.isDigit(password.charAt(n - 1))) {
            String word = password.substring(0, n - 1);

            if (dictionary.contains(word))
                return false;
        }

        // Rule 4: Cannot be two words separated by a digit
        for (int i = 1; i < n - 1; i++) {
            if (Character.isDigit(password.charAt(i))) {

                String first = password.substring(0, i);
                String second = password.substring(i + 1);

                if (dictionary.contains(first) &&
                    dictionary.contains(second))
                    return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Please enter a password.");
            return;
        }

        String password = args[0];
        HashSet<String> dictionary = new HashSet<>();

        Scanner scanner = new Scanner(System.in);

        // Read dictionary from standard input
        while (scanner.hasNext()) {
            dictionary.add(scanner.next());
        }

        scanner.close();

        if (isGood(password, dictionary))
            System.out.println("Good password");
        else
            System.out.println("Bad password");
    }
}