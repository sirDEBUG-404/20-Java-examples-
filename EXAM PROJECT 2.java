/*  */



import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

     System.out.println("b: ");
     double b = input.nextDouble();

     boolean bulundu = false;


     for (int a = 1; a<=99; a++){
         if((a*a*a) - (a*a) == b){
             System.out.println(a);
             bulundu = true;
             break;
         }

     }
     if (!bulundu) {
         System.out.println("0-100 arasında öyle bir sayı yok. ");
     }





    }


}