public class Permutation {

    public static void findPermutation(String str, String ans) {
        // Base case
        if(str.length()==0) {
            System.out.print(ans+" ");
            return;
        }

        // recursion 
        
        for (int i = 0; i < str.length(); i++) {
            // pick a character
            char ch = str.charAt(i);
            // remove picked character
            String Newstr = str.substring(0, i) + str.substring(i+1, str.length());
            // add character 
            findPermutation(Newstr, ans+ch);
        }
    }

    public static void main(String[] args) {
        String str = "abc";  // total Permutation will be n! where n = length of string
        findPermutation(str, "");
    }
}
