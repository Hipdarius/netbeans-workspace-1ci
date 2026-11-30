package h9_dictionary;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

class SetIndex implements Index {

    private final TreeSet<Entry> entries = new TreeSet<>();

    public void add(String word, String translation) {
        entries.add(new Entry(word, translation));
    }

    public List<String> find(String word) {
        List<String> result = new ArrayList<>();
        // Start at the first possible translation for this word.
        Entry first = new Entry(word, "");
        for (Entry entry : entries.tailSet(first)) {
            if (!entry.word.equals(word)) {
                break;
            }
            result.add(entry.translation);
        }
        return result;
    }
}
