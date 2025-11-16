import java.util.Scanner;

public class Lasttargetelement {
    public static void last(int[] arr, int inx, int target) {
        if (inx < 0) {
            return;
        }
        if (arr[inx] == target) {
            System.out.println(inx);
            return;
        }
        last(arr, inx - 1, target);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter The Array Element:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter The Target Element:");
        int target = sc.nextInt();
        last(arr, n - 1, target);
    }
}
