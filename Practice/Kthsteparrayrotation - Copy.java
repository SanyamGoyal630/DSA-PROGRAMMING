import java.util.Scanner;

public class Kthsteparrayrotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int ans[] = new int[n];
        int j = 0;
        System.out.println("Enter The Step For Rotation:");
        int k = sc.nextInt();
        for (int i = n - k; i < n; i++) {
            ans[j++] = arr[i];
        }
        for (int q = 0; q <= n - k - 1; q++) {
            ans[j++] = arr[q];
        }
        for (int i = 0; i < n; i++) {
            System.out.println(ans[i]);
        }
    }
}