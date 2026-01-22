public class NumberToString{
    static String digits[] = {"zero","one","two","three","four","five","six","seven","eight","nine"};
    static void ntostring(int n){
        if(n==0)
        {
            return;
        }
        int lastdigit = n%10;
        ntostring(n/10);
        System.out.print(digits[lastdigit]+" ");
    }
    public static void main(String[] args) {
        ntostring(1947);
    }
}