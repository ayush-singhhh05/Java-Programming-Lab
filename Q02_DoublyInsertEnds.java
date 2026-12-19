import java.util.Scanner;

public class Q02_DoublyInsertEnds {
    static class Node {
        int data;
        Node prev, next;
        Node(int data) { this.data = data; }
    }
    static Node head, tail;
    static void addLast(int x) {
        Node n = new Node(x);
        n.prev = tail;
        if (tail == null) head = n;
        else tail.next = n;
        tail = n;
    }
    static void read(Scanner sc) {
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) addLast(sc.nextInt());
    }
    static void print() {
        if (head == null) { System.out.println("Empty"); return; }
        for (Node p = head; p != null; p = p.next)
            System.out.print(p.data + (p.next == null ? "\n" : " "));
        for (Node p = tail; p != null; p = p.prev)
            System.out.print(p.data + (p.prev == null ? "\n" : " "));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        read(sc);
        int x = sc.nextInt(), y = sc.nextInt();
        Node n = new Node(x);
        n.next = head;
        if (head == null) tail = n;
        else head.prev = n;
        head = n;
        addLast(y);
        print();
        sc.close();
    }
}
