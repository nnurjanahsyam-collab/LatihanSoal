import java.util.Scanner;

public class DramaRotasi {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        int n = p.nextInt();
        int[] num = new int[n];

        for (int i = 0; i < num.length; i++) {
            num[i] = p.nextInt();
            
        }
        int terakhir = num[n-1];
        for (int i = num.length-1; i > 0; i--) {
            num[i] = num[i -1];
            
            
        }
        num[0] = terakhir;
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");

            
        }
    }
    
}
