package Number_Logic_and_Prime_Numbers;

/*
* You are given an integer N. Your task is to return the integer formed by
* replacing every digit 0 with 1 in the decimal representation of N.

Example 1:
Input: N = 102003

Output: 112113

Explanation: 0s at 2nd, 4th and 5th positions are replaced with 1.*/

public class Replace_all_Zeros_with_ones {

    public int replaceZerosWithOnes(int N) {

        if( N == 0) return N;

        int ans = 0;

        int place = 1;

        while( N > 0){

            int digit = N % 10;

            if( digit == 0){
                digit = 1;
            }

            ans +=  digit * place;

            place *= 10;

            N /= 10;
        }

        return ans;

    }

}
