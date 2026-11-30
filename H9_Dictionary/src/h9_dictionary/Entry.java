package h9_dictionary;

// Each pair must include the translation in its ordering, or TreeSet would
// discard other translations for the same word as duplicates.
public class Entry implements Comparable<Entry> {

    String word;
    String translation;

    public Entry(String word, String translation) {
        this.word = word;
        this.translation = translation;
    }

    public int compareTo(Entry other) {
        // Compare the words first. If they match, compare the translations.
        int comparison = word.compareTo(other.word);
        if (comparison == 0) {
            return translation.compareTo(other.translation);
        }
        return comparison;
    }
}
