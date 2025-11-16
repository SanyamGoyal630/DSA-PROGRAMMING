import java.util.Scanner;

public class Copyingofanarray {
    public static void print(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[10];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("This Is An Official Array:");
        print(arr);
        int arr_2[] = new int[arr.length];
        System.out.println("This Is An Copied Array:");
        for (int i = 0; i < 10; i++) {
            arr_2[i] = arr[i];
        }
        print(arr_2);
    }
}
