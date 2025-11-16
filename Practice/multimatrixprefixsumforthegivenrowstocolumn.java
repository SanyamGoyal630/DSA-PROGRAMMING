import java.util.Scanner;

public class multimatrixprefixsumforthegivenrowstocolumn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Total Number Of Rows");
        int n = sc.nextInt();
        System.out.println("Enter The Total Number of Columns");
        int m = sc.nextInt();
        int arr[][] = new int[n][m];
        System.out.println("Enter The First Row:");
        int l1 = sc.nextInt();
        System.out.println("Enter The Second Row:");
        int l2 = sc.nextInt();
        System.out.println("Enter The First Column:");
        int r1 = sc.nextInt();
        System.out.println("Enter The Second Column:");
        int r2 = sc.nextInt();
        System.out.println("Enter The Elements In The Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int sum = 0;
        for (int i = l1; i <= l2; i++) {
            for (int j = r1; j <= r2; j++) {
                sum += arr[i][j];
            }
        }
        System.out.println("The Sum Of The Matrix Are:" + sum);
    }
}