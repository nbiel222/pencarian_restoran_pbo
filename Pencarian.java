package presentasi_pbo_3;
import java.util.List;

public class Pencarian {
    private String kataKunci;
    private List<Restoran> daftarRestoran;

    public String getKataKunci() {
        return kataKunci;
    }

    public void setKataKunci(String kataKunci) {
        this.kataKunci = kataKunci;
    }

    public List<Restoran> getDaftarRestoran() {
        return daftarRestoran;
    }

    public void setDaftarRestoran(List<Restoran> daftarRestoran) {
        this.daftarRestoran = daftarRestoran;
    }

    public void masukkanKriteria(String kriteria) {
        this.kataKunci = kriteria;
    }

    public void filterRestoran(Filter filter) {}

    public void tampilkanHasil() {}
}

