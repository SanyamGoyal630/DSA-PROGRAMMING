import java.util.Scanner;

public class Generatespiralmatrixuptontimes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Total Number Of Indices:");
        int n = sc.nextInt();
        int arr[][] = new int[n][n];
        int telements = 0;
        int current = 1;
        int toprow = 0, bottomrow = n - 1, leftcolumn = 0, rightcolumn = n - 1;
        while (telements < n * n) {
            for (int i = leftcolumn; i <= rightcolumn && telements < n * n; i++) {
                arr[toprow][i] = current++;
                telements++;
            }
            toprow++;
            for (int j = toprow; j <= bottomrow && telements < n * n; j++) {
                arr[j][rightcolumn] = current++;
                telements++;
            }
            rightcolumn--;
            for (int k = rightcolumn; k >= leftcolumn && telements < n * n; k--) {
                arr[bottomrow][k] = current++;
                telements++;
            }
            bottomrow--;
            for (int q = bottomrow; q >= toprow && telements < n * n; q--) {
                arr[q][leftcolumn] = current++;
                telements++;
            }
            leftcolumn++;
        }
        System.out.println("The Spiral Matrix Are:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println(arr[i][j] + " ");
            }
        }
    }
}