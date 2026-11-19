public class Graph {
    private Node[] node;
    private int jumlahNode;
    
    // method operasi
    public Graph(int n) {
        jNode = n;
        node = new Node[jNode];
    }
    
    public void addAdj(int head, int adj, int jarak){
        Node n = new Node(adj, jarak, node[head]);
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
        for (int i = 0; i < jNode; i++){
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
        boolean[] tetangga = new boolean[jNode];
        Node n = node[v];
        while (n != null){
            tetangga[n.getDt()] = true;
            n = n.getNext();
        }
        for (int i = 0; i < jNode; i++){
            Node m = node[i];
            while (m != null){
                if (m.getDt() == v)
                    tetangga[i] = true;
                m = m.getNext();
            }
        }
        tetangga[v] = false;
        int count = 0;
        for (int i = 0; i < jNode; i++) if (tetangga[i]) count++;
        return count;
    }
}