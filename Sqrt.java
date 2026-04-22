package Leetcode;

public class Sqrt {

    public static int mySqrt(int x) {
        if( x < 0 ) {
            return -1;
        }

        int start = 1;
        int end = x;
        int res = 0;

        while( start <= end){
            int mid = (start + end) / 2;

            long sqr = (long) mid * mid;

            if(sqr == x) {
                return mid;
            } else if( sqr < x) {
                res = mid;
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return res;
    }
    
    public static void main (String args[]) {
        System.out.println(mySqrt(2147483647));
    }
}
