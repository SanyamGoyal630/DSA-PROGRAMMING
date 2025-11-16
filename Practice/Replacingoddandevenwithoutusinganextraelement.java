import java.util.Scanner;

public class Replacingoddandevenwithoutusinganextraelement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        int str = 0;
        int last = n - 1;
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        while (str < last) {
            if (arr[str] % 2 != 0 && arr[last] % 2 == 0) {
                int temp = arr[str];
                arr[str] = arr[last];
                arr[last] = temp;
                str++;
                last--;
            } else {
                if (arr[str] % 2 == 0)
                    str++;
                if (arr[last] % 2 != 0)
                    last--;
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}
