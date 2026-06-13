import engine.SearchEngine;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        SearchEngine engine = new SearchEngine();
        engine.loadDictionary("data/words.txt");

        Scanner sc = new Scanner(System.in);
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║   SmartSearch Auto-Complete  ║");
        System.out.println("╚══════════════════════════════╝");
        System.out.println("Type a prefix to get suggestions.");
        System.out.println("Type 'select:<word>' to pick a suggestion.");
        System.out.println("Type 'exit' to quit.\n");

        while (true) {
            System.out.print("Search > ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) break;

            if (input.startsWith("select:")) {
                engine.selectWord(input.substring(7).trim());
            } else if (!input.isEmpty()) {
                engine.query(input);
            }
        }

        System.out.println("Goodbye!");
        sc.close();
    }
}