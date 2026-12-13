package ZPractice_daily_75;

import java.util.Arrays;

public class MoveZeroRight {

    public static void main(String[] args) {
        int[] nums={1,0,2,0,3,0,4};
        int[] res=moveZero(nums);
        System.out.println(Arrays.toString(res));
    }
    public static int[] moveZero(int[] nums){
        int i=0;
        for(int j=0;j<nums.length;j++){
            if(nums[j]!=0){
                nums[i]=nums[j];
                i++;
            }
        }
        for(int j=i;j<nums.length;j++){
            if(nums[j]!=0){
                nums[j]=0;
            }
        }
    return  nums;
    }
}
