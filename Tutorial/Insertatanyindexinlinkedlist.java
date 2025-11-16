public class Insertatanyindexinlinkedlist {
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

        public void InsertAt(int inx, int val) {
            Node t = new Node(val);
            Node temp = head;
            if (temp == null) {
                System.out.println("Out Of Bound..");
                return;
            }
            for (int i = 1; i <= inx - 1; i++) {
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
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
        ll.InsertAt(1, 20);
        ll.InsertAt(3, 40);
        ll.InsertAt(2, 30);
        ll.display();
    }
}
