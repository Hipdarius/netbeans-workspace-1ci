public class Printer {
    private OrderQueue.Order active;
    private int elapsed;
    public void tick(OrderQueue queue) {
        // TODO: if busy, advance one second; finish at duration; if idle, assign head and reset elapsed
        // A newly assigned job starts at 0 seconds. A completed job can be replaced in the same tick.
    }
    public String status(){return active==null?"Idle":active.name()+" "+elapsed+"/"+active.seconds();}
}
