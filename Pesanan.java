package presentasi_pbo_3;
import java.util.ArrayList;
import java.util.List;

public class Pesanan {
    private String pesananId;
    private String pelangganId;
    private String restoranId;
    private double totalHarga;

    private List<Menu> daftarMenu = new ArrayList<>();

        public String getPesananId() {
        return pesananId;
    }

    public void setPesananId(String pesananId) {
        this.pesananId = pesananId;
    }

    public String getPelangganId() {
        return pelangganId;
    }

    public void setPelangganId(String pelangganId) {
        this.pelangganId = pelangganId;
    }

    public String getRestoranId() {
        return restoranId;
    }

    public void setRestoranId(String restoranId) {
        this.restoranId = restoranId;
    }

    public double getTotalHarga() {
        return totalHarga;
    }

    public List<Menu> getDaftarMenu() {
        return daftarMenu;
    }


    public void konfirmasiPesanan() {}
}

