import java.util.Stack;

public class NextGreater {

    public static void nextGreater(int[] arr) {
        Stack<Integer> s = new Stack<>();
        int[] nxtGreater = new int[arr.length];

        for (int i = arr.length-1; i >= 0; i--) {
            while(!s.isEmpty() && arr[i]>s.peek()) {
                s.pop();
            }
            if(s.isEmpty()) {
                nxtGreater[i] = -1;
            } else {
                nxtGreater[i] = s.peek();
            }
            s.push(arr[i]);
        }

        for (int i = 0; i < nxtGreater.length; i++) {
            System.out.println(nxtGreater[i]+" ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {6, 8, 0, 1, 3};
        nextGreater(arr);
    }
}
