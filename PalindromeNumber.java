package Leetcode;

public class PalindromeNumber {

    public static boolean isPalindrome(int x) {
        
        if( x < 0) {
            return false;
        }
        int num = x;
        int rev = 0; 

        while( num != 0 ) {
            int rem = num % 10;
            rev = (rev * 10) + rem;
            num = num / 10; 
        }

        if( x == rev ) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        int num = 121;
        System.out.println(isPalindrome(num));
    }
}
