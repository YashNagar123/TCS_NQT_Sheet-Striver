package Number_Representation_and_Bit_Manipulation;

/*You are given a binary number N (represented as a string or integer). Your task is to convert it into its corresponding decimal (base-10) number.

Example 1:
Input: N = "1011"

Output: 11

Explanation: 1×2³ + 0×2² + 1×2¹ + 1×2⁰ = 8 + 0 + 2 + 1 = 11*/

public class Convert_Binary_to_Decimal {

    class Solution {
        public int binaryToDecimal(String N) {

            int decimal = 0;
            int power = 0;

            for (int i = N.length() - 1; i >= 0; i--) {

                int last = N.charAt(i) - '0';

                decimal += last * Math.pow(2, power);

                power++;
            }

            return decimal;
        }
    }

}

    /* WE CAN USE THE BELOW METHOD WHEN THE GIVEN N INT

    public int binaryToDecimal(String N) {

        int n = Integer.parseInt(N);

        int decimal = 0 ;

        int power = 0 ;

        while( n > 0 ){

            int last = n % 10 ;

            decimal += last * Math.pow( 2 , power );

            n /= 10 ;

            power++ ;
        }

        return decimal ;

    }*/

