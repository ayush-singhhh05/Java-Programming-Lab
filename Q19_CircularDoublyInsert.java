import java.util.Scanner;

public class Q19_CircularDoublyInsert {
    static class Node {
        int data;
        Node prev, next;
        Node(int data) { this.data = data; }
    }
    static Node head;
    static void insertFirst(int x) {
        Node n = new Node(x);
        if (head == null) n.next = n.prev = n;
        else {
            Node tail = head.prev;
            n.next = head;
            n.prev = tail;
            tail.next = n;
            head.prev = n;
        }
        head = n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = sc.nextInt();
        for (int i = 0; i < count; i++) {
            insertFirst(sc.nextInt());
            head = head.next;
        }
        insertFirst(sc.nextInt());
        Node p = head;
        do {
            System.out.print(p.data + (p.next == head ? "\n" : " "));
            p = p.next;
        } while (p != head);
        Node last = head.prev;
        p = last;
        do {
            System.out.print(p.data + (p.prev == last ? "\n" : " "));
            p = p.prev;
        } while (p != last);
        sc.close();
    }
}
