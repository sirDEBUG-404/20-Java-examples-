/*
"EXAM PROJECT 5"'s algorithm:
step 1: Start
step 2: read s
step 3: calculate sonuc = ((s * 2) / 10) * 5
step 4: print sonuc
step 5: Stop
*/


import jdk.jshell.SourceCodeAnalysis;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Sayı gir: ");
        int sayi = input.nextInt();

        System.out.println((int)(((int) ((sayi*2)/10))*5));



    }


}
