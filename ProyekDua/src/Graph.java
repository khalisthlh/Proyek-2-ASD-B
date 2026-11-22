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

    private int outDegree(int v){
        int count = 0;
        Node n = node[v];
        while (n != null){
            count++;
            n = n.getNext();
        }
        return count;
    }

    private int inDegree(int v){
        int count = 0;
        for (int i = 0; i < jumlahNode; i++){
            Node n = node[i];
            while (n != null){
                if (n.getDt() == v)
                    count++;
                n = n.getNext();
            }
        }
        return count;
    }

    private int jumlahTetangga(int v){
        boolean[] tetangga = new boolean[jumlahNode];
        Node n = node[v];
        while (n != null){
            tetangga[n.getDt()] = true;
            n = n.getNext();
        }
        for (int i = 0; i < jumlahNode; i++){
            Node m = node[i];
            while (m != null){
                if (m.getDt() == v)
                    tetangga[i] = true;
                m = m.getNext();
            }
        }
        tetangga[v] = false;
        int count = 0;
        for (int i = 0; i < jumlahNode; i++) if (tetangga[i]) count++;
        return count;
    }
}