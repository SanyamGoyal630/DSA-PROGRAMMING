import java.util.Scanner;

public class Sprilingofanmatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First Index Of Matrix:");
        int n = sc.nextInt();
        System.out.println("Enter The Second Index Of The Matrix:");
        int m = sc.nextInt();
        System.out.println("Enter The Elements In An Matrix:");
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
        int totalelement = 0;
        while (totalelement < n * m) {
            for (int i = leftcol; i <= rightcol && totalelement < n * m; i++) {
                System.out.print(arr[toprow][i] + " ");
                totalelement++;
            }
            toprow++;
            for (int j = toprow; j <= bottomrow && totalelement < n * m; j++) {
                System.out.print(arr[j][rightcol] + " ");
                totalelement++;
            }
            rightcol--;
            for (int k = rightcol; k >= leftcol && totalelement < n * m; k--) {
                System.out.print(arr[bottomrow][k]);
                totalelement++;
            }
            bottomrow--;
            for (int q = bottomrow; q >= toprow && totalelement < n * m; q--) {
                System.out.print(arr[q][leftcol]);
                totalelement++;
            }
            leftcol++;
        }
    }
}
