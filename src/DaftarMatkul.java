package ASD.CaseBase;

public class DaftarMatkul {
    private Matkul[] daftar;
    private int jumlah;

    public DaftarMatkul() {
        daftar = new Matkul[10];
        jumlah = 0;
    }

    // Menambahkan mata kuliah ke dalam daftar
    public void tambah(Matkul mk) {
        if (jumlah == daftar.length) {
            Matkul[] baru = new Matkul[daftar.length * 2];

            for (int i = 0; i < jumlah; i++) {
                baru[i] = daftar[i];
            }

            daftar = baru;
        }

        daftar[jumlah] = mk;
        jumlah++;
    }

    // Mengembalikan jumlah mata kuliah
    public int getJumlah() {
        return jumlah;
    }

    // Mengambil mata kuliah berdasarkan indeks
    public Matkul getMatkul(int indeks) {
        if (indeks < 0 || indeks >= jumlah) {
            throw new IndexOutOfBoundsException(
                "Indeks mata kuliah tidak valid"
            );
        }

        return daftar[indeks];
    }

    // Mencari indeks mata kuliah berdasarkan kode
    public int cariIndeks(String kode) {
        for (int i = 0; i < jumlah; i++) {
            if (daftar[i].getKode().equalsIgnoreCase(kode)) {
                return i;
            }
        }

        return -1;
    }
}

