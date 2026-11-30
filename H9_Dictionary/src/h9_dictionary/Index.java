package h9_dictionary;

import java.util.List;

interface Index {

    void add(String word, String translation);

    List<String> find(String word);
}
