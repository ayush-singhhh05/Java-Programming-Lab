import java.util.Scanner;

public class Q11_BrowserHistory {
    static class Node {
        String url;
        Node prev, next;
        Node(String url) { this.url = url; }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node current = new Node(sc.next());
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            String op = sc.next();
            if (op.equals("visit")) {
                Node n = new Node(sc.next());
                current.next = n;
                n.prev = current;
                current = n;
            } else {
                int steps = sc.nextInt();
                while (steps-- > 0) {
                    Node n = op.equals("back") ? current.prev : current.next;
                    if (n == null) break;
                    current = n;
                }
                System.out.println(current.url);
            }
        }
        sc.close();
    }
}
