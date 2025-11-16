import java.util.Scanner;

public class Maximumelementinanarray {
    public static int maxe(int arr[], int inx) {
        if (inx == arr.length - 1) {
            return arr[inx];
        }
        int ans = maxe(arr, inx + 1);
        return Math.max(arr[inx], ans);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index:");
        int n = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int f = maxe(arr, 0);
        System.out.println(f);
    }
}
