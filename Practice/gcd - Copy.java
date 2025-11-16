import java.util.Scanner;

public class gcd {
    public static int gc(int n, int m) {
        if (m == 0) {
            return n;
        }
        return gc(m, n % m);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First Number:");
        int n = sc.nextInt();
        System.out.println("Enter The Second Number:");
        int m = sc.nextInt();
        int ans = gc(n, m);
        System.out.println(ans);
    }
}
