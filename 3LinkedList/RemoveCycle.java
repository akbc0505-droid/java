public class RemoveCycle {

    public static class Node {
        int data;
        Node next;
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public static Node Head;

    public static void removeCycle() {

        // detect cycle
        Node slow = Head;
        Node fast = Head;
        boolean cycle = false;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast) {
                cycle = true;
                break;
            }
        }

        if(cycle==false) {
            return;
        }

        // find meeting point
        slow = Head;
        Node prev = null;
        while(slow != fast) {
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }

        // remove cycle 
        prev.next = null;
        System.out.println("Cycle Removed");
    }
    
    public static void main(String[] args) {
        Head = new Node(1);
        Node temp = new Node(2);
        Head.next = temp;
        Head.next.next = new Node(3);
        Head.next.next.next = temp;
        removeCycle();
    }
}
