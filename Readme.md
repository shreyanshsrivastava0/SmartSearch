
Readme · MD
# SmartSearch
 
A search auto-complete engine built in Java using a Trie data structure. You type a prefix, it gives you ranked suggestions instantly — similar to how Google Search or your IDE suggests completions as you type.
 
I built this as a DSA project to go beyond just solving LeetCode problems and actually implement something that resembles a real-world system.
 
---
 
## Demo
 
```
Search > ap
   1. api            [searched 920 times]
   2. apple          [searched 950 times]
   3. application    [searched 870 times]
   4. apply          [searched 600 times]
   5. append         [searched 310 times]
 
Search > select:api
   Frequency updated for: api
 
Search > ap
   1. api            [searched 921 times]
   2. apple          [searched 950 times]
   3. application    [searched 870 times]
   4. apply          [searched 600 times]
   5. append         [searched 310 times]
```
 
When you select a word, its frequency goes up and it gets re-ranked on the next search. The system learns from usage in real time.
 
---
 
## Why I built this
 
Most DSA projects stop at "implement a linked list" or "do a sorting visualizer." I wanted something that you'd actually recognize from everyday software. Auto-complete is everywhere — search bars, code editors, terminal shells — and the Trie is the core reason it's fast.
 
This project helped me understand why hash maps beat arrays for sparse character storage, how DFS collects all words under a prefix, and how to design a system where each component has one clear job.
 
---
 
## How it works
 
The core data structure is a **Trie** — a tree where each node is one character. Words are formed by following paths from the root.
 
```
        root
       / | \
      a  b  s
      |     |
      p     o
      |     |
      p     r
     / \    |
    l   e   t
    |   |   |
    e   t   i
        |   |
        i   n
        |   |
        z   g
        |
        e
        |
        r
```
 
Searching for "app" means walking root → a → p → p, then doing a DFS from that node to collect every word below it. The result gets sorted by frequency and you get the top 5.
 
Each node stores:
- A `HashMap<Character, TrieNode>` for its children
- A boolean `isEndOfWord`
- The frequency count (only meaningful at end nodes)
- The full word string (so DFS doesn't have to reconstruct it)
---
 
## Project structure
 
```
SmartSearch/
├── src/
│   ├── trie/
│   │   ├── TrieNode.java       — one character, children map, frequency
│   │   ├── Trie.java           — insert, search, suggest, delete
│   │   └── AutoComplete.java   — wraps Trie, exposes clean public API
│   ├── model/
│   │   └── Suggestion.java     — word + frequency pair, sortable
│   ├── engine/
│   │   └── SearchEngine.java   — loads dictionary file, handles queries
│   └── Main.java               — interactive terminal loop
├── data/
│   └── words.txt               — dictionary (word,frequency per line)
└── README.md
```
 
---
 
## Getting started
 
You need Java 17 or above. Clone the repo and run from the project root.
 
```bash
git clone https://github.com/yourusername/SmartSearch.git
cd SmartSearch
javac -encoding UTF-8 src/Main.java -d out
java -cp out Main
```
 
**Windows (PowerShell)**
 
```powershell
javac -encoding UTF-8 src\Main.java -d out
java -cp out Main
```
 
If you get encoding errors on Windows, run this once and restart your terminal:
 
```powershell
setx JAVA_TOOL_OPTIONS "-Dfile.encoding=UTF-8"
```
 
---
 
## Usage
 
| What you type | What happens |
|---|---|
| `java` | Shows top 5 suggestions for prefix "java" |
| `select:javascript` | Marks "javascript" as selected, bumps its frequency |
| `exit` | Closes the program |
 
Suggestions are sorted by frequency first, then alphabetically for ties.
 
---
 
## Dictionary format
 
The `data/words.txt` file drives everything. Each line is a word and its starting frequency:
 
```
google,980
java,900
javascript,860
algorithm,800
```
 
You can add any words you want. Higher frequency = shows up earlier in results.
 
---
 
## Complexity
 
| Operation | Time complexity |
|---|---|
| Insert a word | O(L) |
| Exact search | O(L) |
| Get suggestions for prefix | O(P + N) |
| Delete a word | O(L) |
| Space | O(total characters) |
 
L = word length, P = prefix length, N = number of nodes below the prefix.
 
The reason this beats a simple list approach is that a linear scan would be O(N × L) per query — fine for 100 words, unusable for millions.
 
---
 
## Design decisions worth noting
 
**HashMap over a fixed char[26] array for children**
A fixed array wastes memory on sparse nodes and only works for lowercase English. HashMap handles any character and only allocates what's needed.
 
**Storing the full word at end nodes**
During DFS collection, instead of reconstructing the word by walking back up the tree, each end node just holds the complete word string. Slight memory trade-off for much simpler code.
 
**Frequency lives on the node, not a separate map**
No external data structure to keep in sync. Incrementing frequency is O(L) — same cost as a normal lookup.
 
**Suggestion implements Comparable**
Keeps the sorting logic self-contained. Primary key is frequency descending, tiebreaker is alphabetical order. `Collections.sort()` handles the rest.
 
---
 
## What I want to add next
 
- Typo tolerance using Levenshtein edit distance (so "appel" still suggests "apple")
- Prefix boosting for recently searched terms
- REST API with Spring Boot so this runs as an actual backend service
- A simple JavaFX UI with a live dropdown as you type
---
 
## Tech stack
 
- Java 17
- No external libraries — pure DSA from scratch
---