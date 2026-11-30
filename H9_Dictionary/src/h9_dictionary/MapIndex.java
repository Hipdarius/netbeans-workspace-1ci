package h9_dictionary;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

// A map needs a collection as its value to retain multiple translations.
class MapIndex implements Index {

    private final Map<String, TreeSet<String>> entries;

    MapIndex(Map<String, TreeSet<String>> entries) {
        this.entries = entries;
    }

    public void add(String word, String translation) {
        TreeSet<String> translations = entries.get(word);
        if (translations == null) {
            translations = new TreeSet<>();
            entries.put(word, translations);
        }
        translations.add(translation);
    }

    public List<String> find(String word) {
        TreeSet<String> translations = entries.get(word);
        if (translations == null) {
            return Collections.emptyList();
        }
        return new ArrayList<>(translations);
    }
}
