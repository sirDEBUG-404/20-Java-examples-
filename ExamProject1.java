import java.util.Scanner;

public class ExamProject {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Saat: ");
        double s = input.nextDouble();

        System.out.print("Dakika: ");
        double d = input.nextDouble();

        double ilerleme = d/2;
        double saat = 30*s;
        double dakika = 6*d;

        System.out.println("A: "+ (saat+ ilerleme));
        System.out.print("B: "+ dakika);


    }


}