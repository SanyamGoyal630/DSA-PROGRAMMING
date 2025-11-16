import java.util.ArrayList;
import java.util.Collections;

public class ArrayListimp {
    public static void main(String[] args) {
        ArrayList<Integer> l = new ArrayList<>();
        l.add(10);
        l.add(20);
        l.add(30);
        l.add(40);
        l.add(50);
        l.add(60);
        System.out.println(l.get(0));
        for (int i = 0; i < l.size(); i++) {
            System.out.println(l.get(i));
        }
        l.addFirst(100);
        l.addLast(100);
        l.add(1, 100);
        l.remove(2);
        boolean b = l.contains(Integer.valueOf(10));
        for (int i = l.size() - 1; i >= 0; i--) {
            System.out.println(l.get(i));
        }
        System.out.println(b);
        System.out.println(l);
        ArrayList<String> l3 = new ArrayList<>();
        l3.add("Welcome");
        l3.add("To");
        l3.add("Physics ");
        l3.add("Wallah");
        Collections.sort(l3, Collections.reverseOrder());
        System.out.println(l3);
    }
}
