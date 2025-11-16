import java.util.Scanner;

public class Printignthesubsequencesumoofanarray {
    public static void sub(int[] arr, int inx, int sum) {
        if (inx >= arr.length) {
            System.out.println(sum);
            return;
        }
        sub(arr, inx + 1, sum + arr[inx]);
        sub(arr, inx + 1, sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sub(arr, 0, 0);
    }
}
