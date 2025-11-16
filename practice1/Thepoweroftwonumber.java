import java.util.Scanner;

public class Thepoweroftwonumber {
    public static int power(int n, int m) {
        if (m == 0) {
            return 1;
        }
        int ans = n * power(n, m - 1);
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Number:");
        int n = sc.nextInt();
        System.out.println("Enter The Number For The Power:");
        int m = sc.nextInt();
        int f = power(n, m);
        System.out.println(f);
    }
}
