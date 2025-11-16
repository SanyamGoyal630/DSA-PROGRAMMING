import java.util.Scanner;

public class Sortinganbinaryarraywithusinganextraspace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int str = 0;
        int last = n - 1;
        while (str < last) {
            if (arr[str] == 1 && arr[last] == 0) {
                int temp = arr[str];
                arr[str] = arr[last];
                arr[last] = temp;
                str++;
                last--;
            } else {
                if (arr[str] == 0)
                    str++;
                if (arr[last] == 1)
                    last--;
            }
        }
        System.out.println("The Sorted Array Is:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}
