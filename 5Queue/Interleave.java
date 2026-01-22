import java.util.LinkedList;
import java.util.Queue;

public class Interleave {

    public static void InterleaveOf2Halves(Queue<Integer> q) {
        Queue<Integer> firstHalve = new LinkedList<>();
        int size = q.size();

        for (int i = 0; i < size/2; i++) {
            firstHalve.add(q.remove());
        }

        while(firstHalve.isEmpty()==false) {
            q.add(firstHalve.remove());
            q.add(q.remove());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        
        for (int i = 1; i <= 10; i++) {
            q.add(i);
        }

        InterleaveOf2Halves(q);
        while(q.isEmpty()==false) {
            System.out.print(q.remove()+" ");
        }
    }
}
