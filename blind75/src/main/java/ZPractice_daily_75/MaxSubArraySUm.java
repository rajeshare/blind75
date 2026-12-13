package ZPractice_daily_75;

public class MaxSubArraySUm {
    public static void main(String[] args) {
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};

        System.out.println(maxSubArraySum(nums));
    }
    private  static int maxSubArraySum(int[] nums) {
        int curSum = 0;
        int maxSum = 0;

        for(int i=0;i<nums.length;i++){
            curSum= Math.max(curSum+nums[i],nums[i]);
            maxSum= Math.max(curSum,maxSum);
        }
        return maxSum;
    }
}
