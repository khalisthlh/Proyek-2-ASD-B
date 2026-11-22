public class Node {
    private int data;
    private Node next;
    
    public Node (int dt, Node n) {
        data = dt;
        next = n;
    }
    
    public int getDt() { return data; }
    public Node getNext() { return next; }
}