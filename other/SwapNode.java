public class SwapNode {
    public static class Node{
        int data;
        Node next;
        public Node(int data)
        {
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;


    public void addfirst(int data){
        Node newNode = new Node(data);
        if(head==null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;

        head = newNode;
    }

    public void print(){
        if (head==null) {
            System.out.println("LL is empty ");
            return;
        }
        Node temp = head;
        while(temp!=null)
        {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public void addlast(int data){
        Node newNode = new Node(data);
        if(head==null)
        {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }


    public static void swap(Node head,int n,int m)
    {
        if (n==m) {
            System.out.println("Swap Successful");
            return;
        }
        Node currX = head;
        Node currY = head;
        Node prevX = null;
        Node prevY = null;

        while (currX.data!=n && currX!=null) {
            prevX = currX;
            currX=currX.next;
        }
        while (currY.data!=m && currY!=null) {
            prevY = currY;
            currY=currY.next;
        }

        prevX.next = currY;
        prevY.next = currX;


        // Swap logic
        Node temp = currX.next;
        currX.next=currY.next;
        currY.next = temp;
    }
    public static void oddeven(Node head){
        
    }



    public static void main(String[] args) {
        SwapNode ll = new SwapNode();
        ll.addlast(8);
        ll.addlast(12);
        ll.addlast(10);
        ll.addlast(5);
        ll.addlast(4);
        ll.addlast(1);
        ll.addlast(6);
        ll.print();
        ll.oddeven(head);
        ll.print();
        
    }
}
