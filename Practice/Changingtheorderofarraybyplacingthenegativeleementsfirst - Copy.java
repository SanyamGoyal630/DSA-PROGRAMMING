import java.util.Scanner;

public class Changingtheorderofarraybyplacingthenegativeleementsfirst {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int first = 0;
        int last = n - 1;
        while (first < last) {
            if (arr[first] > 0 && arr[last] < 0) {
                int temp = arr[first];
                arr[first] = arr[last];
                arr[last] = temp;
                first++;
                last--;
            } else if (arr[first] < 0) {
                first++;
            } else {
                last--;
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}
