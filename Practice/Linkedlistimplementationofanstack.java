public class Linkedlistimplementationofanstack {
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

        public void push(int x) {
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size++;
        }

        public int pop() {
            if (head == null)
                return -1;
            int x = head.val;
            head = head.next;
            size--;
            return x;
        }

        public void peek() {
            System.out.println(head.val);
        }

        public void display() {
            Node temp = head;
            if (temp == null) {
                return;
            }
            while (temp != null) {
                System.out.println(temp.val);
                temp = temp.next;
            }
        }

        public int Size() {
            return size;
        }
    }

    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(60);
        st.push(70);
        st.push(80);
        st.push(90);
        st.push(100);
        st.display();
    }
}
