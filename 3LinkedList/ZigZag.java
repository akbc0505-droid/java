public class ZigZag {

    public static class Node {
        int data;
        Node next;
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public static Node Head;
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if(Head==null) { // for 0 node
            Head = newNode;
            return;
        }
        newNode.next = Head;
        Head = newNode;
    }
    public static void print() {
        if(Head == null) {
            System.out.println("Empty LinkedList");
            return;
        }
        Node temp = Head;
        while(temp!=null) {
            System.out.print(temp.data + "->");
            temp = temp.next;          
        }
        System.out.println("null");
    }

    public void zigzag() {
        // find mid
        Node slow = Head;
        Node fast = Head.next;
        while(fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node mid = slow;

        // reverse 2nd half
        Node curr = mid.next;
        mid.next = null;
        Node prev = null;
        Node next;
        while(curr!=null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node left = Head;
        Node right = prev;
        Node nextL, nextR;
        
        // alt merge
        while(left!=null && right!=null) {
            nextL = left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;

            left = nextL;
            right = nextR;
        }

    }


    public static void main(String[] args) {
        ZigZag ll = new ZigZag();
        ll.addFirst(5);
        ll.addFirst(4);
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);
        ll.print();
        ll.zigzag();
        ll.print();
    }
}
