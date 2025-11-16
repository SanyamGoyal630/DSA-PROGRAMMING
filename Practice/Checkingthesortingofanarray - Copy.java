import java.util.Scanner;

public class Checkingthesortingofanarray {
    public static boolean sort(int arr[], int inx) {
        if (inx == arr.length) {
            return false;
        }
        if (arr[inx] < arr[inx + 1]) {
            return true;
        }
        return sort(arr, inx + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter The Array Element:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        boolean ans = sort(arr, 0);
        if (ans == true) {
            System.out.println("True");
        } else
            System.out.println("False");
    }
}
