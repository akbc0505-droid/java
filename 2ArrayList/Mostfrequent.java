import java.util.*;

public class Mostfrequent {
    public static void frequent(ArrayList<Integer> nums, int key) {
        ArrayList<Integer> res = new ArrayList<>();

        for (int i = 0; i < nums.size()-1; i++) {
            if(nums.get(i)==key) {
                res.add(nums.get(i+1));
            }
        }
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < res.size(); i++) {
            max = Math.max(max, res.get(i));
        }
        System.out.println("Target = " + max);
    }
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(100);
        nums.add(200);
        nums.add(1);
        nums.add(100);
        int key = 1;
        frequent(nums, key);
    }
}