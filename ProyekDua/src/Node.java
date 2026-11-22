public class Node {
    private int indeksMk;
    private Node next;
    
    public Node (int iMk, Node n) {
        indeksMk = iMk;
        next = n;
    }
    
    public int getindeksMK() { return indeksMk; }
    public Node getNext() { return next; }
}