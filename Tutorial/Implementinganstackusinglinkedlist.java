public class Implementinganstackusinglinkedlist {
    public static class Node {
        Node next;
        int val;

        public Node(int val) {
            this.val = val;
        }
    }

    public static class Stack {
        Node head = null;
        int size = 0;

        void push(int x) {
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size++;
        }

        int pop() {
            if (head == null)
                return -1;
            int x = head.val;
            head = head.next;
            size--;
            return x;
        }

        int peek() {
            if (head == null)
                return -1;
            return head.val;
        }

        int Size() {
            return size;
        }

        void display() {
            Node temp = head;
            if (temp == null)
                return;
            while (temp != null) {
                System.out.println(temp.val);
                temp = temp.next;
            }
        }

        void displayrev(Node h) {
            if (h == null)
                return;
            displayrev(h.next);
            System.out.println(h.val);
        }

        void idisplay() {
            displayrev(head);
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        s.push(60);
        s.push(70);
        s.push(80);
        s.push(90);
        s.push(100);
        s.display();
        s.pop();
        s.display();
        System.out.println(s.peek());
        System.out.println("The Normal Display:");
        s.display();
        System.out.println("The Reverse Display:");
        s.idisplay();
    }
}