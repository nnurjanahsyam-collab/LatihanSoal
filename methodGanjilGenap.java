import java.util.Scanner;

public class GanjilGenap {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        int n = p.nextInt();
        int a =(cekBilangan(n));
        
    }
    static int cekBilangan(int a){
        if(a % 2 == 0){
            System.out.println("Genap");

        }else{
            System.out.println("Ganjil");


        }
        return a;

    } 
    
}
