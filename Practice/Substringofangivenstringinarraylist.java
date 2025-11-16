import java.util.ArrayList;
import java.util.Scanner;

public class Substringofangivenstringinarraylist {
    public static ArrayList<String> sub(String s) {
        ArrayList<String> ans = new ArrayList<>();
        if (s.length() == 0) {
            ans.add(" ");
            return ans;
        }
        char curr = s.charAt(0);
        ArrayList<String> sans = sub(s.substring(1));
        for (String ss : sans) {
            ans.add(ss);
            ans.add(curr + ss);
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String:");
        String s = sc.nextLine();
        ArrayList<String> f = sub(s);
        System.out.println(f);
    }
}