/*
"HW PROJECT 3"'s algorithm:
step 1: Start
step 2: read sayi
step 3: loop a from 0 to sayi
step 4: loop b from 0 to sayi
step 5: if (a*a) + (b*b) == sayi then print a, b
step 6: Stop
*/



import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.println("Sayı: ");
        int sayi = input.nextInt();

        for (int a=0; a<=sayi; a++){
            for (int b = 0; b<=sayi; b++){
                if((a*a)+ (b*b) == sayi){
                    System.out.println(a +","+b);
                }

            }


        }






    }


}
