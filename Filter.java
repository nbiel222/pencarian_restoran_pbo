package presentasi_pbo_3;

public class Filter {
    private String kategori;
    private double jangkauanHarga;
    private float penilaianMinimum;
    private float jarakMaksimal;

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public double getJangkauanHarga() {
        return jangkauanHarga;
    }

    public void setJangkauanHarga(double jangkauanHarga) {
        this.jangkauanHarga = jangkauanHarga;
    }

    public float getPenilaianMinimum() {
        return penilaianMinimum;
    }

    public void setPenilaianMinimum(float penilaianMinimum) {
        this.penilaianMinimum = penilaianMinimum;
    }

    public float getJarakMaksimal() {
        return jarakMaksimal;
    }

    public void setJarakMaksimal(float jarakMaksimal) {
        this.jarakMaksimal = jarakMaksimal;
    }

    public void terapkanFilter() {}
}

