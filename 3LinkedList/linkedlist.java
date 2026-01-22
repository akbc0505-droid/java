public class linkedlist {
    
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
    public static int size;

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

    public void addFirst(int data) {
        // step 1
        Node newNode = new Node(data);
        size++;
        if(Head==null) { // for 0 node
            Head = Tail = newNode;
            return;
        }
        // step 2
        newNode.next = Head;

        // step 3
        Head = newNode;

    }

    public void addLast(int data) {
        // step 1
        Node newNode = new Node(data);
        size++;
        if(Head==null) { // for 0 node
            Head = Tail = newNode;
            return;
        }

        // step 2
        Tail.next = newNode;

        // step 3
        Tail = newNode;
    }

    public void add(int index, int data) {
        if(index==0) {
            addFirst(data);
            return;
        }

        Node newNode = new Node(data);
        size++;
        Node temp = Head;
        int i = 0;
        while(i< index-1) {
            temp = temp.next;
            i++;
        }

        newNode.next = temp.next;
        temp.next = newNode;        
    }

    public int removeFirst() {
        if(size==0) {
            System.out.println("Empty ll");
            return Integer.MIN_VALUE;
        }
        else if(size==1) {
            int val = Head.data;
            Head = Tail = null;
            size = 0;
            return val;
        }
        int val = Head.data;
        Head = Head.next;
        size--;
        return val;
    }

    public int removeLast() {
        if(size==0) {
            System.out.println("Empty ll");
            return Integer.MIN_VALUE;
        } else if(size==1) {
            int val = Head.data;
            Head = Tail = null;
            size = 0;
            return val;
        }

        Node prev = Head;
        for(int i=0; i<size-2; i++) {
            prev = prev.next;
        }

        int val = prev.next.data;
        prev.next = null;
        Tail = prev;
        size--;
        return val;
    }

    public int itrSearch(int key) {
        Node temp = Head;
        int i = 0;
        while(temp!=null) {
            if(temp.data==key) {
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    public int helper(Node Head, int key) {
        if(Head==null) {
            return -1;
        }
        if(Head.data==key) {
            return 0;
        }
        int idx = helper(Head.next, key);
        if(idx==-1) {
            return -1;
        }
        return idx+1;
    }
    public int recSearch(int key) {
        return helper(Head, key);
    }

    public void reverse() {
        Node prev = null;
        Node curr = Tail = Head;
        Node next;

        while(curr!=null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        Head = prev;
    }

    public void deleteNthfromEnd(int n) {
        int sz = 0;
        Node temp = Head;
        while(temp != null) {
            temp = temp.next;
            sz++;
        }

        if(sz==n) {
            Head = Head.next;
            return;
        }

        int i = 1;
        int itoFind = sz-n;
        Node prev = Head;

        while(i < itoFind) {
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
    }

    public Node findMid(Node Head) {
        Node slow = Head;
        Node fast = Head;

        while(fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public boolean checkPalindrme() {
        if(Head==null || Head.next==null) {
            return true;
        }
        Node midNode = findMid(Head);

        Node prev = null;
        Node curr = midNode;
        Node next;
        while(curr!=null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node left = Head;
        Node right = prev;
        while(right!=null) {
            if(left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }

        return true;
    }

    

    public static void main(String[] args) {
        linkedlist ll = new linkedlist();
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(2);
        ll.addLast(1);
        ll.print();
        System.out.println(ll.checkPalindrme());
    }
}
