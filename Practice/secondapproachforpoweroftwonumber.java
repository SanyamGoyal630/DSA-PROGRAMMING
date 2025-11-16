import java.util.Scanner;

public class secondapproachforpoweroftwonumber {
    public static int power(int n, int m) {
        if (m == 0) {
            return 1;
        }
        int ans = 0;
        if (m % 2 == 0) {
            ans = power(n, m / 2) * power(n, m / 2);
        } else {
            ans = n * power(n, m / 2) * power(n, m / 2);
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First Number:");
        int n = sc.nextInt();
        System.out.println("Enter The Second Number:");
        int m = sc.nextInt();
        int f = power(n, m);
        System.out.println(f);
    }
}
