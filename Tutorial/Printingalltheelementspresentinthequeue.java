import java.util.LinkedList;
import java.util.Queue;

public class Printingalltheelementspresentinthequeue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Queue<Integer> q1 = new LinkedList<>();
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
        while (q.size() != 0) {
            q1.add(q.poll());
        }
        System.out.println(q1);
    }
}
