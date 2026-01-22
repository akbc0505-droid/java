import java.util.*;

public class MergeKsorted {
    public static class Node implements Comparable<Node> {
        int data;
        Node next;
        public Node(int data)
        {
            this.data = data;
            this.next = null;
        }
        @Override
        public int compareTo(Node n2) {
            return this.data - n2.data;
        }
    }
    public static Node head;
    public static Node tail;

    public static Node mergeKlists(Node[] list) {
        PriorityQueue<Node> pq = new PriorityQueue<>();
        for(Node node:list) {
            pq.add(node);
        }

        Node head = null;
        Node temp = null;
        while (!pq.isEmpty()) {
            Node curr = pq.poll();

            if (head==null) {
                head=curr;
                temp=curr;
            }
            else {
                temp.next = curr;
                temp = curr;
            }
            if (curr.next!=null) {
                pq.add(curr.next);
            }
        }
        return head;
    }

    public static void printList(Node node){
        while (node != null) {
            System.out.print(node.data + " ");
            node = node.next;
        }
    }
    public static void main(String args[]){
        int k = 3;
        int n = 4;
        Node arr[] = new Node[k];
        arr[0] = new Node(1);
        arr[0].next = new Node(3);
        arr[0].next.next = new Node(5);
        arr[0].next.next.next = new Node(7);
        arr[1] = new Node(2);
        arr[1].next = new Node(4);
        arr[1].next.next = new Node(6);
        arr[1].next.next.next = new Node(8);
        arr[2] = new Node(0);
        arr[2].next = new Node(9);
        arr[2].next.next = new Node(10);
        arr[2].next.next.next = new Node(11);
        Node head = mergeKlists(arr);
        printList(head);
    }
}
