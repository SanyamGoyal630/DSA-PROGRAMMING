import java.util.ArrayList;
import java.util.Scanner;

public class Returnthearraylistasanindexinanarray {
    public static ArrayList<Integer> al(int[] arr, int inx, int target) {
        if (inx == arr.length) {
            return new ArrayList<Integer>();
        }
        ArrayList<Integer> al = new ArrayList<>();
        if (arr[inx] == target) {
            al.add(inx);
        }
        ArrayList<Integer> sans = al(arr, inx + 1, target);
        al.addAll(sans);
        return al;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter The Target Element:");
        int target = sc.nextInt();
        ArrayList<Integer> f = al(arr, 0, target);
        System.out.println(f);
    }
}
