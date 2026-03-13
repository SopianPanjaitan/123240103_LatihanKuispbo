import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int menu;

        String rekap = "";

        do {

            System.out.println("\n=== SISTEM KASIR KEDAI KOPI - KopiKita ===");
            System.out.println("1. Tambah Pesanan");
            System.out.println("2. Keluar");
            System.out.print("Pilih menu : ");
            menu = input.nextInt();
            input.nextLine();

            if (menu == 1) {

                try {

                    System.out.println("\n--- Data Pelanggan ---");

                    System.out.print("Nama : ");
                    String nama = input.nextLine();

                    System.out.print("Nomor Meja : ");
                    String nomorMeja = input.nextLine();
 
                    if (!nomorMeja.matches("[0-9]+")) {
                        System.out.println("[ERROR] Nomor meja hanya boleh berisi angka!");
                        continue;
                    }

                    pelanggan pelanggan = new pelanggan(nama, nomorMeja);
                    System.out.println("\n--- Data Pesanan ---");

                    System.out.print("Harga Dasar : ");
                    double hargaDasar = input.nextDouble();

                    System.out.print("Jenis Kopi (1. Regular / 2. Spesial): ");
                    int jenis = input.nextInt();

                    PesananKopi pesanan;

                    if (jenis == 1) {
                        pesanan = new KopiRegular(hargaDasar);
                    } else {
                        pesanan = new KopiSpesial(hargaDasar);
                    }

                    String refillInfo;

                    if (pesanan instanceof Refill) {
                        refillInfo = "Gratis Refill Sekali KopiKita";
                    } else {
                        refillInfo = "-";
                    }

                    rekap += "Pelanggan : " + pelanggan.getNama() + "\n";
                    rekap += "Pesanan   : " + pesanan.getNamaKopi() + "\n";
                    rekap += "Total     : Rp " + pesanan.hitungTotalHarga() + "\n";
                    rekap += "Refill    : " + refillInfo + "\n";
                    rekap += "---------------------------\n";

                    System.out.println("[OK] Pesanan berhasil ditambahkan!");
                    
                } catch (DataPesananTidakValidException e) {
                    System.out.println("[ERROR] " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("[ERROR] Input tidak valid!");
                    input.nextLine();
                }
            }
        } while (menu != 2);
        System.out.println("\n======= REKAP PESANAN =======");
        if (rekap.equals("")) {
            System.out.println("Belum ada pesanan.");
        } else {
            System.out.println(rekap);
        }
        System.out.println("=============================");
    }
}