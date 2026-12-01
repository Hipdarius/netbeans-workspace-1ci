package h8_spellchecker;

public class Error {
    public String word;
    public int position;

    public Error(String word, int position) {
        this.word = word;
        this.position = position;
    }

    @Override
    public String toString() {
        return word + " (character index " + position + ")";
    }
}
