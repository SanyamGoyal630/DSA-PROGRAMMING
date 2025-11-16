import java.util.*;

public class Sample1 {

    public static class Queue {
        int arr[] = new int[100];
        int f = -1;
        int r = -1;
        int size = 0;

        public void add(int x) {
            if (size == arr.length) {
                System.out.println("Queue is full");
                return;
            }

            if (f == -1) {          // first element
                f = r = 0;
            } else {
                r = (r + 1) % arr.length;
            }

            arr[r] = x;
            size++;
        }

        public int remove() {
            if (size == 0) return -1;

            int val = arr[f];

            if (f == r) {         // last element removed
                f = r = -1;
            } else {
                f = (f + 1) % arr.length;
            }

            size--;
            return val;
        }

        public int peek() {
            if (size == 0) return -1;
            return arr[f];
        }

        public void Display() {
            if (size == 0) {
                System.out.println("Queue is empty");
                return;
            }

            int i = f;
            for (int cnt = 0; cnt < size; cnt++) {
                System.out.print(arr[i] + " ");
                i = (i + 1) % arr.length;
            }
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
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
        q.Display();
    }
}
