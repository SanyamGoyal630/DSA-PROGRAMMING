import java.util.Scanner;

public class Printingtthereverseofanatring {
    public static String rev(String s, int inx) {
        if (inx < 0) {
            return "";
        }
        String ans = rev(s, inx - 1);
        char curr = s.charAt(inx);
        return curr + ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String:");
        String s = sc.nextLine();
        String f = rev(s, s.length()-1);
        System.out.println(f);
    }
}
