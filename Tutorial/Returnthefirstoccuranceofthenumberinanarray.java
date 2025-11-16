import java.util.Scanner;

public class Returnthefirstoccuranceofthenumberinanarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter  The Number:");
        int n = sc.nextInt();
        System.out.println("Enter The Element In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter The Targeted Element:");
        int x = sc.nextInt();
        int str = 0;
        int end = n - 1;
        int f = 0;
        while (str < end) {
            int mid = (str + end) / 2;
            if (x == arr[mid]) {
                f = mid;
                end = mid - 1;
            } else if (x < arr[mid]) {
                end = mid - 1;
            } else {
                str = mid + 1;
            }
        }
        System.out.println("The Final Index Is:" + f);
    }
}
