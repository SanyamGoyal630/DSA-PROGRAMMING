import java.util.Scanner;

public class Returnthesubsequenceofanarrayanditssum {
    public static int sub(int[] arr, int inx) {
        if (inx < 0) {
            return 0;
        }
        int sum = 0;
        sum += sub(arr, inx - 1);
        System.out.println(arr[inx]);
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index:");
        int n = sc.nextInt();
        System.out.println("Enter The Index In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int f = sub(arr, n);
        System.out.println(f);
    }
}
