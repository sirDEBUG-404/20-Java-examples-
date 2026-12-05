/*  */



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