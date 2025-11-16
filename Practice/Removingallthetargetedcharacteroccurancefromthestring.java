import java.util.Scanner;

public class Removingallthetargetedcharacteroccurancefromthestring {
    public static String remove(String s, int inx) {
        if (inx == s.length()) {
            return " ";
        }
        String ans = remove(s, inx + 1);
        char curr = s.charAt(inx);
        if (s.charAt(inx) != 'a' && s.charAt(inx) != 'A') {
            return curr + ans;
        } else {
            return ans;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String:");
        String s = sc.nextLine();
        String f = remove(s, 0);
        System.out.println(f);
    }
}
