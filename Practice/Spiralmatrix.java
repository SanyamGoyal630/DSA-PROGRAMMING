import java.util.Scanner;

public class Spiralmatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First Index Of An Matrix:");
        int n = sc.nextInt();
        System.out.println("Enter The Second Index Of An Matrix:");
        int m = sc.nextInt();
        int arr[][] = new int[n][m];
        System.out.println("Enter The Elements In An Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int toprow = 0, bottomrow = n - 1, leftcolumn = 0, rightcolumn = m - 1;
        int telements = 0;
        while (telements < n * m) {
            for (int i = leftcolumn; i <= rightcolumn && telements < n * m; i++) {
                System.out.print(arr[toprow][i] + " ");
                telements++;
            }
            toprow++;
            for (int j = toprow; j <= bottomrow && telements < n * m; j++) {
                System.out.print(arr[j][rightcolumn] + " ");
                telements++;
            }
            rightcolumn--;
            for (int k = rightcolumn; k >= leftcolumn && telements < n * m; k--) {
                System.out.print(arr[bottomrow][k] + " ");
                telements++;
            }
            bottomrow--;
            for (int q = bottomrow; q >= toprow && telements < n * m; q--) {
                System.out.print(arr[q][leftcolumn]);
                telements++;
            }
            leftcolumn++;
        }
    }
}