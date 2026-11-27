public class Mahasiswa {
    private boolean[] lulus;
    private boolean berikutnyaGanjil;

    public Mahasiswa(int jumlahMk) {
        lulus = new boolean[jumlahMk];
    }

    public void setLulus(int iMk) { lulus[iMk] = true; }
    public boolean isLulus(int iMk) { return lulus[iMk]; }

    public void setBerikutnyaGanjil(boolean ganjil) { berikutnyaGanjil = ganjil; }
    public boolean isBerikutnyaGanjil() { return berikutnyaGanjil; }
}