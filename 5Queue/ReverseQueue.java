import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ReverseQueue {

    public static void reverse(Queue<Integer> q) {
        Stack<Integer> s = new Stack<>();

        while(q.isEmpty()==false) {
            s.add(q.remove());
        }
        while(s.isEmpty()==false) {
            q.add(s.pop());
        }
        
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        reverse(q);

        while(q.isEmpty()==false) {
            System.out.print(q.remove()+" ");
        }
    }
}
