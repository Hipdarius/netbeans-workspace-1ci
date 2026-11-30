package h8_spellchecker;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;

public class HashSetSpellChecker extends SpellChecker {
    private final HashSet<String> hsWords = new HashSet<>();

    public HashSetSpellChecker() throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader("DE_Wortliste_UTF8.txt"))) {
            String line = in.readLine();
            while (line != null) {
                hsWords.add(line.trim());
                line = in.readLine();
            }
        }
    }

    @Override
    public ArrayList<Error> analyseText(String text) {
        ArrayList<Error> errors = new ArrayList<>();
        // A word starts with a letter and may contain combining marks.
        String[] words = text.split("^\\P{L}+|[^\\p{L}\\p{M}]\\P{L}*");
        int firstWord = 0;
        if (words.length > 0 && words[0].isEmpty()) {
            firstWord = 1;
        }
        for (int i = firstWord; i < words.length; i++) {
            String word = words[i];
            if (!hsWords.contains(word)) {
                errors.add(new Error(word, i - firstWord));
            }
        }
        return errors;
    }
}
