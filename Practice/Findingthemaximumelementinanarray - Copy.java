import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Findingthemaximumelementinanarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index:");
        int n = sc.nextInt();
        System.out.println("Enter The Element In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Map<Integer, Integer> mp = new HashMap<>();
        for (int el : arr) {
            if (!mp.containsKey(el)) {
                mp.put(el, 1);
            } else {
                mp.put(el, mp.get(el) + 1);
            }
        }
        int maxval = -1;
        int maxkey = -1;
        for (var e : mp.entrySet()) {
            if (e.getValue() > maxval) {
                maxval = e.getValue();
                maxkey = e.getKey();
            }
        }
        System.out.println("The Maximum Value Is:" + maxkey);
    }
}
