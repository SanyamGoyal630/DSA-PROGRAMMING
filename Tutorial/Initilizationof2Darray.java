import java.util.Scanner;

public class Initilizationof2Darray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First Index:");
        int n = sc.nextInt();
        System.out.println("Enter The Second Index:");
        int m = sc.nextInt();
        int arr[][] = new int[n][m];
        System.out.println("Enter The Elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("The Two Dimensional Array Are:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.println(arr[i][j]);
            }
        }
    }
}
