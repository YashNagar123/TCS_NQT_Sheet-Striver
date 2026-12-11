package Number_Logic_and_Prime_Numbers;

/*You are given two fractions as strings in the form "a/b" and "c/d" where a, b, c, and d are positive integers and b ≠ 0, d ≠ 0.

Your task is to add the two fractions and return their sum in the simplest form as a string "x/y".

Example 1:
Input: frac1 = "3/4", frac2 = "1/7"

Output: "25/28"

Explanation: 3/4 + 1/7 = (3×7 + 1×4)/(4×7) = 25/28

Example 2:
Input: frac1 = "5/2", frac2 = "1/2"

Output: "3/1"

Explanation: 5/2 + 1/2 = 6/2 = 3/1*/

public class Add_Two_Fractions {

    public String addFractions(String frac1, String frac2) {

        String[] arr1 = frac1.split("/");
        int num1 = Integer.parseInt(arr1[0]);
        int den1 = Integer.parseInt(arr1[1]);

        String[] arr2 = frac2.split("/");
        int num2 = Integer.parseInt(arr2[0]);
        int den2 = Integer.parseInt(arr2[1]);

        int num = (num1 * den2) + (num2 * den1);

        int den = den1 * den2;

        for(int i = Math.min( num , den ) ; i >=1  ; i--){

            if( num % i == 0 && den % i == 0 ){

                num /= i;
                den /= i;

                break;
            }
        }

        return num + "/" + den ;
    }
}
