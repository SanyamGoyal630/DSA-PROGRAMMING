import java.util.Scanner;

public class Closessquarerootofannumber {
    public static int search(int x, int str, int end) {
        int ans = 0;
        while (str < end) {
            int mid = str + (end - str) / 2;
            int val = mid * mid;
            if (val == x) {
                return mid;
            } else if (x < val) {
                end = mid - 1;
            } else
                str = mid + 1;
            ans = mid;
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Target Element:");
        int n = sc.nextInt();
        int str = 0;
        int end = n;
        int f = search(n, str, end);
        System.out.println(f);
    }
}
