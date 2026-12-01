package h8_spellchecker;

import java.io.IOException;
import java.util.ArrayList;

public class ArrayListSpellChecker extends SpellChecker {
    public ArrayListSpellChecker() throws IOException {
        super(new ArrayList<>());
    }
}
