import java.util.Scanner;

public class Cloningofanarraydeep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }
        int arr_1[] = arr.clone();
        arr_1[0] = 10;
        arr_1[1] = 20;
        System.out.println("Official Array:");
        for (int i = 0; i < 5; i++) {
            System.out.println(arr[i]);
        }
        System.out.println("Copyed Array:");
        for (int i = 0; i < 5; i++) {
            System.out.println(arr_1[i]);
        }
    }
}
