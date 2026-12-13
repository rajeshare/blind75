package StringPractice;

public class Compress {
    public static void main(String[] args) {
      char[] arr = new char[]{'a', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b'};

    compress(arr);
    }

    public static int compress(char[] chars) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<chars.length;i++){
            int count=1;
            sb.append(chars[i]);
            while(i<chars.length-1 && chars[i] == chars[i+1]){
                count++;
                i++;
            }
            if (count > 1) {
                sb.append(count);
            }
        }
        for (int i = 0; i < sb.length(); i++) {
            chars[i] = sb.charAt(i);
        }
        return sb.length();
    }
}
