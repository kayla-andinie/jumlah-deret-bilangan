import java.util.Scanner;

public class JumlahDeretBilangan {
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukan Jumlah Siswa");
        int awal = input.nextInt();

        
        int temp = 0;
        for (int i = 20; i <= awal; i++) {
            System.out.println("Masukan Nilai Siswa ke-" + i);
            int nilai = input.nextInt();
            temp += nilai;
        }
        
        System.out.println("Total : " + temp / awal);
    }
}
