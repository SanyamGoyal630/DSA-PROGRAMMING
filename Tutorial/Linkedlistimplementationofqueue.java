import org.w3c.dom.Node;

public class Linkedlistimplementationofqueue {
    public static class Node {
        Node next;
        int val;

        public Node(int val) {
            this.val = val;
        }
    }

    public static class queue {
        Node head = null;
        Node tail = null;
        int size = 0;

        public void add(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = tail = temp;
            } else {
                tail.next = temp;
                tail = tail.next;
            }
            size++;
        }

        public int remove() {
            if (size == 0) {
                System.out.println("Queue Is Empty..");
                return -1;
            }
            int temp = head.val;
            head = head.next;
            size--;
            return temp;
        }

        public int peek() {
            if (size == 0) {
                System.out.println("Queue Is Empty..");
                return -1;
            }
            return head.val;
        }

        public int Size() {
            return size;
        }

        public void display() {
            Node temp = head;
            if (size == 0) {
                System.out.println("The Queue Is Empty..");
            }
            while (temp != null) {
                System.out.println(temp.val);
                temp = temp.next;
            }
        }
    }

    public static void main(String[] args) {
        queue q = new queue();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.add(60);
        q.add(70);
        q.add(80);
        q.add(90);
        q.add(100);
        q.display();
        System.out.println("Peek Element.." + q.peek());
        System.out.println("Removed Element.." + q.remove());
        System.out.println("Size Of Queue.." + q.Size());
    }
}
