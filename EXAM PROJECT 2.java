/*
"EXAM PROJECT 2"'s algorithm:
step 1: Start
step 2: read b and set bulundu = false
step 3: loop a from 1 to 99
step 4: if (a*a*a) - (a*a) == b then print a, set bulundu = true and stop loop
step 5: if bulundu == false then print "0-100 arasında öyle bir sayı yok."
step 6: Stop
*/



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
