package Number_Logic_and_Prime_Numbers;

public class Check_if_a_Number_is_a_Harshad_Number {

    public boolean isHarshad(int n) {

        int sum = 0;

        int t = n;

        while(t > 0){

            int digit = t % 10;

            sum += digit;

            t /= 10;
        }

        return n % sum == 0;
    }
}
