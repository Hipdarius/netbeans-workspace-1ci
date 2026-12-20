public class OrderQueue {
    public record Order(String name,int seconds) { public Order { if(seconds<=0) throw new IllegalArgumentException(); } }
    private static class Node { Order data; Node next; Node(Order data){this.data=data;} }
    private Node root,last;
    public void push(Order order) { /* TODO: FIFO append */ }
    public Order pop() { /* TODO: remove head, null if empty */ return null; }
    public String toString(){StringBuilder s=new StringBuilder(); for(Node p=root;p!=null;p=p.next) s.append(p.data.name()).append(" "); return s.toString().trim();}
}
