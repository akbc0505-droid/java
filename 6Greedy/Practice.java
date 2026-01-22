
import java.util.Arrays;
import java.util.regex.Matcher;

public class Practice {

    public static int BalancedPartition(String str, int n) {
        if(n==0) {
            return 0;
        }

        int l=0,r=0;
        int ans = 0;
        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i)=='L') {
                l++;
            } else if(str.charAt(i)=='R') {
                r++;
            }

            if(l==r) {
                ans++;
            }
        }

        return ans;
    }

    public static char[] lexo_small(int n, int k) {
        char arr[] = new char[n];
        Arrays.fill(arr, 'a');

        for(int i=n-1; i>=0; i--) {
            k -= i;
            if(k>=0) {
                if(k>=26) {
                    arr[i] = 'z';
                    k -= 26;;
                }
                else {
                    arr[i] = (char)(k+97-1);
                    k -= arr[i] - 'a' + 1;
                }
            }
            else {
                break;
            }
            k += i;
        }

        return arr;
    }

    public static int max_profit(int prices[]) {
        int n = prices.length;

        int maxProfit = 0;
        int buy = prices[0];

        for (int i = 1; i < prices.length; i++) {
            if(buy > prices[i]) {
                buy = prices[i];
            } 
            maxProfit = Math.max(maxProfit, prices[i]-buy);
        }

        return maxProfit;
    }
    

    public static int ans = Integer.MAX_VALUE;
    public static void solve(int a[],int n, int k, int index, int sum, int maxsum) {
        if(k==1) {
            maxsum = Math.max(maxsum, sum);
            sum = 0;
            for (int i = index; i < n; i++) {
                sum += a[i];
            }
            maxsum = Math.max(maxsum, sum);
            ans = Math.min(ans,maxsum);
            return;
        }

        sum=0;
        for (int i = index; i < n; i++) {
            sum += a[i];
            maxsum = Math.max(maxsum, sum);
            solve(a,n,k-1,i+1,sum,maxsum);
        }
    }


    public static void main(String[] args) {
        // String str = "LRRRRLLRLLRL";
        // int n = str.length();
        // System.out.println(BalancedPartition(str, n));


        // int n=5, k=42;
        // char arr[] = lexo_small(n, k);
        // System.out.print(new String(arr));


        // int prices[] = {7, 1, 5, 6, 4};
        // System.out.println(max_profit(prices));


        int arr[] = {1,1,2};
        int k=2, n=arr.length;
        solve(arr,n,k,0,0,0);
        System.out.println("Maximum subarray sum = " + ans);
    }
}
