public class Arrayimplementationusinganqueue {
    public static class queue {
        int arr[] = new int[100];
        int f = -1;
        int r = -1;
        int size = 0;

        public void add(int val) {
            if (r == arr.length - 1) {
                System.out.print("The Queue Is Full..");
                return;
            }
            if (f == -1) {
                f = r = 0;
                arr[0] = val;
            } else {
                arr[++r] = val;
            }
            size++;
        }

        public int remove() {
            if (size == 0) {
                System.out.print("The Queue Is Empty..");
                return -1;
            }
            f++;
            size--;
            return arr[f - 1];
        }

        public int peek() {
            return arr[f];
        }

        public int Size() {
            return size;
        }

        public void display() {
            if (size == 0) {
                System.out.println("Queue is Empty..");
                return;
            }
            for (int i = f; i <= r; i++) {
                System.out.println(arr[i]);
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
        System.out.println("Removal Of An Element.." + q.remove());
        System.out.println("The Size Of An Array.." + q.Size());
        System.out.print("The Peek Element:" + q.peek());
    }
}