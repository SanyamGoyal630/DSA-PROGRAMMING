public class Samplepradoubleylinkedlist {
    public static class Node {
        int val;
        Node next;
        Node pre;

        public Node(int val) {
            this.val = val;
        }
    }

    public static class doubleylinkedlist {
        Node head;
        Node tail;

        public void InsertAtStart(int val) {
            Node temp = new Node(val);
            Node t = head;
            if (t == null) {
                head = tail = temp;
            } else {
                temp.next = head;
                head.pre = temp;
                head = temp;
            }
        }

        public void InsertAtEnd(int val) {
            Node temp = new Node(val);
            Node t = head;
            if (t == null) {
                head = tail = temp;
            } else {
                tail.next = temp;
                temp.pre = tail;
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
            temp.pre = t;
        }

        public void DeleteAt(int inx) {
            Node temp = head;
            if (temp == null) {
                System.out.println("No Element Present In The Linked List..");
            }
            for (int i = 0; i <= inx - 1; i++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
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
        dll.InsertAtEnd(10);
        dll.InsertAt(1, 20);
        dll.display();
    }
}
