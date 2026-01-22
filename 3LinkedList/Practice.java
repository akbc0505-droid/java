public class Practice {
    public static class Node {
        int data;
        Node next;
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public static Node Head;
    public static Node Tail;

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
    public void addLast(int data) {
        Node newNode = new Node(data);
        if(Head==null) { // for 0 node
            Head = Tail = newNode;
            return;
        }
        Tail.next = newNode;
        Tail = newNode;
    }

    public Node getIntersectionNode(Node head1, Node head2) {
        while(head1!=null) {
            Node temp = head2;
            while(temp!=null) {
                if(head1==temp) {
                    return temp;
                }
                temp = temp.next;
            }
            head1 = head1.next;
        }
        
       

        return null;
    }

    public void swapNodes(int x, int y) {
        if(x==y) return;
        // store prev x
        Node CurrX = Head;
        Node prevX = null;
        while(CurrX!=null && CurrX.data!=x) {
            prevX = CurrX;
            CurrX = CurrX.next;
        }

        // stor prev y
        Node CurrY = Head;
        Node prevY = null;
        while(CurrY!=null && CurrY.data!=y) {
            prevY = CurrY;
            CurrY = CurrY.next;
        }

        if(CurrX==null || CurrY==null) {
            return;
        }
        if(prevX!=null) {
            prevX.next = CurrY;
        } else {
            Head = CurrY;
        }

        if(prevY!=null) {
            prevY.next = CurrX;
        } else {
            Head = CurrX;
        }

        Node temp = CurrX.next;
        CurrX.next = CurrY.next;
        CurrY.next = temp;
        
    }

    public static void main(String[] args) {

        /*  Intersection of 2 LL
        Practice list = new Practice();
        Node head1, head2;
        head1 = new Node(10);
        head2 = new Node(3);

        Node newNode = new Node(6);
        head2.next = newNode;

        newNode = new Node(9);
        head2.next.next = newNode;

        newNode = new Node(15);
        head1.next = newNode;
        head2.next.next.next = newNode;

        newNode = new Node(30);
        head1.next.next = newNode;

        head1.next.next.next = null;

        Node intersectionPoint= list.getIntersectionNode(head1, head2);

        if (intersectionPoint == null) {
            System.out.print(" No Intersection Point \n");
        } else {
            System.out.print("Intersection Point: "+ intersectionPoint.data);
        }  */

       Practice LL = new Practice();
       LL.addLast(1);
       LL.addLast(2);
       LL.addLast(3);
       LL.addLast(4);
       LL.print();
       LL.swapNodes(2, 4);
       LL.print();
    }
}
