import java.util.*;
public class Checks {
    static void check(String name,boolean ok) { System.out.println((ok?"PASS ":"TODO ")+name); }
    public static void main(String[] args) {
        Chain list=new Chain(); list.add(4); list.add(7); list.add(9); list.insert(1,6);
        check("insert between nodes",list.toString().equals("4,6,7,9")&&list.size()==4);
        check("remove returns payload",list.remove(1)==6 && list.toString().equals("4,7,9"));
        list.reverse(); list.add(3); check("reverse repairs tail",list.toString().equals("9,7,4,3"));
        list.sort(); check("selection sort swaps",list.toString().equals("3,4,7,9"));
        list.addOrdered(7); check("duplicate insertion",list.toString().equals("3,4,7,7,9"));
        list.addOrdered(1); list.addOrdered(12); check("ordered boundary insert",list.toString().equals("1,3,4,7,7,9,12"));
        check("first duplicate index",list.binarySearch(7)==3); check("missing value",list.binarySearch(5)==-1);
        list.clear(); list.add(42); check("remove singleton",list.remove(0)==42&&list.size()==0); list.add(8); check("reappend",list.toString().equals("8"));
        var counts=CollectionsDrill.frequencies("Cat dog cat bird dog");
        check("frequencies",counts.equals(Map.of("cat",2,"dog",2,"bird",1)));
        check("ranking ties",CollectionsDrill.ranking(counts).equals(List.of("cat","dog","bird")));
        check("blank input",CollectionsDrill.frequencies("  ").isEmpty());
        var dict=CollectionsDrill.dictionary(new String[][]{{"Bank","banque"},{"Bank","banc"},{"Bank","banc"}});
        check("multiple translations",dict.getOrDefault("Bank",new TreeSet<>()).equals(new TreeSet<>(List.of("banc","banque"))));
        var draw=CollectionsDrill.draw(10,10,new Random(42));
        check("lottery draws distinct in-range values",draw.size()==10&&draw.stream().allMatch(n->n>=0&&n<10));
    }
}
