package h8_spellchecker;

import java.util.ArrayList;

public abstract class SpellChecker {
    public abstract ArrayList<Error> analyseText(String text);
}
