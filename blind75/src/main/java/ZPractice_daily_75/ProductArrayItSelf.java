package ZPractice_daily_75;

import java.util.Arrays;

public class ProductArrayItSelf {
    public static void main(String[] args) {
        int[] nums={1,2,3,4};
        //  24,12,8,6

        int[] res=productArraySlef(nums);
        System.out.println(Arrays.toString(res));
    }

    private static int[] productArraySlef(int[] nums) {
        int[] left=new int[nums.length];
        int[] right=new int[nums.length];

        left[0]=1;
        right[nums.length-1]=1;
        for(int i=1;i<nums.length;i++){
            left[i]=left[i-1]*nums[i-1];
        }
        System.out.println(Arrays.toString(left));

        //  1 1 2 6

        for(int i=nums.length-2;i>=0;i--){
        right[i] =right[i+1]*nums[i+1];
        }
        //   24   12  4  1

        System.out.println(Arrays.toString(right));

        int[]res=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            res[i]=left[i]*right[i];
        }
        return res;
    }
}
