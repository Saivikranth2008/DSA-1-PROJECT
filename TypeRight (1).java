
import java.util.*;

public class TypeRight {

    static List<String> words = new ArrayList<>(
        Arrays.asList("algorithm", "array", "autocomplete",
        "boolean", "code", "coding", "college", "computer",
        "data", "dictionary", "function", "hashmap", "java",
        "language", "logic", "program", "programming",
        "project", "recursion", "search", "software",
        "spell", "string", "student", "technology",
        "typing", "university", "window")
    );

    static {
        Collections.sort(words);
    }

    static Set<String> dictionary = new HashSet<>(words);

    // Binary Search
    static boolean binarySearch(String word) {
        int low = 0, high = words.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int c = words.get(mid).compareTo(word);

            if (c == 0) return true;
            if (c < 0) low = mid + 1;
            else high = mid - 1;
        }
        return false;
    }

    // Brute Force Search
    static boolean bruteSearch(String word) {
        for (String w : words)
            if (w.equals(word)) return true;
        return false;
    }

    // Autocomplete using Binary Search
    static List<String> autocomplete(String prefix) {
        List<String> result = new ArrayList<>();
        int low = 0, high = words.size();

        while (low < high) {
            int mid = low + (high - low) / 2;
            if (words.get(mid).compareTo(prefix) < 0)
                low = mid + 1;
            else high = mid;
        }

        while (low < words.size() &&
               words.get(low).startsWith(prefix)) {
            result.add(words.get(low++));
        }
        return result;
    }

    // Check if unique substring of length k exists
    static boolean possible(String s, int k) {
        Set<Character> set = new HashSet<>();
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            while (set.contains(ch))
                set.remove(s.charAt(left++));

            set.add(ch);

            if (right - left + 1 >= k) return true;
        }
        return k == 0;
    }

    // Binary Search on the Answer
    static int longestUnique(String s) {
        int low = 0, high = s.length(), ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (possible(s, mid)) {
                ans = mid;
                low = mid + 1;
            } else high = mid - 1;
        }
        return ans;
    }

    // Palindrome
    static boolean palindrome(String s) {
        int l = 0, r = s.length() - 1;

        while (l < r)
            if (s.charAt(l++) != s.charAt(r--))
                return false;

        return true;
    }

    static String clean(String s) {
        return s.toLowerCase().replaceAll("[^a-z]", "");
    }

    static void spellCheck(Scanner sc) {
        System.out.print("Enter a word: ");
        String word = clean(sc.nextLine());

        if (word.isEmpty()) {
            System.out.println("Invalid word.");
            return;
        }

        System.out.println("Brute Force: " + bruteSearch(word));
        System.out.println("HashSet: " + dictionary.contains(word));
        System.out.println("Binary Search: " + binarySearch(word));

        if (!binarySearch(word))
            System.out.println("Suggestions: " + autocomplete(word));
    }

    static void analyse(Scanner sc) {
        System.out.print("Enter text: ");
        String s = clean(sc.nextLine());

        if (s.isEmpty()) {
            System.out.println("Invalid input.");
            return;
        }

        System.out.println("Longest unique substring: "
                + longestUnique(s));
        System.out.println("Palindrome: " + palindrome(s));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- TYPERIGHT ---");
            System.out.println("1. Spell Check");
            System.out.println("2. Autocomplete");
            System.out.println("3. Text Analysis");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Enter a valid number.");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    spellCheck(sc);
                    break;

                case 2:
                    System.out.print("Enter prefix: ");
                    String prefix = clean(sc.nextLine());
                    System.out.println("Suggestions: "
                            + autocomplete(prefix));
                    break;

                case 3:
                    analyse(sc);
                    break;

                case 4:
                    System.out.println("Thank you for using TypeRight!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}
