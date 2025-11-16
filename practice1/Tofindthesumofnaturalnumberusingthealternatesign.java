import java.util.Scanner;

public class Tofindthesumofnaturalnumberusingthealternatesign {
    public static int sum(int n) {
        if (n == 0) {
            return 0;
        }
        if (n % 2 == 0) {
            return sum(n - 1) - n;
        } else {
            return sum(n - 1) + n;z
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Number:");
        int n = sc.nextInt();
        int f = sum(n);
        System.out.println(f);
    }
}
