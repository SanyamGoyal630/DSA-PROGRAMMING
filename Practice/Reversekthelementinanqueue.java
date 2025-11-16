import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Reversekthelementinanqueue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Stack<Integer> s = new Stack<>();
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
        while (q.size() > 0) {
            s.push(q.poll());
        }
        while (s.size() > 0) {
            q.add(s.pop());
        }
        System.out.println(q);
    }
}
