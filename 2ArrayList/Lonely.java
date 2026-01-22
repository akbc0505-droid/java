import java.util.*;

public class Lonely {
    public static void lonelyNumber(ArrayList<Integer> nums) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < nums.size(); i++) {
            int curr = nums.get(i);
            boolean hasneighbour = false;
            for(int j = 0; j < nums.size(); j++) {
                if(i==j) {
                    continue;
                }
                if(nums.get(j) == curr-1 || nums.get(j) == curr+1){
                    hasneighbour = true;
                    break;
                }
            }
            if(!hasneighbour) {
                list.add(curr);
            }
        }
        if(nums.size() == 1){
            list.add(nums.get(0));
        }
        System.out.println(list);
    }

    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(10);
        nums.add(6);
        nums.add(5);
        nums.add(8);
        lonelyNumber(nums);
    }
}