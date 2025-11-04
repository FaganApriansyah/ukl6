import java.util.Scanner;

public class PenjumlahanMatriks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int baris, kolom;
        System.out.print("Masukkan jumlah baris matriks: ");
        baris = input.nextInt();
        System.out.print("Masukkan jumlah kolom matriks: ");
        kolom = input.nextInt();
        int[][] matriksA = new int[baris][kolom];
        int[][] matriksB = new int[baris][kolom];
        int[][] hasilJumlah = new int[baris][kolom];
        System.out.println("\nMasukkan elemen untuk Matriks A:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Matriks A[" + i + "][" + j + "]: ");
                matriksA[i][j] = input.nextInt();
            }
        }
        System.out.println("\nMasukkan elemen untuk Matriks B:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Matriks B[" + i + "][" + j + "]: ");
                matriksB[i][j] = input.nextInt();
            }
        }
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                hasilJumlah[i][j] = matriksA[i][j] + matriksB[i][j];
            }
        }
        System.out.println("\n--- Hasil Penjumlahan Matriks A + Matriks B ---");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(hasilJumlah[i][j] + "\t");
            }
            System.out.println();
        }

        input.close();
    }
}
