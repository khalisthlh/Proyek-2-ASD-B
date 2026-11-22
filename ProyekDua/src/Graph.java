/**
 * Directed graph berbasis adjacency list untuk memodelkan prasyarat MK.
 * Setiap node adalah satu MK (diidentifikasi dengan indeks). Edge
 * menunjuk dari sebuah MK ke MK prasyaratnya, sehingga list pada
 * node[v] berisi semua prasyarat MK v.
 */
public class Graph {
    private Node[] node;     // head linked list prasyarat tiap MK
    private int jumlahNode;

    /**
     * Membuat graph kosong tanpa edge.
     *
     * @param n jumlah node (MK) pada graph
     */
    public Graph(int n) {
        jumlahNode = n;
        node = new Node[jumlahNode];
    }

    /**
     * Menambahkan prasyarat pada sebuah MK. Disisipkan di awal list.
     *
     * @param head indeks MK yang memiliki prasyarat
     * @param adj  indeks MK yang menjadi prasyarat
     */
    public void addAdj(int head, int adj) {
        Node n = new Node(adj, node[head]);
        node[head] = n;
    }

    /**
     * Mengambil list prasyarat sebuah MK.
     *
     * @param v indeks MK
     * @return node pertama list prasyarat, atau null jika tidak ada prasyarat
     */
    public Node getAdj(int v) {
        return node[v];
    }

    /** 
     * 
     * 
     * @return jumlah node (MK) pada graph 
     */
    public int getJumlahNode() {
        return jumlahNode;
    }
}