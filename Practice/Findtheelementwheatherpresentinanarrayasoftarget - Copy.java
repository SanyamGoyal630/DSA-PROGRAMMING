import java.util.Scanner;

public class Findtheelementwheatherpresentinanarrayasoftarget {
    public static boolean find(int arr[], int inx, int target) {
        if (inx == arr.length) {
            return false;
        }
        if (arr[inx] == target) {
            return true;
        }
        return find(arr, inx + 1, target);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter The Element In An Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter The Target Elements:");
        int target = sc.nextInt();
        boolean flag = find(arr, 0, target);
        if (flag == true) {
            System.out.println("Element Found");
        } else
            System.out.println("Not Found");
    }
}