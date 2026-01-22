public class removeduplicate {
    public static void removeDuplicate(String str, int idx, StringBuilder st, boolean map[]) {
        if(idx==str.length()) {
            System.out.println(st);
            return;
        }

        char ch = str.charAt(idx);
        if(map[ch-'a']==true) {
            removeDuplicate(str,idx+1,st,map);
        }else{
            map[ch-'a']=true;
            removeDuplicate(str,idx+1,st.append(ch),map);
        }
    } 

    public static void printBinStrings(int n, int lastPlace, String str) {
        if(n==0){
            System.out.println(str);
            return;
        }

        printBinStrings(n-1,0,str+"0");
        if(lastPlace==0){
            printBinStrings(n-1,1,str+"1");
        }
    }


    public static void main(String[] args) {
        // String str = "apnnacollege";
        // removeDuplicate(str,0,new StringBuilder(""),new boolean[26]);

        printBinStrings(3,0,"");
        
    }
}
