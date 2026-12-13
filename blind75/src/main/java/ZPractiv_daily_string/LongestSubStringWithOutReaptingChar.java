package ZPractiv_daily_string;

import java.util.HashMap;
import java.util.HashSet;

public class LongestSubStringWithOutReaptingChar {

    public static void main(String[] args) {
        String str = "abcabcbb";
      System.out.println(longestSubString(str));
    }

    private static int longestSubString(String str) {

        HashMap<Character,Integer> map = new HashMap();
        int max = 0;
        int left = 0;
        String result = "";
        for(int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            while(map.containsKey(c)&&map.get(c)>=left) {
                left = map.get(c)+1;
            }
            map.put(c,i);
            max = Math.max(max, i-left+1);
        }
        System.out.println(result);
        return max;
    }
}
