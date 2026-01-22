import java.util.LinkedList;
import java.util.Queue;

public class StackUsing2Queue {

    static class Stack {                                // add- O(1)    remove- O(n)    peek- O(n)
        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer> q2 = new LinkedList<>();

        public static boolean isEmpty() {
            return q1.isEmpty() && q2.isEmpty();
        }

        public static void push(int data) {
            if(q1.isEmpty()==false) {
                q1.add(data);
            } else {
                q2.add(data);
            }
        }

        public static int pop() {
            if(isEmpty()) {
                System.out.println("Empty Stack");
                return -1;
            }

            int top = 0;
            if(q1.isEmpty()==false) {
                while(q1.isEmpty()==false) {
                    top = q1.remove();
                    if(q1.isEmpty()) {
                        break;
                    }
                    q2.add(top);
                }
            } else {
                while(q2.isEmpty()==false) {
                    top = q2.remove();
                    if(q2.isEmpty()) {
                        break;
                    }
                    q1.add(top);
                }
            }

            return top;
        }

        public static int peek() {
            if(isEmpty()) {
                System.out.println("Empty Stack");
                return -1;
            }

            int top = 0;
            if(q1.isEmpty()==false) {
                while(q1.isEmpty()==false) {
                    top = q1.remove();
                    q2.add(top);
                }
            } else {
                while(q2.isEmpty()==false) {
                    top = q2.remove();
                    q1.add(top);
                }
            }

            return top;
        }

    }

    static class Stack2 {                                // add- O(n)    remove- O(1)    peek- O(1)
        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer> q2 = new LinkedList<>();

        public static boolean isEmpty() {
            return q1.isEmpty() && q2.isEmpty();
        }

        public static void push(int data) {
            q2.add(data);
            while(q1.isEmpty()==false) {
                q2.add(q1.remove());
            }

            while(q2.isEmpty()==false) {
                q1.add(data)
            }
        }

        public static int pop() {
            if(isEmpty()) {
                System.out.println("Stack is Empty");
                return -1;
            }

            return q1.remove();
        }

        public static int peek() {
            if(isEmpty()) {
                System.out.println("Stack is Empty");
                return -1;
            }
            return q1.peek();
        }

    }


    public static void main(String[] args) {
        Stack2 s = new Stack2();
        s.push(1);
        s.push(2);
        s.push(3);

        while(!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
        }
}
