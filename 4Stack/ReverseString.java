import java.util.Stack;

public class ReverseString {

    public static void reverseString(String str) {
        Stack<Character> s = new Stack<>();
        int idx = 0;
        while(idx < str.length()) {
            char ch = str.charAt(idx);
            s.push(ch);
            idx++;
        }

        StringBuilder result = new StringBuilder("");

        while(!s.isEmpty()) {
            result.append(s.pop());
        }
        System.out.println(result);
    }

    public static void main(String[] args) {
        String str = "satyam kumar";
        reverseString(str);
        
    }
}
