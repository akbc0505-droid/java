import java.util.LinkedList;
import java.util.Deque;

public class Deque1 {

    static class Stack {                             // stack using deque
        Deque<Integer> dq = new LinkedList<>();


        public void push(int data) {
            dq.addLast(data);
        }
        public int pop() {
            if(dq.isEmpty()) {
                System.out.println("Empty Deque");
                return -1;
            }
            return dq.removeLast();
        }
        public int peek() {
            return dq.getLast();
        }
    }

    static class Queue {                             // Queue using deque
        Deque<Integer> dq = new LinkedList<>();


        public void push(int data) {
            dq.addLast(data);
        }
        public int pop() {
            return dq.removeFirst();
        }
        public int peek() {
            return dq.getFirst();
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        System.out.println(s.peek());


        Queue q = new Queue();
        q.push(1);
        q.push(2);
        q.push(3);

        System.out.println(q.peek());
    }
}
