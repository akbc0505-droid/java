import java.util.*;

public class MaxRectangle {

    public static void histogram(int[] arr) {
        int maxArea = 0;
        int[] NSright = new int[arr.length];   // next smaller right
        int[] NSleft = new int[arr.length];    // next smaller left

        //next smaller right
        Stack<Integer> s = new Stack<>();

        for(int i=arr.length-1; i>=0; i--) {
            while(!s.isEmpty() && arr[i]<=arr[s.peek()]) {
                s.pop();
            }
            if(s.isEmpty()) {
                NSright[i] = arr.length;
            } else {
                NSright[i] = s.peek();
            }

            s.push(i);
        }

        //next smaller left
        s = new Stack<>();
        for(int i=0; i<arr.length; i++) {
            while(!s.isEmpty() && arr[i]<=arr[s.peek()]) {
                s.pop();
            }
            if(s.isEmpty()) {
                NSleft[i] = -1;
            } else {
                NSleft[i] = s.peek();
            }

            s.push(i);
        }
        //current Area

        for (int i = 0; i < arr.length; i++) {
            int height = arr[i];
            int width = NSright[i] - NSleft[i] -1;
            maxArea = Math.max(maxArea, height*width);
        }

        System.out.println("Maximum Area in Histogram = " + maxArea );

    }

    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 6, 2, 3};    // left smaller ka loop left se chalu hoga toh -1 || right smaller ka loop right se chalu hoga toh length

        histogram(arr);
    }
}
