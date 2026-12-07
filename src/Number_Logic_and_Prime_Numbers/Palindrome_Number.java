package Number_Logic_and_Prime_Numbers;

class Palindrome_Number {
    public boolean isPalindrome(int n) {

        if(n == 0) return true;

        int i = 0;
        int p = n;

        while(p > 0){

            int digit = p % 10 ;

            i = (i*10) + digit;

            p /= 10;

        }

        if(i == n) return true ;
        else return false;

    }
}
