package trie;

import model.Suggestion;
import java.util.*;

public class Trie {

    private final TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

   
    public void insert(String word, int frequency) {
        TrieNode current = root;

        for (char ch : word.toLowerCase().toCharArray()) {
          
            current.children.putIfAbsent(ch, new TrieNode());
            current = current.children.get(ch);
        }

        current.isEndOfWord = true;
        current.word = word.toLowerCase();
        current.frequency = frequency;
    }

 
    public int search(String word) {
        TrieNode node = getNode(word);
        if (node != null && node.isEndOfWord) {
            return node.frequency;
        }
        return -1;
    }


    public boolean startsWith(String prefix) {
        return getNode(prefix) != null;
    }

   
    public List<Suggestion> suggest(String prefix, int topK) {
        List<Suggestion> results = new ArrayList<>();
        TrieNode prefixNode = getNode(prefix.toLowerCase());

        if (prefixNode == null) return results; 

        
        dfsCollect(prefixNode, results);

       
        Collections.sort(results);

        return results.subList(0, Math.min(topK, results.size()));
    }

    
    public void incrementFrequency(String word) {
        TrieNode node = getNode(word);
        if (node != null && node.isEndOfWord) {
            node.frequency++;
        }
    }

    
    public boolean delete(String word) {
        return deleteHelper(root, word.toLowerCase(), 0);
    }

  

    private TrieNode getNode(String prefix) {
        TrieNode current = root;
        for (char ch : prefix.toLowerCase().toCharArray()) {
            if (!current.children.containsKey(ch)) return null;
            current = current.children.get(ch);
        }
        return current;
    }

    private void dfsCollect(TrieNode node, List<Suggestion> results) {
        if (node.isEndOfWord) {
            results.add(new Suggestion(node.word, node.frequency));
        }
        for (TrieNode child : node.children.values()) {
            dfsCollect(child, results);
        }
    }

    private boolean deleteHelper(TrieNode current, String word, int index) {
        if (index == word.length()) {
            if (!current.isEndOfWord) return false;
            current.isEndOfWord = false;
            current.word = null;
            return current.children.isEmpty(); 
        }

        char ch = word.charAt(index);
        TrieNode child = current.children.get(ch);
        if (child == null) return false;

        boolean shouldDelete = deleteHelper(child, word, index + 1);

        if (shouldDelete) {
            current.children.remove(ch);
            return current.children.isEmpty() && !current.isEndOfWord;
        }
        return false;
    }
}