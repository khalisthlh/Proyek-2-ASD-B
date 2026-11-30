public class Rekomendasi {
    private static final String KODE_SKRIPSI = "SKR";

    private Graph graph;
    private DaftarMatkul daftar;
    private Mahasiswa mhs;
    private int iSkripsi;

    public Rekomendasi(Graph graph, DaftarMatkul daftar, Mahasiswa mhs) {
        this.graph = graph;
        this.daftar = daftar;
        this.mhs = mhs;
        this.iSkripsi = daftar.cariIndeks(KODE_SKRIPSI);
    }

    public boolean ditawarkan(int i) {
        return daftar.getMatkul(i).dibukaPada(mhs.isBerikutnyaGanjil());
    }

    public int[] prasyaratBelumLulus(int i) {
        int n = daftar.getJumlah();
        int[] hasil = new int[n];
        int[] count = {0};
        boolean[] dikunjungi = new boolean[n];
        dikunjungi[i] = true;

        if (i == iSkripsi) {
            for (int j = 0; j < n; j++)
                if (j != i && !mhs.isLulus(j)) hasil[count[0]++] = j;
        } else {
            telusuri(i, dikunjungi, hasil, count);
        }

        int[] out = new int[count[0]];
        for (int k = 0; k < count[0]; k++) out[k] = hasil[k];
        return out;
    }

    private void telusuri(int i, boolean[] dikunjungi, int[] hasil, int[] count) {
        Node p = graph.getAdj(i);
        while (p != null) {
            int pr = p.getIndeksMk();
            if (!mhs.isLulus(pr) && !dikunjungi[pr]) {
                dikunjungi[pr] = true;
                telusuri(pr, dikunjungi, hasil, count);
                hasil[count[0]++] = pr;
            }
            p = p.getNext();
        }
    }
}