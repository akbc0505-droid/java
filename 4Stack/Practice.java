import java.util.Stack;

public class Practice {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static boolean isPalindrome(Node head) {
        Node slow = head;
        boolean ispalin = true;

        Stack<Integer> s = new Stack<>();

        while(slow!=null) {
            s.push(slow.data);
            slow = slow.next;
        }

        while(head!=null) {
            if(head.data!=s.pop()) {
                return false;
            }
            head = head.next;
        }

        return true;
    }

    public static String simplifyPath(String path) {
        String[] arr = path.split("/");
        Stack<String> s = new Stack<>();

        for (int i = 0; i < arr.length; i++) {
            if(s.isEmpty()==false && arr[i].equals("..")==true) {
                s.pop();
            }
            if((arr[i].equals("")==false) && (arr[i].equals(".")==false) && (arr[i].equals("..")==false)) {
                s.push(arr[i]);
            }
        }

        if(s.isEmpty()) {
            return "/";
        }

        StringBuilder result = new StringBuilder("");

        for(String curr : s) {
            result.append("/");
            result.append(curr);
        }

        return result.toString();

    }

    public static void main(String[] args) {
        Node one = new Node(1);
        Node two = new Node(2);
        Node three = new Node(3);
        Node four = new Node(4);
        Node five = new Node(3);
        Node six = new Node(2);
        Node seven = new Node(1);
        one.next = two;
        two.next = three;
        three.next = four;
        four.next = five;
        five.next = six;
        six.next = seven;
        boolean condition = isPalindrome(one);
        System.out.println("Palindrome :" + condition);

        System.out.println();
        String str = "/.../a/../b/c/../d/./";
        System.out.println(simplifyPath(str));

    }
}
