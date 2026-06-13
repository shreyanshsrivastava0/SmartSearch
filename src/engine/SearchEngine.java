package engine;

import model.Suggestion;
import trie.AutoComplete;

import java.io.*;
import java.util.List;

public class SearchEngine {

    private final AutoComplete autoComplete;

    public SearchEngine() {
        this.autoComplete = new AutoComplete();
    }

   
    public void loadDictionary(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                String[] parts = line.trim().split(",");
                if (parts.length == 2) {
                    String word = parts[0].trim();
                    int freq = Integer.parseInt(parts[1].trim());
                    autoComplete.loadWord(word, freq);
                    count++;
                }
            }
            System.out.println(" Loaded " + count + " words into Trie.");
        } catch (IOException e) {
            System.err.println("Error loading dictionary: " + e.getMessage());
        }
    }

    public void query(String prefix) {
        System.out.println("\n Suggestions for \"" + prefix + "\":");
        List<Suggestion> suggestions = autoComplete.getSuggestions(prefix);

        if (suggestions.isEmpty()) {
            System.out.println("   No suggestions found.");
        } else {
            for (int i = 0; i < suggestions.size(); i++) {
                System.out.println("   " + (i + 1) + ". " + suggestions.get(i));
            }
        }
    }

    public void selectWord(String word) {
        autoComplete.recordSelection(word);
    }
}