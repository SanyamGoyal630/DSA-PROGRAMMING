import java.util.Scanner;

public class Transposeofanmatrixwithoutusinganyextraarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First Index:");
        int n = sc.nextInt();
        System.out.println("Enter The Second Index:");
        int m = sc.nextInt();
        int arr[][] = new int[n][m];
        System.out.println("Enter The Element In The Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("The Transposed Matrix Are:");
        for (int i = 0; i < m; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
