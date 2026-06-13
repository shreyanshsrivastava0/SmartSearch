package trie;

import java.util.HashMap;
import java.util.Map;

public class TrieNode {

    public Map<Character, TrieNode> children; 
    public boolean isEndOfWord;               
    public int frequency;                
    public String word;                      

    public TrieNode() {
        children = new HashMap<>();
        isEndOfWord = false;
        frequency = 0;
        word = null;
    }
}