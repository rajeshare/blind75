package ZPractiv_daily_string;

public class ValidPolindrome {
    public static void main(String[] args) {
        String str = "A man, a plan, a canal: Panama";
        System.out.println(validPolindrome(str));
    }

    private static boolean validPolindrome(String str) {
        int  left = 0;
        int right = str.length()-1;
        while (left < right) {

            while (!Character.isLetterOrDigit(str.charAt(left))) {
                left++;
            }
            while(!Character.isLetterOrDigit(str.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(str.charAt(left)) == Character.toLowerCase(str.charAt(right))) {
                left++;
                right--;
            }else  {
               return false;
            }
        }
        return true;


    }
}
