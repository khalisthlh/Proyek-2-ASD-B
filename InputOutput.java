import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/**
 * Membaca berkas matakuliah.csv, prasyarat.csv, dan mhs_xx.txt,
 * lalu mengisikan datanya ke dalam DaftarMatkul, Graph, dan Mahasiswa.
 */
public class InputOutput {
    private DaftarMatkul daftarMatkul;
    private Graph graph;
    private Mahasiswa mahasiswa;

    /**
     * Membaca seluruh berkas input dan membangun objek DaftarMatkul, Graph, serta Mahasiswa.
     *
     * @param pathMatkul    path berkas matakuliah.csv
     * @param pathPrasyarat path berkas prasyarat.csv
     * @param pathMahasiswa path berkas data mahasiswa (mhs_xx.txt)
     * @throws IOException jika salah satu berkas tidak ditemukan atau gagal dibaca
     */
    public void bacaSemua(String pathMatkul, String pathPrasyarat, String pathMahasiswa) throws IOException {
        bacaMatakuliah(pathMatkul);
        int jumlahMk = daftarMatkul.getJumlah();
        graph = new Graph(jumlahMk);
        mahasiswa = new Mahasiswa(jumlahMk);
        bacaPrasyarat(pathPrasyarat);
        bacaMahasiswa(pathMahasiswa);
    }

    /**
     * Membaca berkas matakuliah.csv dan mengisi DaftarMatkul.
     * Format kolom: kode_mk, nama_mk, sks, semester, ganjil/genap.
     *
     * @param path path berkas matakuliah.csv
     * @throws IOException jika berkas gagal dibaca
     */
    public void bacaMatakuliah(String path) throws IOException {
        daftarMatkul = new DaftarMatkul();
        File file = cariBerkas(path);

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String baris;
            boolean barisPertama = true;

            while ((baris = br.readLine()) != null) {
                baris = baris.trim();
                if (baris.isEmpty()) {
                    continue;
                }

                String pemisah = baris.contains(";") ? ";" : ",";
                String[] kolom = baris.split(pemisah);
                if (kolom.length < 5) {
                    continue;
                }

                // Lewati baris header jika kolom SKS bukan bilangan bulat
                if (barisPertama) {
                    barisPertama = false;
                    if (!isAngka(kolom[2].trim())) {
                        continue;
                    }
                }

                String kode = kolom[0].trim();
                String nama = kolom[1].trim();
                int sks = Integer.parseInt(kolom[2].trim());
                int semester = isAngka(kolom[3].trim()) ? Integer.parseInt(kolom[3].trim()) : 0;
                boolean ganjil = kolom[4].trim().equalsIgnoreCase("ganjil");

                daftarMatkul.tambah(new Matkul(kode, nama, sks, semester, ganjil));
            }
        }
    }

    /**
     * Membaca berkas prasyarat.csv dan menambahkan directed edge ke dalam Graph.
     * Format kolom: mk_tujuan, mk_prasyarat.
     *
     * @param path path berkas prasyarat.csv
     * @throws IOException jika berkas gagal dibaca
     */
    public void bacaPrasyarat(String path) throws IOException {
        File file = cariBerkas(path);

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String baris;
            boolean barisPertama = true;

            while ((baris = br.readLine()) != null) {
                baris = baris.trim();
                if (baris.isEmpty()) {
                    continue;
                }

                String pemisah = baris.contains(";") ? ";" : ",";
                String[] kolom = baris.split(pemisah);
                if (kolom.length < 2) {
                    continue;
                }

                String mkTujuan = kolom[0].trim();
                if (barisPertama) {
                    barisPertama = false;
                    if (cariIndeksMk(mkTujuan) == -1) {
                        continue;
                    }
                }

                int idxMk = cariIndeksMk(mkTujuan);
                if (idxMk == -1) {
                    continue;
                }

                for (int i = 1; i < kolom.length; i++) {
                    String prasyarat = kolom[i].trim();
                    if (prasyarat.isEmpty() || prasyarat.equals("-")) {
                        continue;
                    }
                    int idxPrasyarat = cariIndeksMk(prasyarat);
                    if (idxPrasyarat != -1) {
                        graph.addAdj(idxMk, idxPrasyarat);
                    }
                }
            }
        }
    }

    /**
     * Membaca berkas mhs_xx.txt untuk mengisi jenis semester berikutnya
     * serta menandai MK yang sudah lulus pada objek Mahasiswa.
     *
     * @param path path berkas data mahasiswa
     * @throws IOException jika berkas gagal dibaca
     */
    public void bacaMahasiswa(String path) throws IOException {
        File file = cariBerkas(path);

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String baris;

            while ((baris = br.readLine()) != null) {
                baris = baris.trim();
                if (baris.isEmpty() || !baris.contains("=")) {
                    continue;
                }

                String[] bagian = baris.split("=", 2);
                String kunci = bagian[0].trim();
                String nilai = bagian[1].trim();

                if (kunci.equalsIgnoreCase("semester_berikutnya")) {
                    mahasiswa.setBerikutnyaGanjil(nilai.equalsIgnoreCase("ganjil"));
                } else if (kunci.equalsIgnoreCase("lulus") && !nilai.isEmpty()) {
                    String[] daftarKode = nilai.split(",");
                    for (int i = 0; i < daftarKode.length; i++) {
                        int idxMk = cariIndeksMk(daftarKode[i].trim());
                        if (idxMk != -1) {
                            mahasiswa.setLulus(idxMk);
                        }
                    }
                }
            }
        }
    }

    /**
     * Mencari indeks MK berdasarkan kode (via DaftarMatkul.cariIndeks)
     * maupun nama MK sebagai cadangan.
     */
    private int cariIndeksMk(String kataKunci) {
        int idx = daftarMatkul.cariIndeks(kataKunci);
        if (idx != -1) {
            return idx;
        }
        for (int i = 0; i < daftarMatkul.getJumlah(); i++) {
            if (daftarMatkul.getMatkul(i).getNama().equalsIgnoreCase(kataKunci)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Menyesuaikan lokasi berkas baik program dijalankan dari root repo maupun dari src/.
     */
    private File cariBerkas(String path) {
        File f = new File(path);
        if (f.exists()) {
            return f;
        }
        File fData = new File("data" + File.separator + path);
        if (fData.exists()) {
            return fData;
        }
        File fParent = new File(".." + File.separator + path);
        if (fParent.exists()) {
            return fParent;
        }
        File fParentData = new File(".." + File.separator + "data" + File.separator + path);
        if (fParentData.exists()) {
            return fParentData;
        }
        return f;
    }

    private boolean isAngka(String teks) {
        if (teks == null || teks.isEmpty()) {
            return false;
        }
        for (int i = 0; i < teks.length(); i++) {
            if (!Character.isDigit(teks.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /** @return objek DaftarMatkul hasil pembacaan berkas */
    public DaftarMatkul getDaftarMatkul() {
        return daftarMatkul;
    }

    /** @return objek Graph hasil pembacaan berkas prasyarat */
    public Graph getGraph() {
        return graph;
    }

    /** @return objek Mahasiswa hasil pembacaan berkas mahasiswa */
    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }
}
