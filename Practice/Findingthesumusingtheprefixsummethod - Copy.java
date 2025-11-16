import java.util.Scanner;

public class Findingthesumusingtheprefixsummethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Total Number Of Rows:");
        int n = sc.nextInt();
        System.out.println("Enter The Total Number Of Columns:");
        int m = sc.nextInt();
        int arr[][] = new int[n][m];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < m; j++) {
                arr[i][j] += arr[i][j - 1];
            }
        }
        int prefsum = 0;
        System.out.println("Enter The First Row:");
        int l1 = sc.nextInt();
        System.out.println("Enter The Second Row:");
        int l2 = sc.nextInt();
        System.out.println("Enter The First Column:");
        int r1 = sc.nextInt();
        System.out.println("Enter The Second Column:");
        int r2 = sc.nextInt();
        for (int i = l1; i <= l2; i++) {
            if (r1 >= 1 && r2 >= 1) {
                prefsum = arr[i][r2] - arr[i][r1 - 1];
            } else {
                prefsum += arr[i][r2];
                // or we can use prefsum+=arr[i][r1];
            }
        }
        System.out.println("The Sum Of The Given Index Are:" + prefsum);
    }
}
