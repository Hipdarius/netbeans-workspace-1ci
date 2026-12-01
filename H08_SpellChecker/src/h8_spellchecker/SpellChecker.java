package h8_spellchecker;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;

public abstract class SpellChecker {
    private Collection<String> words;

    public SpellChecker(Collection<String> words) throws IOException {
        this.words = words;
        try (BufferedReader in = new BufferedReader(
                new FileReader("DE_Wortliste_UTF8.txt", StandardCharsets.UTF_8))) {
            String line = in.readLine();
            while (line != null) {
                words.add(line.trim());
                line = in.readLine();
            }
        }
    }

    public ArrayList<Error> analyseText(String text) {
        ArrayList<Error> errors = new ArrayList<>();
        int index = 0;
        boolean startOfSentence = true;

        while (index < text.length()) {
            char character = text.charAt(index);
            if (Character.isLetter(character)) {
                int start = index;
                while (index < text.length() && Character.isLetter(text.charAt(index))) {
                    index++;
                }

                String word = text.substring(start, index);
                boolean known = words.contains(word);
                if (!known && startOfSentence && Character.isUpperCase(character)) {
                    known = words.contains(word.toLowerCase(Locale.ROOT));
                }
                if (!known) {
                    errors.add(new Error(word, start));
                }
                startOfSentence = false;
            } else {
                if (character == '.' || character == '!' || character == '?') {
                    startOfSentence = true;
                }
                index++;
            }
        }
        return errors;
    }
}
