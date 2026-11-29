package h8_spellchecker;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.TreeSet;

public class TreeSetSpellChecker extends SpellChecker {
    private final TreeSet<String> tsWords = new TreeSet<>();

    public TreeSetSpellChecker() throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader("DE_Wortliste_UTF8.txt"))) {
            String line;
            while((line = in.readLine()) != null) {
                tsWords.add(line.trim());
            }
        }
    }

    @Override
    public ArrayList<Error> analyseText(String text) {
        ArrayList<Error> errors = new ArrayList<>();
        // A word starts with a letter and may contain combining marks.
        String[] words = text.split("^\\P{L}+|[^\\p{L}\\p{M}]\\P{L}*");
        int firstWord = words.length > 0 && words[0].isEmpty() ? 1 : 0;
        for (int i = firstWord; i < words.length; i++) {
            String word = words[i];
            if (!tsWords.contains(word)) {
                errors.add(new Error(word, i - firstWord));
            }
        }
        return errors;
    }
}
