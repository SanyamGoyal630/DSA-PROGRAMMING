import java.util.Scanner;

public class Sumofallthelementsinanarray {
    public static int sum(int[] arr, int inx) {
        if (inx == arr.length) {
            return 0;
        }
        int sum1 = arr[inx] + sum(arr, inx + 1);
        return sum1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int f = sum(arr, 0);
        System.out.println(f);
    }
}
