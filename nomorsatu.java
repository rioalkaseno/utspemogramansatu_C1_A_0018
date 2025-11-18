import java.util.Scanner;

public class nomorsatu {
    public static void main(String[] args) {
        Scanner ns = new Scanner (System.in);

        double gajiPokok, tTransport,tMakan;
        double bKes, gajiPokoksisa, gajiBersih;
        
        
        System.out.println("Program Penghitung Gaji Bersih Karyawan");
        System.out.println();
        System.out.print("Masukan Gaji Pokok Karyawan: ");
        gajiPokok = ns.nextDouble();

        System.out.print("Masukan Tunjangan Transport Karyawan: ");
        tTransport = ns.nextDouble();

        System.out.print("Masukan Tunjangan Makan Karyawan: ");
        tMakan = ns.nextDouble();
        System.out.println();

//penghitungan biaya kesehatan
        bKes=gajiPokok*0.10;
//penghitungan gaji pokok sisa
        gajiPokoksisa= gajiPokok - bKes;
//penghitungan gaji bersih
        gajiBersih= gajiPokoksisa+tTransport+tMakan;

        
        System.out.println("DETAIL PENGHITUNGAN GAJI");
        System.out.println();
        System.out.println("Gaji Pokok: Rp " + gajiPokok);
        System.out.println("Biaya Kesehatan Karyawan (10% Gaji Pokok): Rp " + bKes);
        System.out.println("Gaji Pokok Sisa: Rp "+ gajiPokoksisa);
        System.out.println();
        System.out.println("Tunjangan Transport: Rp " + tTransport);
        System.out.println("TUnjangan Makan: Rp " + tMakan);
        System.out.println();
        System.out.println("Total Gaji Bersih Karyawan: Rp " + gajiBersih);

    }
}
