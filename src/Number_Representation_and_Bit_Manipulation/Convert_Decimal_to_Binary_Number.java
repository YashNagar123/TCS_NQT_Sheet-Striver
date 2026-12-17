package Number_Representation_and_Bit_Manipulation;

/*Given a non-negative decimal number N, convert it to its binary representation as a string.

Example 1:
Input: 15

Output: 1111

Explanation: Binary of 15 is "1111".

Example 2:
Input: 18

Output: 10010

Explanation: Binary of 18 is "10010".*/

public class Convert_Decimal_to_Binary_Number {

    public String decimalToBinary(int N) {

        if (N == 0) {

            return "0";
        }

        String binary = "";

        while( N > 0 ){

            int last = N % 2 ;

            binary = last + binary ;

            N /= 2 ;
        }

        return binary;
    }
}
