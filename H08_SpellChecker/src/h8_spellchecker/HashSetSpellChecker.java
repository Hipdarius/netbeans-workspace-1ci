package h8_spellchecker;

import java.io.IOException;
import java.util.HashSet;

public class HashSetSpellChecker extends SpellChecker {
    public HashSetSpellChecker() throws IOException {
        super(new HashSet<>());
    }
}
