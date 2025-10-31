package T4_PraktikumPBO;

import java.util.Scanner;

public class GajiKaryawan {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIK: ");
        String nik = input.nextLine();
        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();
        System.out.print("Masukkan Kode Golongan (1-4): ");
        int golongan = input.nextInt();
        System.out.print("Masukkan Status Pernikahan (Menikah / Belum / Cerai): ");
        String status = input.next();
        System.out.print("Masukkan Jumlah Anak: ");
        int jumlahAnak = input.nextInt();  
        
        double gajiPokok = 0;
        double tunjanganPasangan = 0;
        double tunjanganAnak = 0;
        double gajiBersih;

        switch (golongan) {
            case 1:
                gajiPokok = 1200000;
                break;
            case 2:
                gajiPokok = 1500000;
                break;
            case 3:
                gajiPokok = 1750000;
                break;
            case 4:
                gajiPokok = 2000000;
                break;
            default:
                System.out.println("Kode golongan tidak valid!");
                System.exit(0);        
        }
        
                if (status.equalsIgnoreCase("Menikah") || status.equalsIgnoreCase("Menikah_dan_punya_anak")) {
                tunjanganPasangan = 0.10 * gajiPokok;
                }

                if (jumlahAnak > 0) {
                tunjanganAnak = 0.05 * gajiPokok * jumlahAnak;
                }
                
                gajiBersih = gajiPokok + tunjanganPasangan + tunjanganAnak;
                
                System.out.println("\n=== DATA GAJI KARYAWAN ===");
        System.out.println("NIK             : " + nik);
        System.out.println("Nama            : " + nama);
        System.out.println("Golongan        : " + golongan);
        System.out.println("Status          : " + status);
        System.out.println("Jumlah Anak     : " + jumlahAnak);
        System.out.println("Gaji Pokok      : Rp" + gajiPokok);
        System.out.println("Tunjangan Pasangan : Rp" + tunjanganPasangan);
        System.out.println("Tunjangan Anak     : Rp" + tunjanganAnak);
        System.out.println("----------------------------");
        System.out.println("Gaji Bersih     : Rp" + gajiBersih);

        input.close();
    }
}
