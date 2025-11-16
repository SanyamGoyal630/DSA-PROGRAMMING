import java.util.Scanner;

public class Recursion {
    // public static void print(int n) {
    // if (n == 0) {
    // return;
    // }
    // print(n - 1);
    // System.out.println(n);
    // }

    public static void print_1(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        print_1(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Total Number Of Terms:");
        int n = sc.nextInt();
        // print(n);
        print_1(n);
    }
}
