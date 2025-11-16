import java.util.Scanner;

public class Movinganoddnumberattheendandtheevenatstart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index:");
        int n = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int temp[] = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 0) {
                temp[j++] = arr[i];
            }
        }
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 != 0) {
                temp[j++] = arr[i];
            }
        }
        System.out.println("The Replaced Array:");
        for (int i = 0; i < n; i++) {
            System.out.println(temp[i]);
        }
    }
}
