import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan nim: ");
        String nimStr = input.nextLine();
        int nim = Integer.parseInt(nimStr);

        System.out.print("Masukkan prodi: ");
        String prodi = input.nextLine();

        System.out.print("Alasan Belajar Java: ");
        String alasan = input.nextLine();

        System.out.println("Halo " + nama + ", dengan NIM " + nim + " Selamat belajar JAVA");
    }
}
