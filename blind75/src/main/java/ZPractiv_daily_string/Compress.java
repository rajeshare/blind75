package ZPractiv_daily_string;

public class Compress {
    public static void main(String[] args) {
        String str="aabbccdd";

        String res =compress1(str);
        System.out.println(res);
    }

    private static String compress1(String str) {

        int[] sArr=new int[str.length()];
        StringBuilder str1=new StringBuilder();
        for(int i=0;i<str.length();i++){
            sArr[str.charAt(i)-'a']++;
        }
        for(int i=0;i<sArr.length;i++){
            str1.append(sArr[i]);
        }
        return str1.toString();


    }
}
