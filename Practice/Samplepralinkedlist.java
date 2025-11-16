public class Samplepralinkedlist {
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

        public void InsertAtStart(int data) {
            Node temp = new Node(data);
            Node t = head;
            if (t == null) {
                head = tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }
        }

        public void InsertAtEnd(int data) {
            Node temp = new Node(data);
            Node t = head;
            if (t == null) {
                head = tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }
        }

        public void InsertAt(int inx, int val) {
            Node temp = new Node(val);
            Node t = head;
            for (int i = 0; i <= inx - 1; i++) {
                t = t.next;
            }
            t.next = temp;
        }

        public void DeleteAt(int inx) {
            Node t = head;
            for (int i = 0; i <= inx - 1; i++) {
                t = t.next;
            }
            t.next = t.next.next;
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
        ll.InsertAtStart(10);
        ll.InsertAtStart(20);
        ll.InsertAtEnd(10);
        ll.InsertAt(2, 20);
        ll.DeleteAt(3);
        ll.display();
    }
}