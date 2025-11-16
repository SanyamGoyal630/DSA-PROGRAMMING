import java.util.Scanner;

public class Countingthenumberofdigitusingtherecursion {
    public static int count(int n) {
        if (n >= 0 && n <= 9) {
            return 1;
        }
        return 1 + count(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Number:");
        int n = sc.nextInt();
        int f = count(n);
        System.out.println(f);
    }
}
