import java.util.PriorityQueue;

public class ConnectRopes {

    public static int connectNRopes(int arr[]) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i < arr.length; i++) {
            pq.add(arr[i]);
        }

        int cost = 0;
        while(pq.size()!=1) {
            int first = pq.remove();
            int second = pq.remove();

            cost += (first + second);
            pq.add(first+second);
        }

        return cost;
    }

    public static void main(String[] args) {
        int arr[] = {4,3,2,6};
        System.out.println("Total cost = " + connectNRopes(arr));
    }
}



/*
        2 3 4 6  cost = 0
        5 4 6    cost = 5
        9 6      cost = 5+9
        15       cost = 29
        

*/