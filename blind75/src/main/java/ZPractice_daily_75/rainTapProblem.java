package ZPractice_daily_75;

public class rainTapProblem {
    public static void main(String[] args) {
        int[] nums = {4,2,0,3,2,5};

        //
        // int out =9

       System.out.println(rainTapProblemSol(nums));
    }
    public static int rainTapProblemSol(int[] nums) {

        int[] left = new int[nums.length];
        int[] right = new int[nums.length];
        int leftMax = nums[0];
        for (int i = 0; i < nums.length; i++) {
            left[i] = Math.max(nums[i], leftMax);
        }
        int rightmax = nums[nums.length-1];
        for (int j = nums.length - 1; j >= 0; j--) {
            right[j] = Math.max(nums[j], rightmax);
        }
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            res += Math.min(left[i], right[i]) - nums[i];
        }

        return res;
    }

    }

