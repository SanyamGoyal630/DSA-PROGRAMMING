import java.util.Scanner;

public class Rotatinganarraymatrixby90degree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Second Index Of An Array:");
        int m = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[][] = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            int k = 0;
            int q = n - 1;
            while (k < q) {
                int temp = arr[i][k];
                arr[i][k] = arr[i][q];
                arr[i][q] = temp;
                k++;
                q--;
            }
        }
        System.out.println("The Rotated Matrix Are:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println("");
        }
    }
}
