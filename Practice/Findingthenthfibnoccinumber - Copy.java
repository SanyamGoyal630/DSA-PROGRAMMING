import java.util.Scanner;

public class Findingthenthfibnoccinumber {
    public static int fib(int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        int ans = fib(n - 2) + fib(n - 1);
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Number Of Fibnocci:");
        int n = sc.nextInt();
        int f = fib(n);
        System.out.println(f);
        // using the for loop
        for (int i = 0; i < n; i++) {
            int f1 = fib(i);
            System.out.println(f1);
        }
    }
}
