import java.util.Scanner;

public class Stringpalindromeusingrecursion {
    public static boolean pal(String s, int f, int l) {
        if (f >= l) {
            return true;
        }
        return (s.charAt(f) == s.charAt(l) && pal(s, f + 1, l - 1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String:");
        String s = sc.nextLine();
        boolean flag = pal(s, 0, s.length() - 1);
        if (flag == true) {
            System.out.println("The String Is Palindrome..");
        } else {
            System.out.println("The String Is Not An Palindrome..");
        }
    }
}
