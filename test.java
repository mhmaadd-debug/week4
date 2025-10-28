import java.util.Scanner;
public class test { 
    
public static void main(String[] args) {
    int jumlahMataKuliah;
    double totalNilai = 0.0;
    double rataRata;
    boolean isLulus;

    Scanner input = new Scanner(System.in);
    String namaMahasiswa;

    System.out.println("=== Program Penghitung Rata-rata Nilai ===");
    System.out.println("masukan nama mahasiswa: ");

    namaMahasiswa = input.nextLine();

    System.out.println("Masukkan jumlah mata Kuliah: ");
    jumlahMataKuliah = input.nextInt();

    double[] nilai = new
        double[jumlahMataKuliah];

    for (int i = 0; i < jumlahMataKuliah; i++) {System.out.println("masukkan nilai mata kuliah ke-" + (i + 1) + ": ");
    nilai[i] = input.nextDouble();
    totalNilai += nilai[i];
}
rataRata = totalNilai / jumlahMataKuliah;

isLulus = rataRata >= 60;

//output hasil
System.out.println("n===Hasil Perhitungan ===");
System.out.println("namaMahasiswa: " +  namaMahasiswa);

System.out.println("Rata-rata nilai: %.2f%n" + rataRata);

System.out.println("Status: " + (isLulus ? "Lulus" : "Tidak Lulus"));

tampilkanPesan(namaMahasiswa,isLulus);

input.close();
}

public static void tampilkanPesan(String nama, boolean Lulus) {
    if (Lulus) {
        System.out.println("selamat, " + nama + "! Anda lulus!");
    } else {
        System.out.println("maaf, " + nama + "silahkan coba lagi tahun depan.");
    }
    
}
}