import java.util.Scanner;

public class Pengolahan {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        System.out.print("Jumlah mahasiswa:  ");
        int n = p.nextInt();
        int[] nilai = new int[n];

        System.out.print("Nilai: ");
        for (int i = 0; i < nilai.length; i++) {
            nilai[i] = p.nextInt();
            
        }
        System.out.print("Total nilai: ");
        System.out.println(total(nilai));
        System.out.print("Rata-rata: ");
        System.out.println(ratarata(nilai));
        System.out.print("Nilai terbesar: ");
        System.out.println(terbesar(nilai));
         System.out.print("Nilai terkecil: ");
        System.out.println(terkecil(nilai));
        
    }
    static int total(int[] nilai){
        int b = 0;
        for (int i = 0; i < nilai.length; i++) {
            b += nilai[i];
           
            
        }
        return b;

    }
    static double ratarata(int[] nilai){
        double c = (double) total(nilai) / nilai.length;
        return c;

    }

    static int terbesar(int[] nilai){
        int a = nilai[0];

        for (int i = 0; i < nilai.length; i++) {
            if(nilai[i] > a){
                a = nilai[i];

            }
           
            
        }
         return a;
    }
    static int terkecil(int[] nilai){
        int b = nilai[0];
        for (int i = 0; i < nilai.length; i++) {
            if(nilai[i] < b){
                b = nilai[i];

            }
            
        }
        return b;
    }

    
}
