
import java.util.*;

class Node {
    int val;
    Node next;
    Node prev;
}
public  class Main3 {

    static boolean checkPalindrome(Node head) {

        Node left = head;
        Node right = head;

        while (right.next != null) {
            right = right.next;
        }

        while (left != right && left.prev != right) {

            if (left.val != right.val)
                return false;

            left = left.next;
            right = right.prev;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null, prev = null;

        for (int i = 0; i < n; i++) {

            // create a node
            Node newNode = new Node();
            newNode.val = sc.nextInt();
            newNode.next = null;
            newNode.prev = null;
            if (head == null)
                head = newNode;

            newNode.prev = prev;

            if (prev != null)
                prev.next = newNode;

            prev = newNode;
        }

        if (head == null || checkPalindrome(head))
            System.out.println("Yes");
        else
            System.out.println("No");
    }
}

