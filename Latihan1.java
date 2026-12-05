import java.util.Scanner;

public class TagihanFotokopi {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        int a = p.nextInt();
        int b = p.nextInt();
        
        int biaya = a * 500;
        int c = b * 1500;
        int total = biaya + c + 2000;

        System.out.println(total);

        
        
        
    }
    
}

