/**
 * Node pada linked list adjacency list.
 * Satu Node mewakili satu prasyarat dari sebuah MK.
 */
public class Node {
    private int indeksMk;  // indeks MK prasyarat
    private Node next;     // node berikutnya pada list

    /**
     * @param iMk indeks MK yang disimpan
     * @param n   node berikutnya, atau null jika terakhir
     */
    public Node(int iMk, Node n) {
        indeksMk = iMk;
        next = n;
    }

    /** @return indeks MK yang disimpan pada node ini */
    public int getIndeksMk() { return indeksMk; }

    /** @return node berikutnya, atau null jika merupakan node terakhir */
    public Node getNext() { return next; }
}