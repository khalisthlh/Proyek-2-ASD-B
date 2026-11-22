public class Graph {
    private Node[] node;
    private int jumlahNode;
    
    // method operasi
    public Graph(int n) {
        jumlahNode = n;
        node = new Node[jumlahNode];
    }
    
    public void addAdj(int head, int adj){
        Node n = new Node(adj, node[head]);
        node[head] = n;
    }

    public Node getAdj(int v) {
        return node[v];
    }

    public int getJumlahNode() {
        return jumlahNode;
    }
}