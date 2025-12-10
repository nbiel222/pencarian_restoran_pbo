package presentasi_pbo_3;
import java.util.List;

public class Restoran {
    private String nama;
    private String alamat;
    private String kontak;
    private float penilaian;
    private String jamOperasional;
    private double latitude;
    private double longitude;

    private List<Menu> menu;

        public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getKontak() {
        return kontak;
    }

    public void setKontak(String kontak) {
        this.kontak = kontak;
    }

    public float getPenilaian() {
        return penilaian;
    }

    public void setPenilaian(float penilaian) {
        this.penilaian = penilaian;
    }

    public String getJamOperasional() {
        return jamOperasional;
    }

    public void setJamOperasional(String jamOperasional) {
        this.jamOperasional = jamOperasional;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public void setMenu(List<Menu> menu) {
        this.menu = menu;
    }
    public List<Menu> getMenu() {
        return menu;
    }

    public void tampilRestoran() {}
    public void cariRestoran() {}
    public void tampilInformasiDetail() {}
}

