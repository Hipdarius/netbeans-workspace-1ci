package h8_spellchecker;

import java.io.IOException;
import java.util.TreeSet;

public class TreeSetSpellChecker extends SpellChecker {
    public TreeSetSpellChecker() throws IOException {
        super(new TreeSet<>());
    }
}
