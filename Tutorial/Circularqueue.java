public class Circularqueue {
    public static class cqueue {
        int f = -1;
        int r = -1;
        int size = 0;
        int arr[] = new int[10];

        public void add(int val) throws Exception {
            if (size == arr.length) {
                throw new Exception("Queue Is Full..");
            } else if (size == 0) {
                f = r = 0;
                arr[0] = val;
            } else if (r < arr.length - 1) {
                arr[++r] = val;
            } else if (r == arr.length - 1) {
                r = 0;
                arr[0] = val;
            }
            size++;
        }

        public int remove() throws Exception {
            if (size == 0) {
                throw new Exception("Queue Is Empty..");
            } else {
                int val = arr[f];
                f++;
                size--;
                return val;
            }
        }

        public int peek() throws Exception {
            if (size == 0) {
                throw new Exception("Queue Is Empty..");
            } else {
                return arr[f];
            }
        }

        public void display() {
            if (size == 0) {
                System.out.println("Queue Is Empty..");
                return;
            } else if (f <= r) {
                for (int i = f; i <= r; i++) {
                    System.out.println(arr[i]);
                }
            } else {
                for (int i = f; i < arr.length; i++) {
                    System.out.println(arr[i]);
                }
                for (int i = 0; i <= r; i++) {
                    System.out.println(arr[i]);
                }
            }
        }
    }

    public static void main(String[] args) throws Exception {
        cqueue cq = new cqueue();
        cq.add(10);
        cq.add(20);
        cq.add(30);
        cq.add(40);
        cq.add(50);
        cq.add(60);
        cq.add(70);
        cq.add(80);
        cq.add(90);
        cq.add(100);
        cq.display();
        cq.remove();
        cq.display();
    }
}
