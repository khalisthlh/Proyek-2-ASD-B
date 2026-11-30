import java.io.IOException;
import java.util.Scanner;

/**
 * Titik masuk utama program rekomendasi mata kuliah.
 * Menerima input berkas mahasiswa, memanggil InputOutput dan Rekomendasi,
 * lalu mencetak daftar MK yang bisa diambil dan belum bisa diambil.
 */
public class Main {
    private static final String FILE_MATKUL = "data/matakuliah.csv";
    private static final String FILE_PRASYARAT = "data/prasyarat.csv";

    public static void main(String[] args) {
        String pathMahasiswa;
        if (args.length > 0 && !args[0].trim().isEmpty()) {
            pathMahasiswa = args[0].trim();
        } else {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Masukkan nama/path file mahasiswa (contoh: mhs_01.txt): ");
            pathMahasiswa = scanner.nextLine().trim();
            if (pathMahasiswa.isEmpty()) {
                pathMahasiswa = "mhs_01.txt";
            }
            scanner.close();
        }

        InputOutput io = new InputOutput();
        try {
            io.bacaSemua(FILE_MATKUL, FILE_PRASYARAT, pathMahasiswa);
        } catch (IOException e) {
            System.out.println("Gagal membaca berkas: " + e.getMessage());
            return;
        }

        DaftarMatkul daftar = io.getDaftarMatkul();
        Graph graph = io.getGraph();
        Mahasiswa mhs = io.getMahasiswa();
        Rekomendasi rekomendasi = new Rekomendasi(graph, daftar, mhs);

        tampilkanHasil(daftar, mhs, rekomendasi);
    }

    /**
     * Mengevaluasi seluruh MK menggunakan Rekomendasi dan mencetak output ke konsol.
     */
    private static void tampilkanHasil(DaftarMatkul daftar, Mahasiswa mhs, Rekomendasi rekomendasi) {
        int n = daftar.getJumlah();
        int[] bisaDiambil = new int[n];
        int jumlahBisa = 0;

        int[] belumBisa = new int[n];
        int[][] daftarPenghalang = new int[n][];
        int jumlahBelumBisa = 0;

        for (int i = 0; i < n; i++) {
            // Lewati MK yang sudah lulus atau tidak dibuka pada semester berikutnya
            if (mhs.isLulus(i) || !rekomendasi.ditawarkan(i)) {
                continue;
            }

            int[] penghalang = rekomendasi.prasyaratBelumLulus(i);
            if (penghalang.length == 0) {
                bisaDiambil[jumlahBisa++] = i;
            } else {
                belumBisa[jumlahBelumBisa] = i;
                daftarPenghalang[jumlahBelumBisa] = penghalang;
                jumlahBelumBisa++;
            }
        }

        System.out.println("\nDaftar MK yang bisa diambil:");
        if (jumlahBisa == 0) {
            System.out.println("- Tidak ada");
        } else {
            for (int i = 0; i < jumlahBisa; i++) {
                Matkul mk = daftar.getMatkul(bisaDiambil[i]);
                System.out.println((i + 1) + ". " + mk.getKode());
                System.out.println(mk.getNama());
                System.out.println(mk.getSks() + " SKS");
            }
        }

        System.out.println("\nDaftar MK yang belum bisa diambil semester depan:");
        if (jumlahBelumBisa == 0) {
            System.out.println("- Tidak ada");
        } else {
            for (int i = 0; i < jumlahBelumBisa; i++) {
                Matkul mk = daftar.getMatkul(belumBisa[i]);
                int[] penghalang = daftarPenghalang[i];

                System.out.print(mk.getKode() + ": belum lulus ");
                for (int j = 0; j < penghalang.length; j++) {
                    System.out.print(daftar.getMatkul(penghalang[j]).getKode());
                    if (j < penghalang.length - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println();
            }
        }
    }
}
