package ZPractice_daily_75;

import java.util.HashSet;

public class LongestConsucuteSeqye {

    public static void main(String[] args) {
    int[] num = {100,4,200,1,3,2};
    int res=longestConsutvieSeq(num);
    System.out.println(res);
    }

    private static int longestConsutvieSeq(int[] num) {
        HashSet<Integer> set = new HashSet<>();
        for (int num1 : num) {
            set.add(num1);
        }
        int res=0;
        for (int num2 : num) {
            int count = 1;
            int temp = num2;
            while (set.contains(temp-1)) {
                count++;
                temp--;
            }
            res = Math.max(res, count);
        }
        return res;
    }
}
