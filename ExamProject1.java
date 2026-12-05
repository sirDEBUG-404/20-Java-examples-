/* 
Clock Hand Angles (`1.java`)
1. Start
2. Read `hour` (0-11) and `minute` (0-59)
3. Calculate `progress = minute / 2.0`, `hourAngle = 30 * hour`, `minuteAngle = 6 * minute`
4. Print `hourAngle + progress` and `minuteAngle`
5. Stop
*/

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
