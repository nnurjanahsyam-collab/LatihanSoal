import java.util.Scanner;

public class metodGenap {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        System.out.print("Jumlah angka: ");
        int n = p.nextInt();
        int[] num = new int[n];

        System.out.print("Angka: ");
        for (int i = 0; i < num.length; i++) {
            num[i] = p.nextInt();
        }
        System.out.print("Jumlah bilangan genap: ");
        System.out.println(genap(num));
         System.out.print("Jumlah bilangan ganjil: ");
        System.out.println(ganjil(num));
    }
    static int genap(int[] nilai){
        int a = 0;
        for (int i = 0; i < nilai.length; i++) {
            if(nilai[i] % 2 == 0){
                a++;
                

            }
            }
            return a;
            
        }
        static int ganjil(int[] nilai){
            int b = 0;
            for (int i = 0; i < nilai.length; i++) {
                if(nilai[i] % 2 != 0 ){
                    b++;
                }
                
            }
            return b;

        }

    }
    

