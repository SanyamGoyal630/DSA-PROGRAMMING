import java.util.Scanner;

public class Transposeofanmatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First Index Of An Matrix:");
        int n = sc.nextInt();
        System.out.println("Enter The Second Index Of An Matrix:");
        int m = sc.nextInt();
        int arr[][] = new int[n][m];
        System.out.println("Enter The Element In An Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int trans[][] = new int[m][n];
        System.out.println("The Transpose Of An Matrix Are:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                trans[i][j] = arr[j][i];
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(trans[i][j] + " ");
            }
            System.out.println();
        }
    }
}
