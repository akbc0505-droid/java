import java.util.PriorityQueue;

public class WeakestSoldier {
    
    static class Row  {
        int soldiers;
        int idx;

        Row(int s,int i) {
            soldiers = s;
            idx = i;
        }

        
    }

    public static void main(String[] args) {
        int army[][] = {{1, 0, 0, 0}, {1, 1, 1, 1}, {1, 0, 0, 0}, {1, 0, 0, 0}};
        int k = 2;
        PriorityQueue<Row> pq = new PriorityQueue<>((r1,r2)-> {
            if(r1.soldiers == r2.soldiers) {
                return r1.idx - r2.idx;
            } else {
                return r1.soldiers - r2.soldiers;
            }
        });

        for (int i = 0; i < army.length; i++) {
            int count = 0;
            for (int j = 0; j < army[0].length; j++) {
                if(army[i][j] == 1) {
                    count += 1;
                }
            }
            pq.add(new Row(count, i));
        }

        for (int i = 0; i < k; i++) {
            System.out.print("R" + pq.remove().idx + " ");
        }
    }
}
