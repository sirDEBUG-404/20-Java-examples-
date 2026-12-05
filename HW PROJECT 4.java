/* 
HW ALGORITHM:
step 1: Start
step 2: loop i from 1 to 9
step 3: loop j from 1 to 9
step 4: loop k from 1 to 9
step 5: calculate ts = 100*i + 10*j + k
step 6: if ts % i == 0 and ts % j == 0 and ts % k == 0 then print ts
step 7: Stop
*/





public class Main {

    public static void main(String[] args){


        for (int i = 1; i<=9; i++){
            for(int j = 1; j<=9; j++){
                for (int k = 1; k<=9; k++) {
                    int ts = 100*i + 10*j + k;
                    if (ts % i == 0 && ts % j == 0 && ts % k == 0) {
                        System.out.println(ts);
                    }
                }
            }
        }




    }


}
