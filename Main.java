package presentasi_pbo_3;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Restoran r1 = new Restoran();
        r1.setNama("Grill Me");
        r1.setAlamat("Jl. Merdeka No. 10");
        r1.setKontak("08100000000");

        Restoran r2 = new Restoran();
        r2.setNama("Sumo Smokes");
        r2.setAlamat("Siam No. 22");
        r2.setKontak("08200000000");

        System.out.println("=== SISTEM RESERVASI RESTORAN ===");
        System.out.println("1. " + r1.getNama());
        System.out.println("2. " + r2.getNama());
        System.out.print("Pilih restoran (1/2): ");
        int pilih = input.nextInt();
        input.nextLine();

        Restoran restoranDipilih = (pilih == 1) ? r1 : r2;
        Reservasi reservasi = new Reservasi();
        reservasi.setRestoranId(restoranDipilih.getNama());

        System.out.println("\nKamu memilih: " + restoranDipilih.getNama());

        System.out.print("Masukkan tanggal (YYYY-MM-DD): ");
        reservasi.setTanggal(input.nextLine());

        System.out.print("Masukkan waktu (HH:MM): ");
        reservasi.setWaktu(input.nextLine());

        System.out.print("Jumlah orang: ");
        reservasi.setJumlahOrang(input.nextInt());

        System.out.println("\n=== DETAIL RESERVASI ===");
        System.out.println("Restoran : " + reservasi.getRestoranId());
        System.out.println("Tanggal  : " + reservasi.getTanggal());
        System.out.println("Waktu    : " + reservasi.getWaktu());
        System.out.println("Jumlah   : " + reservasi.getJumlahOrang());
        System.out.println("\nReservasi berhasil dibuat!");
    }
}
