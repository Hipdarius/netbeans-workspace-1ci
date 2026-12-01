package h9_dictionary;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

// A map needs a collection as its value to retain multiple translations.
public class MapIndex extends Index {

    private Map<String, TreeSet<String>> entries;

    public MapIndex(Map<String, TreeSet<String>> entries) {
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
        List<String> result = new ArrayList<>();
        TreeSet<String> translations = entries.get(word);
        if (translations != null) {
            for (String translation : translations) {
                result.add(translation);
            }
        }
        return result;
    }
}
