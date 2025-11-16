import java.util.Stack;

public class Pushatbottomstack {
    public static void PushAtBottom(Stack<Integer> s, int x) {
        if (s.size() == 0) {
            s.push(x);
            return;
        }
        int top = s.pop();
        PushAtBottom(s, x);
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
        PushAtBottom(st, 110);
        System.out.println(st);
    }
}
