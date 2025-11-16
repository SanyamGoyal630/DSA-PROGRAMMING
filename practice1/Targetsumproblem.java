import java.util.Scanner;

public class Targetsumproblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int count = 0;
        System.out.println("Enter The Targeted Value:");
        int target = sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    count++;
                }
            }
        }
        System.out.println("The Total Number Of Pair Having Value Equal To The Target:" + count);
    }
}