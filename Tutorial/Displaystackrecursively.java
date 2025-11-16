import java.util.Stack;

public class Displaystackrecursively {
    public static void displayrec(Stack<Integer> s) {
        if (s.size() == 0)
            return;
        int top = s.pop();
        System.out.println(top);
        displayrec(s);
        s.push(top);
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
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
        displayrec(st);
        System.out.println(st);
    }
}
