import java.util.Scanner;

public class PasanganTerdekat {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        int n = p.nextInt();
        int[] num = new int[n];

        for (int i = 0; i < num.length; i++) {
            num[i] = p.nextInt();

        }
        int a = 0;
        for (int i = 1; i < num.length-1; i++) {
            if(num[i] < num[i-1]){
                a++;

            }
            
        }
        System.out.println(a);
    }
    
}
