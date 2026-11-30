package h9_dictionary;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/** A dictionary with one index for each direction. */
public class DictionaryModel {

    // These numbers match the order of the choices in the window.
    private int hashMap = 0;
    private int treeMap = 1;
    private int treeSet = 2;

    private int germanToFrench = 0;
    private int frenchToGerman = 1;

    private Index german;
    private Index french;
    private int entryCount;

    public DictionaryModel(int structure) throws IOException {
        german = createIndex(structure);
        french = createIndex(structure);
        loadDictionary();
    }

    private void loadDictionary() throws IOException {
        InputStream stream = getClass().getResourceAsStream("DE-FR_dictionary_UTF8.txt");
        if (stream == null) {
            throw new IOException("Dictionary file was not found.");
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            String line = reader.readLine();
            while (line != null) {
                if (!line.isBlank()) {
                    addLine(line);
                }
                line = reader.readLine();
            }
        }
    }

    private void addLine(String line) throws IOException {
        String[] words = line.split(";", 2);
        if (words.length != 2 || words[0].isBlank() || words[1].isBlank()) {
            throw new IOException("Invalid dictionary line: " + line);
        }

        String germanWord = words[0].trim();
        String frenchWord = words[1].trim();
        german.add(germanWord.toLowerCase(Locale.ROOT), frenchWord);
        french.add(frenchWord.toLowerCase(Locale.ROOT), germanWord);
        entryCount++;
    }

    public List<String> translate(String word, int direction) {
        if (word == null || word.isBlank()) {
            return new ArrayList<>();
        }
        String key = word.trim().toLowerCase(Locale.ROOT);
        if (direction == germanToFrench) {
            return german.find(key);
        }
        return french.find(key);
    }

    public int getEntryCount() {
        return entryCount;
    }

    private Index createIndex(int structure) {
        if (structure == hashMap) {
            return new MapIndex(new HashMap<>());
        } else if (structure == treeMap) {
            return new MapIndex(new TreeMap<>());
        } else {
            return new SetIndex();
        }
    }
}
