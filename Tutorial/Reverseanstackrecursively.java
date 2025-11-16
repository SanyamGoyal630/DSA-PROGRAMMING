import java.util.Stack;

public class Reverseanstackrecursively {
    public static void rev(Stack<Integer> s) {
        if (s.size() == 0)
            return;
        int temp = s.pop();
        System.out.println(temp);
        rev(s);
        s.push(temp);
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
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
        rev(s);
    }
}
