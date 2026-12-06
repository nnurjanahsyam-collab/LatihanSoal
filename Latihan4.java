import java.util.Scanner;

public class PencarianNilai {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        int num = p.nextInt();
       
        
        
        int tertinggi = 0;
        int terendah = 0;
           
        for (int i = 1; i <= num; i++) {
            int a = p.nextInt();
            if (i == 1) {
            tertinggi = a;
            terendah = a;
               
            }
            
            if(tertinggi < a){
            tertinggi = a;
            
          }if(terendah > a){
            terendah = a;
        }
             
        }
       
       
       
        System.out.println("Tertinggi: " + tertinggi);
        System.out.println("Terendah: " + terendah);
    }
    
}
