import java.util.Scanner;

public class Recursioninbinarysearch {
    public static boolean search(int arr[], int target, int str, int end) {
        if (str > end) {
            return false;
        }
        int mid = end + (str / 2);
        if (arr[mid] == target) {
            return true;
        } else if (target < arr[mid]) {
            return search(arr, target, str, mid - 1);
        } else {
            return search(arr, target, mid + 1, end);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter The Targeted Elements:");
        int target = sc.nextInt();
        boolean flag = search(arr, target, 0, n - 1);
        System.out.println("The Output Is:" + flag);
    }
}
