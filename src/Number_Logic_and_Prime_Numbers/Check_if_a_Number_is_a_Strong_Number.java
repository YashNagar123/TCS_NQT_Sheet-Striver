package Number_Logic_and_Prime_Numbers;

public class Check_if_a_Number_is_a_Strong_Number {

    public int fact(int num){

        int product = 1;

        for( int i = 1 ; i <= num ; i++){

            product *= i;

        }

        return product;
    }

    String isStrongNumber(int n) {


        int ans = 0;
        int t = n;

        String Result = "";

        while(t > 0){

            int digit = t % 10;

            ans += fact(digit);

            t/= 10;

        }

        if(ans == n) Result = "Yes";
        else Result = "No";

        return Result;
    }
}
