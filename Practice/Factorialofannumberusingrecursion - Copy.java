import java.util.Scanner;

public class Factorialofannumberusingrecursion {
    public static int fact(int n) {
        if (n == 0) {
            return 1;
        }
        int ans = n * fact(n - 1);
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Factorial Number:");
        int n = sc.nextInt();
        int f = fact(n);
        System.out.println(f);
    }
}
