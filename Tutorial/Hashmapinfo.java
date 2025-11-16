import java.util.HashMap;
import java.util.Map;

public class Hashmapinfo {
    public static void main(String[] args) {
        Map<String, Integer> mp = new HashMap<>();
        mp.put("XYZ", 10);
        mp.put("QWE", 20);
        mp.put("ASD", 30);
        mp.put("WER", 40);
        mp.put("FGH", 50);
        System.out.println(mp.get("XYZ"));
        System.out.println(mp.get("QWE"));
        System.out.println(mp.remove("XYZ"));
        System.out.println(mp.containsKey("QWE"));
        System.out.println(mp.keySet());
        System.out.println(mp.values());
        System.out.println(mp.entrySet());
        for (String k : mp.keySet()) {
            System.out.println(mp.get(k));
        }
    }
}
