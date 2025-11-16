import java.util.Scanner;

public class Binarysearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Element In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter The Targeted Element:");
        int target = sc.nextInt();
        int str = 0;
        int end = n - 1;
        int ans = 0;
        while (str <= end) {
            int mid = (end + str) / 2;
            if (target == arr[mid]) {
                ans = mid;
                break;
            } else if (target < arr[mid]) {
                end = mid - 1;
            } else {
                str = mid + 1;
            }
        }
        System.out.println("The Index Of The Array Is:" + ans);
    }
}
