/**
 * Logika rekomendasi MK untuk semester berikutnya.
 * Sebuah MK bisa diambil jika dibuka pada semester berikutnya dan semua
 * prasyaratnya sudah lulus. Aturan khusus: Skripsi hanya bisa diambil
 * setelah semua MK wajib lainnya lulus.
 * Class ini tidak menyimpan hasil, hanya menjawab pertanyaan per MK.
 */
public class Rekomendasi {
    private static final String KODE_SKRIPSI = "SKR"; // sesuai matakuliah.csv

    private Graph graph; // hubungan prasyarat (edge dari MK ke prasyaratnya)
    private DaftarMatkul daftar; // data MK dan pemetaan kode ke indeks
    private Mahasiswa mhs; // MK yang sudah lulus dan semester berikutnya
    private int iSkripsi; // indeks Skripsi, -1 jika kodenya tidak ditemukan

    /**
     * @param graph graph prasyarat
     * @param daftar daftar seluruh MK
     * @param mhs data mahasiswa yang dicek
     */
    public Rekomendasi(Graph graph, DaftarMatkul daftar, Mahasiswa mhs) {
        this.graph = graph;
        this.daftar = daftar;
        this.mhs = mhs;
        this.iSkripsi = daftar.cariIndeks(KODE_SKRIPSI);
    }

    /**
     * Mengecek apakah sebuah MK dibuka pada semester berikutnya.
     * Tidak memeriksa apakah MK sudah lulus; itu dicek oleh pemanggil.
     *
     * @param i indeks MK
     * @return true jika MK dibuka pada semester berikutnya
     */
    public boolean ditawarkan(int i) {
        return daftar.getMatkul(i).dibukaPada(mhs.isBerikutnyaGanjil());
    }

    /**
     * Mencari semua MK yang masih menghalangi pengambilan sebuah MK.
     * Untuk MK biasa, hasilnya prasyarat yang belum lulus beserta prasyarat
     * tidak langsungnya, diurutkan dari yang harus diambil lebih dulu.
     * Untuk Skripsi, hasilnya semua MK lain yang belum lulus.
     *
     * @param i indeks MK
     * @return array indeks MK penghalang; panjang 0 jika semua prasyarat lulus
     */
    public int[] prasyaratBelumLulus(int i) {
        int n = daftar.getJumlah();
        int[] hasil = new int[n];
        int[] count = {0}; // dibungkus array supaya bisa diubah saat rekursi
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

    // DFS ke prasyarat yang belum lulus. Berhenti di prasyarat yang sudah lulus.
    // Prasyarat dari prasyarat dicatat lebih dulu (post-order), lalu dirinya.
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