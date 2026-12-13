package ZPractiv_daily_string;

import java.util.Stack;

public class validParanth {
    public static void main(String[] args) {

         System.out.println(validParanthesis("((([])))"));
    }

    private static boolean validParanthesis(String s) {

        Stack<Character> stack = new Stack<>();
       // ((([])))
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            }
            if (c == ')') {
                if(stack.peek() != '(') {
                    return false;
                }
                stack.pop();
            }
            if (c == ']') {
                if(stack.peek() != '[') {
                    return false;
                }
                stack.pop();
            }
            if (c == '}') {
                if(stack.peek() != '{') {
                    return false;
                }
                stack.pop();
            }

        }
        return stack.isEmpty();



    }
}
