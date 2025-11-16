public class Implementinganstackusingarray {
    public static class Stack {
        int arr[] = new int[5];
        int inx = 0;

        void push(int x) {
            if (isFull()) {
                System.out.println("Stack Is Full");
                return;
            }
            arr[inx++] = x;
        }

        boolean isFull() {
            if (inx == arr.length)
                return true;
            return false;
        }

        boolean isEmpty() {
            if (inx == 0)
                return true;
            return false;
        }

        int peek() {
            if (inx == 0)
                return -1;
            return arr[inx - 1];
        }

        int pop() {
            if (inx == 0)
                return -1;
            int top = arr[inx - 1];
            arr[inx - 1] = 0;
            inx--;
            return top;
        }

        void display() {
            for (int i = 0; i <= inx - 1; i++) {
                System.out.println(arr[i]);
            }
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
        System.out.println("The Peek Element:" + s.peek());
        s.pop();
        s.display();
    }
}
