public class Arrayimplementationofstack {
    public static class Stack {
        int arr[] = new int[5];
        int size = 0;

        public void push(int x) {
            if (size == arr.length) {
                System.out.println("Stack Is Full..");
                return;
            }
            arr[size++] = x;
        }

        public int pop() {
            if (size == 0)
                return -1;
            int top = arr[size - 1];
            arr[size - 1] = 0;
            size--;
            return top;
        }

        public int Size() {
            return size;
        }

        public void display() {
            if (size == 0) {
                System.out.println("Stack Is Empty..");
                return;
            }
            for (int i = 0; i < size; i++) {
                System.out.println(arr[i]);
            }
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
        st.pop();
        System.out.println("Stack After POP:");
        st.display();
    }
}
