package presentasi_pbo_3;

public class Pelanggan {
    private String penggunaID;
    private String nama;
    private String email;
    private String nomorHP;
    private String password;
    private String lokasi;

    public String getPenggunaID() {
        return penggunaID;
    }

    public void setPenggunaID(String penggunaID) {
        this.penggunaID = penggunaID;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNomorHP() {
        return nomorHP;
    }

    public void setNomorHP(String nomorHP) {
        this.nomorHP = nomorHP;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getLokasi() {
        return lokasi;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public void mencariRestoran() {}

    public void memilihRestoran() {}

    public void membuatReservasi() {}

    public void membuatPesanan() {}

    public void melihatPeta() {}
}
