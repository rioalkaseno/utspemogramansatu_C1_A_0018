import java.util.Scanner;

public class nomordua {

    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);

        double gajiPokokBulan = 0;
        double tTransport = 0;
        double tMakan = 0;
        double bKes = 0;
        double gajiPokok = 0;
        double gajiBersih = 0;
        boolean gajibulanantersedia = false;

        int pilihan = 0;
        boolean keluar = false;

        while (!keluar) {
            System.out.println("APLIKASI PENGHITUNG GAJI KARYAWAN");
            System.out.println("1. Hitung Gaji Per Bulan");
            System.out.println("2. Hitung Gaji Per Tahun");
            System.out.println("3. Tampilkan Total Potongan Kesehatan Setahun");
            System.out.println("4. Keluar Program");

            System.out.print("Pilih menu (1-4): ");
            pilihan = ns.nextInt();
            System.out.println();

            switch (pilihan) {
                case 1:

                    System.out.println("PERHITUNGAN GAJI PER BULAN");

                    System.out.println();

                    System.out.print("Masukkan Gaji Pokok Karyawan (Rp): ");
                    gajiPokokBulan = ns.nextDouble();

                    System.out.print("Masukkan Tunjangan Transport (Rp): ");
                    tTransport = ns.nextDouble();

                    System.out.print("Masukkan Tunjangan Makan (Rp): ");
                    tMakan = ns.nextDouble();

                    System.out.println();

                    bKes = gajiPokokBulan * 0.10;
                    gajiPokok = gajiPokokBulan - bKes;
                    gajiBersih = gajiPokok + tTransport + tMakan;

                    gajibulanantersedia = true;

                    System.out.println("DETAIL PERHITUNGAN GAJI");

                    System.out.println("Gaji Pokok: Rp " + gajiPokokBulan);
                    System.out.println("Biaya Kesehatan (10%)     : Rp " + bKes);
                    System.out.println("Gaji Pokok Bersih: Rp " + gajiPokok);
                    System.out.println("Tunjangan Transport: Rp " + tTransport);
                    System.out.println("Tunjangan Makan: Rp " + tMakan);
                    System.out.println("TOTAL GAJI BERSIH/BULAN: Rp " + gajiBersih);

                    String klasifikasi;
                    if (gajiBersih < 5000000) {
                        klasifikasi = "Pendapatan Rendah";
                    } else if (gajiBersih >= 5000000 && gajiBersih <= 10000000) {
                        klasifikasi = "Pendapatan Sedang";
                    } else {
                        klasifikasi = "Pendapatan Besar";
                    }
                    System.out.println("Klasifikasi Pendapatan:" + klasifikasi);

                    break;

                case 2:

                    System.out.println("PERHITUNGAN GAJI PER TAHUN");
                    System.out.println();

                    if (!gajibulanantersedia) {
                        System.out.println("PERINGATAN: Data gaji bulanan belum tersedia!");
                        System.out.println("Silakan hitung gaji per bulan terlebih dahulu di menu 1.");
                    } else {
                        double gajibersihtahunan = gajiBersih * 12;

                        System.out.println("Gaji Bersih Per Bulan: Rp " + gajiBersih);
                        System.out.println("Jumlah Bulan: 12");
                        System.out.println("TOTAL GAJI BERSIH/TAHUN: Rp " + gajibersihtahunan);

                        String klasifikasi2;
                        if (gajibersihtahunan < 5000000) {
                            klasifikasi2 = "Pendapatan Rendah";
                        } else if (gajibersihtahunan >= 5000000 && gajibersihtahunan <= 10000000) {
                            klasifikasi2 = "Pendapatan Sedang";
                        } else {
                            klasifikasi2 = "Pendapatan Besar";
                        }
                        System.out.println("Klasifikasi Pendapatan: " + klasifikasi2);

                    }
                    break;

                case 3:

                    System.out.println("TOTAL POTONGAN KESEHATAN SETAHUN");
                    System.out.println();

                    if (!gajibulanantersedia) {
                        System.out.println("PERINGATAN: Data gaji bulanan belum tersedia!");
                        System.out.println("Silakan hitung gaji per bulan terlebih dahulu di menu 1.");
                    } else {
                        double totalpotonganbulan = bKes * 12;
                        System.out.println("Potongan Kesehatan/Bulan  : Rp " + bKes);
                        System.out.println("Jumlah Bulan: 12");
                        System.out.println("TOTAL POTONGAN/TAHUN: Rp " + totalpotonganbulan);

                    }
                    break;

                case 4:
                    System.out.println("Terima kasih telah menggunakan program ini. Sampai jumpa!");
                    keluar = true;
                    break;

                default:
                    System.out.println("PERINGATAN: Pilihan tidak valid! Silakan pilih menu 1-4.");
            }

            if (!keluar) {
                System.out.println();
                System.out.print("Tekan Enter untuk kembali ke menu utama...");
                ns.nextLine();
                ns.nextLine();
              
            }
        }

        ns.close();
    }
}
