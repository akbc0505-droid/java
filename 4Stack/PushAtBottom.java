import java.util.Stack;

public class PushAtBottom {
    
    public static void pushAtBottom(Stack<Integer> s, int data) {
        Stack<Integer> temp = new Stack<>();
        while(!s.isEmpty()) {
            temp.push(s.pop());
        }
        s.push(data);
        while(!temp.isEmpty()) {
            s.push(temp.pop());
        }

    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        System.out.println("-------------Before -----------------");
        while(!s.isEmpty()) {
            System.out.println(s.pop());
        }
        System.out.println("-------------After-----------------");
        s.push(1);
        s.push(2);
        s.push(3);
        pushAtBottom(s, 4);
        while(!s.isEmpty()) {
            System.out.println(s.pop());
        }
    }
}
