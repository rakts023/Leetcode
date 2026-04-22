package Leetcode;

public class AddBinary {

    public static Boolean isBinary(String s) {
        for(char ch : s.toCharArray()) {
            if( ch != '0' && ch != '1') {
                return false;
            }
        }
        return true;
    }

    
    public static String addBinary(String a, String b) {
        // StringBuilder is used because it can be easily add, update, delete Strings
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        if(!isBinary(a) || !isBinary(b)) {
            System.out.println("Invalid Binary Number");
            return "";
        }

        while( i >=0 || j >=0 || carry == 1) {
            int sum = carry;

            if(i >= 0 ) {
                sum += a.charAt(i) - '0';
                i--;
            }
            if(j >= 0) {
                sum += b.charAt(j) - '0';
                j--;
            }
            sb.append(sum % 2);
            carry = sum / 2;
        }
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        String a = "1012";
        String b = "1011";
        
        System.out.println(addBinary(a, b));
    }
}
