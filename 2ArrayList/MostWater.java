import java.util.ArrayList;

public class MostWater {
    public static int storeWater1(ArrayList<Integer> height) {  // Brute force
        int maxWater = 0;

        for (int i = 0; i < height.size(); i++) {
            for (int j = i+1; j < height.size(); j++) {
                int h = Math.min(height.get(i),height.get(j));
                int width = j - i;
                maxWater = Math.max(maxWater, h*width);
            }
        }
        return maxWater;
    }

    public static int storeWater2(ArrayList<Integer> height) { // Optimised - 2 pointer
        int maxWater = 0;
        int lp = 0;
        int Rp = height.size()-1;

        while(lp<Rp) {
            int ht = Math.min(height.get(lp),height.get(Rp));
            int width = Rp-lp;
            int water = ht * width;

            maxWater = Math.max(maxWater, water);
            if(height.get(lp) < height.get(Rp)) {
                lp++;
            } else {
                Rp--;
            }
        }
        return maxWater;
    }  
    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);

        System.out.println(storeWater2(height));

    }
}