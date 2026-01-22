public class Towerofhanoi {
    static void TOH(int n,String a, String b, String c)
    {
        if(n==0)
        {      
            return;
        }
        TOH(n-1,a,c,b);
        System.out.println(a+"->"+c);
        TOH(n-1,b,a,c);

    }

    static void graycode(int n,int last, String s) {
        if(n==0) {
            System.out.println(s);
            return;
        }
        
        graycode(n-1, 0, s+"0");
        graycode(n-1, 1, s+"1");

    }

    public static void main(String[] args) {
        // TOH(3,"A","B","C");
        // System.out.println("");

        graycode(3,0,new String(""));
    }
}
