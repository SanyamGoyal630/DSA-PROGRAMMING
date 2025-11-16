import java.util.Scanner;

public class Spiralmatrixs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Matrix:");
        int n = sc.nextInt();
        System.out.println("Enter The Second Index:");
        int m = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[][] = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int toprow = 0;
        int bottomrow = n - 1;
        int leftcol = 0;
        int rightcol = m - 1;
        int totalele = 0;
        System.out.println("The Spiral Matrix Are:");
        while (totalele != n * m) {
            for (int i = leftcol; i <= rightcol; i++) {
                System.out.println(arr[toprow][i]);
                totalele++;
            }
            toprow++;
            for (int j = toprow; j <= bottomrow; j++) {
                System.out.println(arr[j][rightcol]);
                totalele++;
            }
            rightcol--;
            for (int k = rightcol; k >= leftcol; k--) {
                System.out.println(arr[bottomrow][k]);
                totalele++;
            }
            bottomrow--;
            for (int q = bottomrow; q >= toprow; q--) {
                System.out.println(arr[q][leftcol]);
                totalele++;
            }
            leftcol++;
        }
    }
}