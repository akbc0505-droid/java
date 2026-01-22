
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class IndianCOins {
    public static void main(String[] args) {
        Integer coins[] = {1,2,5,10,20,50,100,500,2000};

        Arrays.sort(coins, Comparator.reverseOrder());

        int count = 0;
        int amount = 590;
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < coins.length; i++) {
            if(amount > coins[i]) {
                while(amount > coins[i]) {
                    count++;
                    amount -= coins[i];
                    ans.add(coins[i]);
                }
            }
        }

        System.out.println(ans+" "+count);
    }
}
