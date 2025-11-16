public class InsertatstartDLL {
    public static class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
        }
    }

    public static class doubleylinkedlist {
        Node head = null;
        Node tail = null;

        public void InsertAtStart(int val) {
            Node temp = new Node(val);
            Node t = head;
            if (head == null) {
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
            Node t = head;
            for (int i = 0; i <= inx - 1; i++) {
                t = t.next;
            }
            Node Nodenext = new Node(val);
            Nodenext.next = t.next;
            Nodenext.prev = t;
            t.next.prev = Nodenext;
            tail = Nodenext;
        }

        public void deleteAt(int inx) {
            Node t = head;
            for (int i = 0; i <= inx - 1; i++) {
                t = t.next;
            }
            t.next = t.next.next;
            t.next.prev = t;
        }

        public void display() {
            Node temp = head;
            while (temp != null) {
                System.out.println(temp.data);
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
        dll.InsertAtEnd(120);
        dll.InsertAtEnd(130);
        dll.InsertAt(2, 1200);
        dll.deleteAt(0);
        dll.display();
    }
}
