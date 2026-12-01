package ASD.CaseBase;

public class Matkul {
    private String kode;
    private String nama;
    private int sks;
    private int semester;
    private boolean ganjil;

    public Matkul(String kode, String nama, int sks, int semester, boolean ganjil) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.ganjil = ganjil;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    public int getSemester() {
        return semester;
    }

    public boolean dibukaPada(boolean berikutnyaGanjil) {
        return ganjil == berikutnyaGanjil;
    }
}

