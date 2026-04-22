package Leetcode;

public class RemoveElement {

    public static int removeElement(int[] nums, int val) {
        
        int count = 0;
        for(int i = 0; i < nums.length; i++) {
            if( nums[i] != val) {
                nums[count] = nums[i];
                count++;
            }
        }
        return count;
    }


    public static void main(String[] args) {
        int nums[] = {0,1,0,2,3,3,0,4,0};
        int val = 0;

        System.out.println(removeElement(nums, val));

        // int res = removeElement(nums, val);

        // System.out.println(res);
        // for(int i = 0; i < res; i++){
        //     System.out.print(nums[i] + " ");
        // }
    }
}
