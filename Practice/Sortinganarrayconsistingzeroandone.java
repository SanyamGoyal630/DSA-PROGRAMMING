import java.util.Scanner;

public class Sortinganarrayconsistingzeroandone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int str = 0;
        int end = n - 1;
        while (str < end) {
            if (arr[str] == 0) {
                str++;
            }
            if (arr[end] == 1) {
                end--;
            } else {
                int temp = arr[str];
                arr[str] = arr[end];
                arr[end] = temp;
                str++;
                end--;
            }
        }
        System.out.println("The Sorted Array Are:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}