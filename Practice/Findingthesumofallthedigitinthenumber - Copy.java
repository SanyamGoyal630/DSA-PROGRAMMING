import java.util.Scanner;

public class Findingthesumofallthedigitinthenumber {
    public static int sum(int n) {
        if (n >= 0 && n <= 9) {
            return n;
        }
        int ans = sum(n / 10) + n % 10;
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The Number Integer:");
        int n = sc.nextInt();
        int f = sum(n);
        System.out.println(f);
    }
}