public class Chain {
    private static class Node {
        int data; Node next;
        Node(int data) { this.data=data; }
    }
    private Node root,last;
    private int size;
    public int size() { return size; }
    public void add(int x) { /* TODO: append in O(1) */ }
    public void insert(int index,int x) { /* TODO: preserve head and tail */ }
    public int remove(int index) { /* TODO: return removed data */ return -1; }
    public void reverse() { /* TODO: reverse links */ }
    public void clear() { /* TODO */ }
    public void sort() { /* TODO: selection sort by swapping data */ }
    public void addOrdered(int x) { /* TODO: one forward walk, preserve duplicates */ }
    public int binarySearch(int x) { /* TODO: first equal index on a sorted chain */ return -1; }
    public String toString() {
        StringBuilder text=new StringBuilder();
        for(Node p=root;p!=null;p=p.next) { if(text.length()>0) text.append(","); text.append(p.data); }
        return text.toString();
    }
}
