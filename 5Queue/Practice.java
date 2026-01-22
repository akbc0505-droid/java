import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Practice {

    public static void generatePrintBinary(int n) {
        Queue<String> q = new LinkedList<>();
        q.add("1");

        while(n > 0) {
            String s1 = q.peek();
            q.remove();
            System.out.println(s1);
            String s2 = s1;
            q.add(s1 + "0");
            q.add(s2 + "1");
            n--;
        }
    }

    public static void reverseFirstK(Queue<Integer> q, int k) {
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < k; i++) {
            s.add(q.remove());
        }

        Queue<Integer> q1 = new LinkedList<>();

        while(s.isEmpty()==false) {
            q1.add(s.pop());
        }

        while(q.isEmpty()==false) {
            q1.add(q.remove());
        }
        while(q1.isEmpty()==false) {
            System.out.println(q1.remove() + " ");
        }
        
    }

    public static void main(String[] args) {
        // int n = 10;
        // generatePrintBinary(n);


        Queue<Integer> q = new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.add(60);
        q.add(70);
        q.add(80);
        q.add(90);
        q.add(100);
        reverseFirstK(q, 5);
        
    }
}
