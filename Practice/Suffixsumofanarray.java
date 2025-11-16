import java.util.Scanner;

public class Suffixsumofanarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index In An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = n - 2; i >= 0; i--) {
            arr[i] = arr[i] + arr[i + 1];
        }
        System.out.println("The Suffix Sum Of An Array Are:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}
