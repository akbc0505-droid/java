
import java.util.PriorityQueue;

public class Practice {

    static class Cell implements Comparable<Cell> {
        int x,y,cost;

        Cell(int x, int y, int cost) {
            this.x = x;
            this.y = y;
            this.cost = cost;
        }

        @Override
        public int compareTo(Cell c2) {
            return this.cost - c2.cost;
        }
    }

    public static int minimumCost(int arr[][]) {
        int row = arr.length, col = arr[0].length;
        int dist[][] = new int[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                dist[i][j] = Integer.MAX_VALUE;
            }
        }


        PriorityQueue<Cell> pq = new PriorityQueue<>();
        pq.add(new Cell(0, 0, arr[0][0]));
        dist[0][0] = arr[0][0];

        int dx[] = {-1,1,0,0};
        int dy[] = {0,0,-1,1};

        while(pq.isEmpty()==false) {
            Cell curr = pq.poll();

            if(curr.x==row-1 && curr.y==col-1) {
                return curr.cost;
            }

            for (int k = 0; k < 4; k++) {
                int nx = curr.x + dx[k];
                int ny = curr.y + dy[k];

                if(nx>=0 && ny>=0 && nx < row && ny < col) {
                    int newCost = curr.cost + arr[nx][ny];
                    if(newCost < dist[nx][ny]) {
                        dist[nx][ny] = newCost;
                        pq.add(new Cell(nx, ny, newCost));
                    }
                }
            }
        }

        return dist[row-1][col-1];        

    } 
    public static void main(String[] args) {
        int arr[][] = { 
                        { 31, 100, 65, 12, 18 },
                        { 10, 13, 47, 157, 6 },
                        { 100, 113, 174, 11, 33 },
                        { 88, 124, 41, 20, 140 },
                        { 99, 32, 111, 41, 20 }};

        System.out.println(minimumCost(arr));

        
    }
}
