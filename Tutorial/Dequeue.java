import java.util.Deque;
import java.util.LinkedList;

public class Dequeue {
    public static void main(String[] args) {
        Deque<Integer> d = new LinkedList<>();
        d.add(10);
        d.add(20);
        d.addLast(30);
        d.addFirst(40);
        d.add(50);
        d.add(60);
        d.add(70);
        d.add(80);
        d.add(90);
        d.add(100);
        System.out.println(d);
    }
}
