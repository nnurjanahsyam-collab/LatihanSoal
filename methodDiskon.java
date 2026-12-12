import java.util.Scanner;

public class Nested {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        double angka = p.nextInt();
        System.out.println(num(angka));

        
    
    } 
    static double num(double a){
        double b = a * 0.1;
        double c = a - b;
        return c;

    }

}
