import java.util.Scanner;

public class Additionoftwomultidimensionalarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of First Matrix:");
        int n = sc.nextInt();
        System.out.println("Enter The Index Of Seconde Matrix:");
        int m = sc.nextInt();
        int arr[][] = new int[n][m];
        int arr_1[][] = new int[n][m];
        int sum[][] = new int[n][m];
        System.out.println("Enter The Elements In First Array:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter The Elements In Second Array:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr_1[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sum[i][j] = arr[i][j] + arr_1[i][j];
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.println(sum[i][j]);
            }
        }
    }
}
