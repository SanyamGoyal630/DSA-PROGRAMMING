import java.util.Stack;

public class Copingancontentofonestacktootherinthesameorder {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        Stack<Integer> rt = new Stack<>();
        Stack<Integer> gt = new Stack<>();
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
        System.out.println(st);
        while (st.size() != 0) {
            rt.push(st.pop());
        }
        while (rt.size() != 0) {
            gt.push(rt.pop());
        }
        System.out.println(gt);
    }
}
