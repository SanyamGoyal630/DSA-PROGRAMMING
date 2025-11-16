import java.util.Scanner;

public class Rotatinganmatrixby90degree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First Index:");
        int n = sc.nextInt();
        System.out.println("Enter The Second Index:");
        int m = sc.nextInt();
        int arr[][] = new int[n][m];
        System.out.println("Enter The Elements To The Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        if (n == m) {
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < m; j++) {
                    int temp = arr[i][j];
                    arr[i][j] = arr[j][i];
                    arr[j][i] = temp;
                }
            }
            for (int i = 0; i < n; i++) {
                int str = 0;
                int end = arr.length - 1;
                int temp = arr[i][str];
                arr[i][str] = arr[i][end];
                arr[i][end] = temp;
                str++;
                end--;
            }
        } else {
            System.out.println("NOT POSSIBLE FOR THIS MATRIX:");
        }
        System.out.println("The Rotated Matrix Are:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
