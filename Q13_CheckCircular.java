import java.util.Scanner;

public class Q13_CheckCircular {
    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }
    static Node head, tail;
    static void addLast(int x) {
        Node n = new Node(x);
        if (head == null) head = n;
        else tail.next = n;
        tail = n;
        tail.next = head;
    }
    static void read(Scanner sc) {
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) addLast(sc.nextInt());
    }
    static void print(Node start) {
        if (start == null) { System.out.println("Empty"); return; }
        Node p = start;
        do {
            System.out.print(p.data + (p.next == start ? "\n" : " "));
            p = p.next;
        } while (p != start);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        read(sc);
        int c = sc.nextInt();
        if (tail != null && c == 0) tail.next = null;
        Node p = head == null ? null : head.next;
        while (p != null && p != head) p = p.next;
        System.out.println(head != null && p == head ? "Yes" : "No");
        sc.close();
    }
}
