import java.util.Scanner;

public class Sufficsumofanarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        int suff[] = new int[n];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        suff[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = arr[i] + suff[i + 1];
        }
        for (int i = 0; i < n; i++) {
            System.out.println(suff[i]);
        }
    }
}