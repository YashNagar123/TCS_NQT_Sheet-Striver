package Number_Logic_and_Prime_Numbers;

public class Check_if_the_Number_is_Armstrong {

    public boolean isArmstrong(int n) {

        int sum = 0;
        int count = 0;

        /*OR For Count of Digits in Number we can simply use a Method
        *
        * int count = (int) Math.log10(Math.abs(number)) + 1 ; */

        int p = n;

        while (p > 0) {

            count++;

            p /= 10;
        }

        p = n;

        while (p > 0) {

            int digit = p % 10;

            sum += Math.pow(digit, count);

            p /= 10;
        }

        if (n == sum) return true;
        else return false;
    }
}
