import java.util.Scanner;

public class StatusBaterai {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        int a = p.nextInt();

        if(a >= 0 && a <= 20)System.out.println("SEGERA CHARGER!");
        else if(a >= 21 && a <= 50)System.out.println("BATERAI MENIPIS");
        else if(a >= 51 && a <= 100)System.out.println("BATERAI AMAN");
    }
    
}
