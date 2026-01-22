public class Subsets {
    public static void findSubsets(String str, String ans, int i) {
        // base case
        if(i==str.length()) {
            System.out.print(ans+" ");            
            return;
        }
        // Yes choice
        findSubsets(str, ans+str.charAt(i), i+1);
        // No choice
        findSubsets(str, ans, i+1);
    }

    public static void main(String[] args) {
        String str = "abc";  // total subsets will be 2^n where n = length of string
        findSubsets(str, new String(), 0);
    }
}
