public class Samplelinkedlist {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public static void rev(Node head) {
        if (head == null) {
            return;
        }
        rev(head.next);
        System.out.println(head.data);
    }

    public static class linkedlist {
        Node head = null;
        Node tail = null;

        public void InsertAtEnd(int val) {
            Node temp = new Node(val);
            Node temp1 = head;
            if (temp1 == null) {
                head = temp;
            } else {
                tail.next = temp;
            }
            tail = temp;
        }

        public void display() {
            Node temp = head;
            while (temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }

        public int size() {
            Node temp = head;
            int count = 0;
            while (temp != null) {
                count++;
                temp = temp.next;
            }
            return count;
        }

        public void InsertAtStart(int val) {
            Node temp = new Node(val);
            Node temp1 = head;
            if (head == null) {
                head = tail = temp;
            } else {
                head = temp;
                temp.next = head;
            }
        }

        public void InsertAt(int inx, int val) {
            Node temp = head;
            Node temp1 = new Node(val);
            for (int i = 0; i < inx - 1; i++) {
                temp = temp.next;
            }
            temp.next = temp1.next;
            temp.next = temp1;
        }

        public void getAt(int inx) {
            Node temp = head;
            for (int i = 0; i < inx - 1; i++) {
                temp = temp.next;
            }
            System.out.println(temp.data);
        }

        public void DeleteAt(int inx) {
            Node temp = head;
            for (int i = 0; i < inx - 1; i++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
        }
    }

    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        Node f = new Node(60);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        Node temp = a;
        rev(temp);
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
        System.out.println("Data In Build In Linked List:");
        ll.display();
        System.out.println("The Size Of The Linked List Are:" + ll.size());
        ll.InsertAtStart(10);
        ll.InsertAtStart(20);
        ll.InsertAt(2, 100);
        ll.getAt(2);
        ll.DeleteAt(3);
    }
}