import java.util.Scanner;

public class MesinPenghitung {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        int n = p.nextInt();
        int a = 0;

        for (int i = 1; i <= n; i++) {
            if(i % 2 == 0){
                a += i;

            }
            
        }
        System.out.println(a);
    }
    
}
