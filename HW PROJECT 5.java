/*  */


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