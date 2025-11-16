import java.util.Scanner;

public class Reversepowerofagivennumber {
    public static int rev(int n, int r) {
        if (n == 0) {
            return r;
        }
        int last = n % 10;
        return rev(n / 10, r * 10 + last);
    }

    public static long mul(long n, long m) {
        if (m == 0) {
            return 1;
        }
        long ans = n * mul(n, m - 1);
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Number:");
        int n = sc.nextInt();
        int f = rev(n, 0);
        System.out.println(f);
        long f1 = mul(n, f);
        System.out.println(f1);
    }
}
