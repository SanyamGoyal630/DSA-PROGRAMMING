import java.util.Scanner;

public class Returnthesubsequencesofanstring {
    public static String sub(String s) {
        if (s.length() == 0) {
            return " ";
        }
        char curr = s.charAt(0);
        String sans = sub(s.substring(1));
        String ans = curr + sans;
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String:");
        String s = sc.nextLine();
        String f = sub(s);
        System.out.println(f);
    }
}
