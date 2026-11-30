package h9_dictionary;

import java.util.List;

public abstract class Index {

    public abstract void add(String word, String translation);

    public abstract List<String> find(String word);
}
