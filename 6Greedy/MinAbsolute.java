
import java.util.Arrays;

public class MinAbsolute {
    public static void main(String[] args) {
        int a[] = {4,1,8,7};
        int b[] = {2,3,6,5};

        Arrays.sort(a);
        Arrays.sort(b);

        int minAbs = 0;

        for (int i = 0; i < b.length; i++) {
            int abs = Math.abs(a[i]-b[i]);
            minAbs += abs; 
        }

        System.out.println("Minimum Absolute = " + minAbs);
    }
}
