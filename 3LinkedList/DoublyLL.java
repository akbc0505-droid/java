public class DoublyLL {

    public void print() {
        if(Head==null) {
            System.out.println("Empty DoublyLL");
            return;
        }
        Node temp = Head;
        while(temp!=null) {
            System.out.print(temp.data+"<->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public static Node Head;
    public static Node Tail;
    public static int size;

    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;
        if(Head==null) {
            Head = Tail = newNode;
            return;
        }

        newNode.next = Head;
        Head.prev = newNode;

        Head = newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;

        if(Head==null) {
            Head = Tail = newNode;
            return;
        }

        Tail.next = newNode;
        newNode.prev = Tail;

        Tail = newNode;
    }

    public int removeFirst() {
        if(Head == null) {
            System.out.println("Empty DoublyLL");
            return Integer.MIN_VALUE;
        }
        if(size==1) {
            int val = Head.data;
            Head = Tail = null;
            size--;
            return val;
        }
        int val = Head.data;
        Head = Head.next;
        Head.prev = null;
        size--;

        return val;
    }

    public int removeLast() {
        if(Head == null) {
            System.out.println("Empty DoublyLL");
            return Integer.MIN_VALUE;
        }

        if(size==1) {
            int val = Head.data;
            Head = Tail = null;
            size--;
            return val;
        }
        
        int val = Tail.data;
        Tail = Tail.prev;
        Tail.next = null;
        return val;
    }

    public void reverse() {
        if(Head == null) {
            System.out.println("Empty DoublyLL");
            return;
        }

        Node prev = null;
        Node curr = Head;
        Node next;
        while(curr!=null) {
            next = curr.next;
            curr.next = prev;
            curr.prev = next;
            prev = curr;
            curr = next;
        }
        Head = prev;
    }

    public static void main(String[] args) {
        DoublyLL dll = new DoublyLL();
        dll.addFirst(3);
        dll.addFirst(2);
        dll.addFirst(1);
        dll.addLast(4);
        dll.addLast(5);

        dll.print();
        dll.reverse();
        dll.print();

    }
}
