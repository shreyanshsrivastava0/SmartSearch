package trie;

import model.Suggestion;
import java.util.*;

public class AutoComplete {

    private final Trie trie;
    private static final int DEFAULT_TOP_K = 5;

    public AutoComplete() {
        this.trie = new Trie();
    }

    public void loadWord(String word, int frequency) {
        trie.insert(word, frequency);
    }

    public List<Suggestion> getSuggestions(String prefix) {
        return trie.suggest(prefix, DEFAULT_TOP_K);
    }

    public List<Suggestion> getSuggestions(String prefix, int topK) {
        return trie.suggest(prefix, topK);
    }

   
    public void recordSelection(String word) {
        trie.incrementFrequency(word);
        System.out.println("Frequency updated for: " + word);
    }

    public boolean wordExists(String word) {
        return trie.search(word) != -1;
    }

    public void removeWord(String word) {
        trie.delete(word);
    }
}