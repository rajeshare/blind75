package ZPractiv_daily_string;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindAllAnagramString {

    public static void main(String[] args) {
        String str="cbaebabacd";
        String pat="bac";
        List<Integer> result= finderAnagramIndex(str,pat);
        System.out.println(result.toString());
    }

    private static List<Integer> finderAnagramIndex(String str, String pat) {
        List<Integer> result=new ArrayList<>();
        int[] patArray=new int[26];
        int[] strArray=new int[26];
        for(int i=0;i<pat.length();i++){
            patArray[pat.charAt(i)-'a']++;
        }
        int patLen=pat.length();
        for(int i=0;i<str.length();i++){
            strArray[str.charAt(i)-'a']++;
            if(i>=patLen){
                strArray[str.charAt(i-patLen)-'a']--;
            }
            if(i>=patLen-1 && Arrays.equals(patArray,strArray)){
                result.add(i-patLen+1);
            }
        }
        return  result;
    }
}
