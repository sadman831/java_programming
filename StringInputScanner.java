import java.util.Scanner; // Step 1: Scanner import kora

public class StringInputScanner {
    public static void main(String[] args) {
        // Step 2: Scanner er object create kora
        Scanner scanner = new Scanner(System.in);

        // Example 1: using next()
        System.out.print("Enter a single word: ");
        String word = scanner.next(); 
        System.out.println("You entered: " + word);

        // Buffer theke extra space ba newline clear korar jonno
        scanner.nextLine(); 

        // Example 2: using nextLine()
        System.out.print("Enter a full sentence: ");
        String sentence = scanner.nextLine();
        System.out.println("You entered: " + sentence);

        // Step 3: Scanner close kora (Good practice)
        scanner.close();
    }
}