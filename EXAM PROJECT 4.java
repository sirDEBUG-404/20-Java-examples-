/*  */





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