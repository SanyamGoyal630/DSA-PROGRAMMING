import java.util.Scanner;

public class Takinginputofanarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[20];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < 20; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < 20; i++) {
            System.out.println(arr[i]);
        }
    }
}