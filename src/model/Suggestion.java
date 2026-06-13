package model;

public class Suggestion implements Comparable<Suggestion> {

    public String word;
    public int frequency;

    public Suggestion(String word, int frequency) {
        this.word = word;
        this.frequency = frequency;
    }


    @Override
    public int compareTo(Suggestion other) {
        if (this.frequency != other.frequency) {
            return other.frequency - this.frequency; 
        }
        return this.word.compareTo(other.word);     
    }

    @Override
    public String toString() {
        return word + "  [searched " + frequency + " times]";
    }
}