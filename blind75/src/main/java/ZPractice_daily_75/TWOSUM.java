package ZPractice_daily_75;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class TWOSUM {
    public static void main(String[] args) {
        int[] nums={1,2,3,4,5,6,7}; int target=13;

       System.out.println(Arrays.toString(twosum(nums,target)));

    }

    private static int[] twosum(int[] nums,int target) {
        int[] res = new int[2];
        HashMap<Integer,Integer> map = new HashMap();
        for(int i=0;i<nums.length;i++) {
           if(map.containsKey(target-nums[i])) {
               res[0]=map.get(target-nums[i]);
               res[1]=i;
           }
            map.put(nums[i],i);
        }
        return res;

    }
}
