import java.util.Scanner;

public class Q16_CircularSortedInsert {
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
        int x = sc.nextInt();
        if (head == null || x >= tail.data) addLast(x);
        else {
            Node n = new Node(x);
            if (x < head.data) {
                n.next = head;
                head = n;
                tail.next = head;
            } else {
                Node p = head;
                while (p.next != head && p.next.data <= x) p = p.next;
                n.next = p.next;
                p.next = n;
            }
        }
        print(head);
        sc.close();
    }
}
