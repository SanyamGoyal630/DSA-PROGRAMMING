public class Sampledoubleylinkedlist {
    public static class Node {
        int val;
        Node next;
        Node prev;

        public Node(int val) {
            this.val = val;
        }
    }

    public static class doubleylinkedlist {
        Node head = null;
        Node tail = null;

        public void InsertAtStart(int val) {
            Node temp = new Node(val);
            Node t = head;
            if (t == null) {
                head = tail = temp;
            } else {
                temp.next = head;
                head = temp;
                head.prev = temp;
            }
        }

        public void InsertAtEnd(int val) {
            Node temp = new Node(val);
            Node t = head;
            if (t == null) {
                head = tail = temp;
            } else {
                tail.next = temp;
                temp.prev = tail;
                tail = temp;
            }
        }

        public void InsertAt(int inx, int val) {
            Node temp = new Node(val);
            Node t = head;
            for (int i = 0; i <= inx - 1; i++) {
                t = t.next;
            }
            temp.next.prev = t;
            t.prev = temp;
            t.next = temp.next;
            temp.next = t.next;
        }

        public void display() {
            Node temp = head;
            while (temp != null) {
                System.out.println(temp.val);
                temp = temp.next;
            }
        }
    }

    public static void main(String[] args) {
        doubleylinkedlist dll = new doubleylinkedlist();
        dll.InsertAtStart(10);
        dll.InsertAtStart(20);
        dll.InsertAtStart(30);
        dll.InsertAtStart(40);
        dll.InsertAtStart(50);
        dll.InsertAtStart(60);
        dll.InsertAtStart(70);
        dll.InsertAtStart(80);
        dll.InsertAtStart(90);
        dll.InsertAtStart(100);
        dll.InsertAtEnd(110);
        dll.InsertAt(0, 1);
        dll.display();
    }
}
