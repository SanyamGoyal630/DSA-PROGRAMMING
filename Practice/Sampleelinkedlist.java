public class Sampleelinkedlist {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public static class linkedlist {
        Node head = null;
        Node tail = null;

        public void InsertAtEnd(int val) {
            Node temp = new Node(val);
            Node t = head;
            if (t == null) {
                head = temp;
            } else {
                tail.next = temp;
            }
            tail = temp;
        }

        public void InsertAtStart(int val) {
            Node temp = new Node(val);
            Node t = head;
            if (t == null) {
                head = tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }
        }

        public void InsertAt(int inx, int val) {
            Node temp = new Node(val);
            Node t = head;
            if (t == null) {
                System.out.println("Out Of Bound..");
                return;
            }
            for (int i = 0; i < inx - 1; i++) {
                t = t.next;
            }
            temp.next = t.next;
            t.next = temp;
        }

        public void getAt(int inx) {
            Node temp = head;
            for (int i = 0; i <= inx - 1; i++) {
                temp = temp.next;
            }
            System.out.println(temp.data);
        }

        public void deleteAt(int inx) {
            Node temp = head;
            for (int i = 0; i <= inx - 1; i++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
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
        linkedlist ll = new linkedlist();
        ll.InsertAtEnd(10);
        ll.InsertAtEnd(20);
        ll.InsertAtEnd(30);
        ll.InsertAtEnd(40);
        ll.InsertAtEnd(50);
        ll.InsertAtEnd(60);
        ll.InsertAtEnd(70);
        ll.InsertAtEnd(80);
        ll.InsertAtEnd(90);
        ll.InsertAtEnd(100);
        ll.InsertAtStart(110);
        ll.InsertAt(2, 120);
        ll.deleteAt(3);
        ll.display();
        ll.getAt(2);
    }
}
