/**
 * Menyimpan data mahasiswa yang dibutuhkan untuk rekomendasi:
 * MK yang sudah lulus dan jenis semester berikutnya (ganjil/genap).
 */
public class Mahasiswa {
    private boolean[] lulus;         // lulus[i] = true jika MK ke-i sudah lulus
    private boolean berikutnyaGanjil; // true jika semester berikutnya ganjil

    /**
     * Membuat data mahasiswa baru, awalnya belum ada MK yang lulus.
     *
     * @param jumlahMk jumlah seluruh MK (ukuran array lulus)
     */
    public Mahasiswa(int jumlahMk) {
        lulus = new boolean[jumlahMk];
    }

    /**
     * Menandai sebuah MK sebagai sudah lulus.
     *
     * @param iMk indeks MK
     */
    public void setLulus(int iMk) { lulus[iMk] = true; }

    /**
     * @param iMk indeks MK
     * @return true jika MK tersebut sudah lulus
     */
    public boolean isLulus(int iMk) { return lulus[iMk]; }

    /** @param ganjil true jika semester berikutnya ganjil, false jika genap */
    public void setBerikutnyaGanjil(boolean ganjil) { berikutnyaGanjil = ganjil; }

    /** @return true jika semester berikutnya ganjil, false jika genap */
    public boolean isBerikutnyaGanjil() { return berikutnyaGanjil; }
}