public class Stringcompare {
    static String[] compare(String arr[],int si,int ei){
        if (si==ei) {
            return new String[]{arr[si]};
        }
        int mid = si + (ei-si)/2;
        String arr1[] = compare(arr, si, mid);
        String arr2[] = compare(arr, mid+1, ei);
        String arr3[] = merge(arr1,arr2);
        return arr3;
    }
    static String[] merge(String arr1[], String arr2[]){
        int m = arr1.length;
        int n = arr2.length;
        String temp[] = new String[m+n];
        int i = 0;
        int j = 0;
        int z = 0;
        while (i<m && j<n) {
            if(islexicographilly(arr1[i], arr2[j])){
                temp[z++] = arr1[i++];                
            }
            else{
                temp[z++] = arr2[j++];                
            }
        }
        while (i<m) {
            temp[z++] = arr1[i++];
        }
        while (j<n) {
            temp[z++] = arr2[j++];
        }
        return temp;

    }

    static boolean islexicographilly(String st1, String st2){
        return st1.compareTo(st2)<0;
    }
    public static void main(String[] args) {
        String arr[] = {"sun", "earth", "mars", "mercury"};
        String sorted[] = compare(arr, 0, arr.length-1);
        for (int i = 0; i < sorted.length; i++) {
            System.out.print(sorted[i] + " ");
        }
    }
}
