/*  */


import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        int BS = (int)(Math.random()*99)+1;

        int S = 0;
        int Tahmin = 0;


        while(Tahmin!=BS){

            System.out.print("Tahmin: ");
            Tahmin = input.nextInt();

            S++;
            if(Tahmin>BS){
                System.out.print("Tahmininiz büyük. ");

            }
            else if (Tahmin<BS) {
                System.out.print("Tahmininiz küçük. ");

            } else if (Tahmin==BS) {
                System.out.print("Tahmininiz doğru. ");

            }

        }



    }


}