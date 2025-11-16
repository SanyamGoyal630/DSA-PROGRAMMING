import java.util.Scanner;

public class Printingthekthmultipleofannumber {
    public static void mul(int n, int k) {
        if (k == 1) {
            System.out.println(n);
            return;
        }
        mul(n, k - 1);
        System.out.println(n * k);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Number:");
        int n = sc.nextInt();
        System.out.println("Enter The Kth Multiple:");
        int k = sc.nextInt();
        System.out.println("The Multiples Are:");
        mul(n, k);
    }
}