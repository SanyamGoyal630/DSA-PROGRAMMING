import java.util.Scanner;

public class Arraymanipulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index In An Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            boolean flag = true;
            for (int j = 0; j < n; j++) {
                if (i != j && arr[i] == arr[j]) {
                    flag = false;
                    break;
                }
            }
            if (flag == true) {
                System.out.println(arr[i]);
            }
        }
    }
}