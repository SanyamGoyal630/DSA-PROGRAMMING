import java.util.Scanner;

public class Findingalltheindexeswhichisequaltothetarget {
    public static void find(int[] arr, int inx, int target) {
        if (inx == arr.length) {
            return;
        }
        if (arr[inx] == target) {
            System.out.println(inx);
        }
        find(arr, inx + 1, target);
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
        System.out.println("Enter The Target Element:");
        int target = sc.nextInt();
        find(arr, 0, target);
    }
}
