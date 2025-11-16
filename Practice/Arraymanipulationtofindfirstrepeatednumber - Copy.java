import java.util.Scanner;

public class Arraymanipulationtofindfirstrepeatednumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int ans = 0;
        for (int i = 0; i < n; i++) {
            boolean flag = false;
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    flag = true;
                    ans = arr[i];
                }
            }
            if (flag) {
                break;
            }
        }
        System.out.println("The First Repeated Element Is:" + ans);
    }
}
