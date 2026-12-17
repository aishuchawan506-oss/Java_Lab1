import java.util.*;

class Node {
    int val;
    Node next;
    Node prev;
}

public class Main4 {

    static void findPairs(Node head, int T) {

        Node left = head;
        Node right = head;

        while (right.next != null) {
            right = right.next;
        }

        boolean found = false;

        while (left != right && left.prev != right) {

            int sum = left.val + right.val;

            if (sum == T) {
                System.out.println(left.val + " " + right.val);
                found = true;

                left = left.next;
                right = right.prev;
            }
            else if (sum < T) {
                left = left.next;
            }
            else {
                right = right.prev;
            }
        }

        if (!found)
            System.out.println("-1");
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

            // make first node as head
            if (head == null)
                head = newNode;

            newNode.prev = prev;

            if (prev != null)
                prev.next = newNode;

            prev = newNode;
        }

        int T = sc.nextInt();

        findPairs(head, T);
    }
}

