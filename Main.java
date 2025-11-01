import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Menu m1 = new Menu("Nasi Goreng", 25000, "Makanan");
        Menu m2 = new Menu("Ayam Bakar", 30000, "Makanan");
        Menu m3 = new Menu("Sate Ayam", 28000, "Makanan");
        Menu m4 = new Menu("Mie Ayam", 20000, "Makanan");
        Menu m5 = new Menu("Es Teh", 8000, "Minuman");
        Menu m6 = new Menu("Jus Jeruk", 12000, "Minuman");
        Menu m7 = new Menu("Kopi Hitam", 10000, "Minuman");
        Menu m8 = new Menu("Soda Gembira", 15000, "Minuman");

        System.out.println("=========================================");
        System.out.println("         SELAMAT DATANG DI RESTORAN      ");
        System.out.println("=========================================");
        System.out.println("Daftar Menu Makanan:");
        System.out.printf("  %-20s Rp %,10.0f\n", m1.nama, m1.harga);
        System.out.printf("  %-20s Rp %,10.0f\n", m2.nama, m2.harga);
        System.out.printf("  %-20s Rp %,10.0f\n", m3.nama, m3.harga);
        System.out.printf("  %-20s Rp %,10.0f\n", m4.nama, m4.harga);

        System.out.println("\nDaftar Menu Minuman:");
        System.out.printf("  %-20s Rp %,10.0f\n", m5.nama, m5.harga);
        System.out.printf("  %-20s Rp %,10.0f\n", m6.nama, m6.harga);
        System.out.printf("  %-20s Rp %,10.0f\n", m7.nama, m7.harga);
        System.out.printf("  %-20s Rp %,10.0f\n", m8.nama, m8.harga);

        System.out.println("\n-----------------------------------------");
        System.out.println("Silakan masukkan pesanan Anda (maks 4 menu)");
        System.out.println("-----------------------------------------");

        double totalHarga = 0;
        String pesanan1, pesanan2, pesanan3, pesanan4;
        int qty1 = 0, qty2 = 0, qty3 = 0, qty4 = 0;

        System.out.print("Pesanan 1 (nama menu): ");
        pesanan1 = input.nextLine();
        System.out.print("Jumlah: ");
        qty1 = Integer.parseInt(input.nextLine());

        System.out.print("Pesanan 2 (nama menu, atau kosong): ");
        pesanan2 = input.nextLine();
        System.out.print("Jumlah: ");
        String tmp2 = input.nextLine();
        if (!tmp2.equals("")) qty2 = Integer.parseInt(tmp2);

        System.out.print("Pesanan 3 (nama menu, atau kosong): ");
        pesanan3 = input.nextLine();
        System.out.print("Jumlah: ");
        String tmp3 = input.nextLine();
        if (!tmp3.equals("")) qty3 = Integer.parseInt(tmp3);

        System.out.print("Pesanan 4 (nama menu, atau kosong): ");
        pesanan4 = input.nextLine();
        System.out.print("Jumlah: ");
        String tmp4 = input.nextLine();
        if (!tmp4.equals("")) qty4 = Integer.parseInt(tmp4);

        totalHarga += hitungTotal(pesanan1, qty1, m1, m2, m3, m4, m5, m6, m7, m8);
        totalHarga += hitungTotal(pesanan2, qty2, m1, m2, m3, m4, m5, m6, m7, m8);
        totalHarga += hitungTotal(pesanan3, qty3, m1, m2, m3, m4, m5, m6, m7, m8);
        totalHarga += hitungTotal(pesanan4, qty4, m1, m2, m3, m4, m5, m6, m7, m8);

        double pajak = totalHarga * 0.10;
        double biayaLayanan = 20000;
        double totalSetelahPajak = totalHarga + pajak + biayaLayanan;
        double diskon = 0;
        boolean promoMinuman = false;

        if (totalHarga > 100000) {
            diskon = totalSetelahPajak * 0.10;
        }
        if (totalHarga > 50000) {
            promoMinuman = true;
        } else {
            diskon = 0;
        }

        double totalAkhir = totalSetelahPajak - diskon;

        LocalDateTime waktuSekarang = LocalDateTime.now();
        DateTimeFormatter formatWaktu = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String tanggalTransaksi = waktuSekarang.format(formatWaktu);

        System.out.println("\n\n=========================================");
        System.out.println("             STRUK PEMBAYARAN            ");
        System.out.println("=========================================");
        System.out.println("Nama  : Ananda Purnomo");
        System.out.println("NIM   : 123456789");
        System.out.println("Tanggal Transaksi : " + tanggalTransaksi);
        System.out.println("=========================================");
        System.out.printf("%-20s %5s %15s\n", "Item", "Qty", "Total (Rp)");
        System.out.println("-----------------------------------------");

        tampilkanItem(pesanan1, qty1, m1, m2, m3, m4, m5, m6, m7, m8);
        tampilkanItem(pesanan2, qty2, m1, m2, m3, m4, m5, m6, m7, m8);
        tampilkanItem(pesanan3, qty3, m1, m2, m3, m4, m5, m6, m7, m8);
        tampilkanItem(pesanan4, qty4, m1, m2, m3, m4, m5, m6, m7, m8);

        System.out.println("-----------------------------------------");
        System.out.printf("%-25s %,15.0f\n", "Subtotal", totalHarga);
        System.out.printf("%-25s %,15.0f\n", "Pajak (10%)", pajak);
        System.out.printf("%-25s %,15.0f\n", "Biaya Layanan", biayaLayanan);

        if (diskon > 0) {
            System.out.printf("%-25s -%,15.0f\n", "Diskon 10%", diskon);
        }
        if (promoMinuman) {
            System.out.printf("%-25s %15s\n", "Promo", "Beli 1 Gratis 1 (Minuman)");
        }

        System.out.println("-----------------------------------------");
        System.out.printf("%-25s %,15.0f\n", "TOTAL BAYAR", totalAkhir);
        System.out.println("=========================================");
        System.out.println("Terima kasih telah berkunjung");
        System.out.println("=========================================");
    }

    static double hitungTotal(String nama, int qty, Menu m1, Menu m2, Menu m3, Menu m4, Menu m5, Menu m6, Menu m7, Menu m8) {
        if (nama == null || nama.equals("")) return 0;
        double harga = 0;

        if (nama.equalsIgnoreCase(m1.nama)) harga = m1.harga;
        else if (nama.equalsIgnoreCase(m2.nama)) harga = m2.harga;
        else if (nama.equalsIgnoreCase(m3.nama)) harga = m3.harga;
        else if (nama.equalsIgnoreCase(m4.nama)) harga = m4.harga;
        else if (nama.equalsIgnoreCase(m5.nama)) harga = m5.harga;
        else if (nama.equalsIgnoreCase(m6.nama)) harga = m6.harga;
        else if (nama.equalsIgnoreCase(m7.nama)) harga = m7.harga;
        else if (nama.equalsIgnoreCase(m8.nama)) harga = m8.harga;

        return harga * qty;
    }

    static void tampilkanItem(String nama, int qty, Menu m1, Menu m2, Menu m3, Menu m4, Menu m5, Menu m6, Menu m7, Menu m8) {
        if (nama == null || nama.equals("") || qty == 0) return;
        double harga = 0;

        if (nama.equalsIgnoreCase(m1.nama)) harga = m1.harga;
        else if (nama.equalsIgnoreCase(m2.nama)) harga = m2.harga;
        else if (nama.equalsIgnoreCase(m3.nama)) harga = m3.harga;
        else if (nama.equalsIgnoreCase(m4.nama)) harga = m4.harga;
        else if (nama.equalsIgnoreCase(m5.nama)) harga = m5.harga;
        else if (nama.equalsIgnoreCase(m6.nama)) harga = m6.harga;
        else if (nama.equalsIgnoreCase(m7.nama)) harga = m7.harga;
        else if (nama.equalsIgnoreCase(m8.nama)) harga = m8.harga;

        double totalItem = harga * qty;
        System.out.printf("%-20s %5d %,15.0f\n", nama, qty, totalItem);
    }
}
