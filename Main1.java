
import java.util.*;

class Node {
    int val;
    Node next;
    Node prev;
}

public class Main1 {

    static void printForword(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    static void printBackward(Node head) {
        Node tail = null;
        Node temp = head;

        while (temp != null) {
            tail = temp;
            temp = temp.next;
        }

        Node temp1 = tail;

        while (temp1 != null) {
            System.out.print(temp1.val + " <-> ");
            temp1 = temp1.prev;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        Node head = null, prev = null;

        for (int i = 1; i <= 5; i++) {

            Node newNode = new Node();
            newNode.val = i * 10;

            if (head == null)
                head = newNode;

            newNode.prev = prev;

            if (prev != null)
                prev.next = newNode;

            prev = newNode;
        }

        System.out.println("Forward:");
        printForword(head);

        System.out.println("Backward:");
        printBackward(head);
    }
}
