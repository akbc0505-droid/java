import java.util.*;

public class PairSum {
    public static boolean pairSum1(ArrayList<Integer> list,int target) {  // Brute force
        for (int i = 0; i < list.size(); i++) {
            for (int j = i+1; j < list.size(); j++) {
                int s1 = list.get(i);
                int s2 = list.get(j);
                if((s1+s2)==target) {
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean pairSum2(ArrayList<Integer> list,int target) {  // Optimised
        int lp = 0;
        int rp = list.size()-1;

        while(lp < rp) {
            if(list.get(lp)+list.get(rp) == target) {
                return true;
            }
            else if(list.get(lp)+list.get(rp) < target) {
                lp++;
            }
            else {
                rp--;
            }
        }

        return false;
    }

    public static boolean pairSum3(ArrayList<Integer> list,int target) {  // sorted and rotated
        int bp = 0;  // BreakingPoint
        int n = list.size();

        for (int i = 0; i < list.size()-1; i++) {
            if(list.get(i) > list.get(i+1)) {
                bp = i;
                break;
            }
        }
        int lp = bp+1;  // smallest
        int rp = bp;    // largest

        while(lp != rp) {
            if((list.get(lp)+list.get(rp)) == target) {
                return true;
            }
            else if((list.get(lp)+list.get(rp)) < target) {
                lp = (lp+1) % n;
            }
            else {
                rp = (n + rp-1) % n;
            }
        }

        return false;
    }
    
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
        int target = 16;
        System.out.println(pairSum1(list, target));
    }
}