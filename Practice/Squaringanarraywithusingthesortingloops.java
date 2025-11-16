import java.util.Scanner;

public class Squaringanarraywithusingthesortingloops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index:");
        int n = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[] = new int[n];
        int temp[] = new int[n];
        int str = 0;
        int last = n - 1;
        int j = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        while (str <= last) {
            if (Math.abs(arr[str]) < Math.abs(arr[last])) {
                temp[j++] = arr[str] * arr[str];
                str++;
            } else {
                temp[j++] = arr[last] * arr[last];
                last--;
            }
        }
        System.out.println("The Sorted Squared Array:");
        for (int i = n - 1; i >= 0; i--) {
            System.out.println(temp[i]);
        }
    }
}