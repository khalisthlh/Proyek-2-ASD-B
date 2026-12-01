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

    public void bacaSemua(String pathMatkul, String pathPrasyarat, String pathMahasiswa) throws IOException {
        bacaMatakuliah(pathMatkul);
        int jumlahMk = daftarMatkul.getJumlah();
        graph = new Graph(jumlahMk);
        mahasiswa = new Mahasiswa(jumlahMk);
        bacaPrasyarat(pathPrasyarat);
        bacaMahasiswa(pathMahasiswa);
    }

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

                String kodePrasyarat = kolom[0].trim();
                if (barisPertama) {
                    barisPertama = false;
                    if (cariIndeksMk(kodePrasyarat) == -1) {
                        continue;
                    }
                }

                int idxPrasyarat = cariIndeksMk(kodePrasyarat);
                if (idxPrasyarat == -1) {
                    continue;
                }

                for (int i = 1; i < kolom.length; i++) {
                    String kodeTujuan = kolom[i].trim();
                    if (kodeTujuan.isEmpty() || kodeTujuan.equals("-")) {
                        continue;
                    }
                    int idxTujuan = cariIndeksMk(kodeTujuan);
                    if (idxTujuan != -1 && !sudahAdaPrasyarat(idxTujuan, idxPrasyarat)) {
                        graph.addAdj(idxTujuan, idxPrasyarat);
                    }
                }
            }
        }
    }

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

    private boolean sudahAdaPrasyarat(int idxMk, int idxPrasyarat) {
        Node p = graph.getAdj(idxMk);
        while (p != null) {
            if (p.getIndeksMk() == idxPrasyarat) {
                return true;
            }
            p = p.getNext();
        }
        return false;
    }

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

    private File cariBerkas(String path) {
        File f = new File(path);
        if (f.exists()) {
            return f;
        }

        File fParent = new File(".." + File.separator + path);
        if (fParent.exists()) {
            return fParent;
        }

        String namaFile = f.getName();
        String[] kandidat = {
            namaFile,
            "data" + File.separator + namaFile,
            ".." + File.separator + namaFile,
            ".." + File.separator + "data" + File.separator + namaFile
        };

        for (int i = 0; i < kandidat.length; i++) {
            File cek = new File(kandidat[i]);
            if (cek.exists()) {
                return cek;
            }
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

    public DaftarMatkul getDaftarMatkul() {
        return daftarMatkul;
    }

    public Graph getGraph() {
        return graph;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }
}
