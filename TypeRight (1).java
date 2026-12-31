import java.util.*;

public class TypeRight {

    
    private static final List<String> WORDS = Arrays.asList(
        "algorithm", "array", "autocomplete", "boolean", "computer",
        "code", "coding", "college", "data", "dictionary",
        "development", "function", "hashmap", "java", "language",
        "logic", "program", "programming", "project", "recursion",
        "search", "software", "spell", "string", "structure",
        "student", "technology", "typing", "university", "window"
    );

    private static final Set<String> DICTIONARY =
        new HashSet<>(WORDS);


    static boolean recursiveEquals(String a, String b, int index) {
        if (a.length() != b.length()) {
            return false;
        }

        if (index == a.length()) {
            return true;
        }

        if (a.charAt(index) != b.charAt(index)) {
            return false;
        }

        return recursiveEquals(a, b, index + 1);
    }


    static boolean bruteForceSearch(String word) {
        for (String dictionaryWord : WORDS) {
            if (recursiveEquals(dictionaryWord, word, 0)) {
                return true;
            }
        }
        return false;
    }
    static boolean optimizedSearch(String word) {
        return DICTIONARY.contains(word);
    }

  
    static List<String> autocomplete(String prefix) {
        List<String> suggestions = new ArrayList<>();

        for (String word : WORDS) {
            if (word.startsWith(prefix)) {
                suggestions.add(word);
            }
        }

        return suggestions;
    }

   
    static int longestUniqueSubstring(String text) {
        Map<Character, Integer> lastSeen = new HashMap<>();

        int left = 0;
        int best = 0;

        for (int right = 0; right < text.length(); right++) {
            char current = text.charAt(right);

            if (lastSeen.containsKey(current)
                    && lastSeen.get(current) >= left) {
                left = lastSeen.get(current) + 1;
            }

            lastSeen.put(current, right);
            best = Math.max(best, right - left + 1);
        }

        return best;
    }

 
    static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    static String normaliseWord(String word) {
        return word.toLowerCase().replaceAll("[^a-z]", "");
    }

    static void checkSpelling(Scanner sc) {
        System.out.print("Enter a word: ");
        String word = normaliseWord(sc.nextLine().trim());

        if (word.isEmpty()) {
            System.out.println("Please enter a valid word.");
            return;
        }

        boolean bruteResult = bruteForceSearch(word);
        boolean fastResult = optimizedSearch(word);

        System.out.println("\n--- SPELL CHECK RESULT ---");
        System.out.println("Brute-force search: "
                + (bruteResult ? "Word found" : "Word not found"));
        System.out.println("HashSet search: "
                + (fastResult ? "Word found" : "Word not found"));

        if (!fastResult) {
            System.out.println("\nPossible suggestions:");
            List<String> suggestions = autocomplete(word);

            if (suggestions.isEmpty()) {
                System.out.println("No matching prefix suggestions.");
            } else {
                for (String suggestion : suggestions) {
                    System.out.println("- " + suggestion);
                }
            }
        }
    }

    static void showAutocomplete(Scanner sc) {
        System.out.print("Enter a prefix: ");
        String prefix = normaliseWord(sc.nextLine().trim());

        if (prefix.isEmpty()) {
            System.out.println("Please enter a valid prefix.");
            return;
        }

        List<String> suggestions = autocomplete(prefix);

        System.out.println("\n--- AUTOCOMPLETE SUGGESTIONS ---");

        if (suggestions.isEmpty()) {
            System.out.println("No suggestions found.");
        } else {
            for (String word : suggestions) {
                System.out.println("- " + word);
            }
        }
    }

    static void analyseText(Scanner sc) {
        System.out.print("Enter a word or sentence: ");
        String input = sc.nextLine();

        String cleaned = input.toLowerCase()
                              .replaceAll("[^a-z0-9]", "");

        if (cleaned.isEmpty()) {
            System.out.println("Please enter some letters or numbers.");
            return;
        }

        System.out.println("\n--- TEXT ANALYSIS ---");
        System.out.println("Longest substring without repeating "
                + "characters: " + longestUniqueSubstring(cleaned));
        System.out.println("Palindrome: "
                + (isPalindrome(cleaned) ? "Yes" : "No"));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("==================================");
        System.out.println("       TYPERIGHT");
        System.out.println("  Spell Checker & Autocomplete");
        System.out.println("==================================");

        do {
            System.out.println("\n1. Spell Check");
            System.out.println("2. Autocomplete");
            System.out.println("3. Text Analysis");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a number from 1 to 4.");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine(); // Consume the newline.

            switch (choice) {
                case 1:
                    checkSpelling(sc);
                    break;

                case 2:
                    showAutocomplete(sc);
                    break;

                case 3:
                    analyseText(sc);
                    break;

                case 4:
                    System.out.println("Thank you for using TypeRight!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
