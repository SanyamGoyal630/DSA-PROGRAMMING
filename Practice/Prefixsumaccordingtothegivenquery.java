import java.util.Scanner;

public class Prefixsumaccordingtothegivenquery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 1; i < n; i++) {
            arr[i] = arr[i] + arr[i - 1];
        }
        System.out.println("Enter The Query:");
        int q = sc.nextInt();
        while (q > 0) {
            System.out.println("Enter The First Number For The Range:");
            int l = sc.nextInt();
            System.out.println("Enter The Second Number For The Range:");
            int r = sc.nextInt();
            int ans = 0;
            if (l == 0) {
                ans = arr[r];
            } else {
                ans = arr[r] - arr[l - 1];
            }
            System.out.println(ans);
            q--;
        }
    }
}