public class Getinganlinkedlist {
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

        public void InsertAtStart(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }
        }

        public int getAt(int inx) {
            Node temp = head;
            for (int i = 1; i <= inx; i++) {
                temp = temp.next;
            }
            return temp.data;
        }
    }

    public static void main(String[] args) {
        linkedlist ll = new linkedlist();
        ll.InsertAtStart(10);
        ll.InsertAtStart(20);
        ll.InsertAtStart(30);
        ll.InsertAtStart(40);
        ll.InsertAtStart(50);
        System.out.println(ll.getAt(0));
        System.out.println(ll.getAt(2));
    }
}
