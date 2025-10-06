import java.util.Random;

public class ThingList {
    private class Node {
        Thing data;
        Node next;

        Node(Thing data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;

    public void addThing(Thing t) {
        Node n = new Node(t);
        if (head == null) {
            head = n;
            tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
    }

    public void printAll() {
        Node p = head;
        while (p != null) {
            System.out.println(p.data.toString());
            p = p.next;
        }
    }

    public void moveAll(Random r) {
        Node p = head;
        while (p != null) {
            p.data.maybeTurn(r);
            p.data.step();
            p = p.next;
        }
    }
}
