public class mergesort {
    static void mergesort(int arr[],int si,int ei)
    {
        if (si>ei) {
        return;
        }
        int mid = si + (ei-si)/2;
        mergesort(arr, si, mid);
        mergesort(arr, mid+1, ei);
        merge(arr,si,mid,ei);
    }
    
    static void merge(int arr[], int si,int mid,int ei)
    {
        int temp[] = new int[ei-si+1];
        int i = si;
        int j = mid+1;
        int k = 0;
        while(i<=mid && j<=ei)
        {
            if(arr[i]<arr[j])
            {
                temp[k] = arr[i];
                k++;
                i++;
            }
            else{
                temp[k] = arr[j];
                k++;
                j++;
            }
        }
        while(i<=mid)
        {
            temp[k++] = arr[i++];
        }
        while(j<=ei)
        {
            temp[k++] = arr[j++];
        }
        for (int k2 = 0; k2 < temp.length; k2++) {
            arr[si+k2] =  temp[k2];
        }
    }
    public static void printarr(int arr[])
    {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        System.out.println("Hello");
        int arr[] = {6,3,9,5,2,8};
        mergesort(arr, 0, arr.length-1);
        printarr(arr);
    }
}
