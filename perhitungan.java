import java.util.Scanner;

public class perhitungan {
    public static void main(String[] args) {
        double totalbeli, diskon, hargabarang, bayar, totalbayar;

        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan harga pembelian: ");
        totalbeli = input.nextDouble();

        if (totalbeli >= 300000) {
            diskon = (20 / 100.0) * totalbeli;
        } else if (totalbeli >= 200000) {
            diskon = (15 / 100.0) * totalbeli;
        } else if (totalbeli >= 100000) {
            diskon = (10 / 100.0) * totalbeli;
        } else {
            System.out.println("tidak dapat diskon");
            diskon = 0;
        }

        totalbayar = totalbeli - diskon;
        System.out.println("Total bayar setelah diskon: " + totalbayar);
        System.out.println("diskon yang di dapatkan: " + (diskon / totalbeli * 100) + "%");
        System.out.println("Diskon yang diberikan: " + diskon);
    }
}
