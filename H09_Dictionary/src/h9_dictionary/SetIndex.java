package h9_dictionary;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class SetIndex extends Index {

    private TreeSet<Entry> entries = new TreeSet<>();

    public void add(String word, String translation) {
        entries.add(new Entry(word, translation));
    }

    public List<String> find(String word) {
        List<String> result = new ArrayList<>();
        // Start at the first possible translation for this word.
        Entry first = new Entry(word, "");
        // tailSet skips entries that come before this word in alphabetical order.
        for (Entry entry : entries.tailSet(first)) {
            if (!entry.word.equals(word)) {
                break;
            }
            result.add(entry.translation);
        }
        return result;
    }
}
