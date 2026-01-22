import java.util.*;
public class matrix {
    public static void search(int matrix[][])
    {
        int n = matrix.length;
        int m = matrix[0].length;
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (matrix[i][j]>largest) {
                    largest = matrix[i][j];
                }
                if(matrix[i][j]<smallest) {
                    smallest = matrix[i][j];
                }
            }
        }
        System.out.println("Largest = "+largest+"\nSmallest = "+smallest);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int matrix[][] = new int[3][3];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        search(matrix);
    }    
}
