import java.util.Scanner;

public class Sortingofanarrayinnondecreasingorder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Element In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int str = 0;
        int end = n - 1;
        int ans[] = new int[n];
        int k = 0;
        while (str <= end) {
            if (Math.abs(arr[str]) > Math.abs(arr[end])) {
                ans[k++] = arr[str] * arr[str];
                str++;
            } else {
                ans[k++] = arr[end] * arr[end];
                end--;
            }
        }
        System.out.println("The Output Array Is:");
        for (int i = 0; i < n; i++) {
            System.out.println(ans[i]);
        }
    }
}
