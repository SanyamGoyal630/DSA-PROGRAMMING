import java.util.Scanner;;

public class Sortingofoddandevenbyreplacingthereposition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Element In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int str = 0;
        int end = n - 1;
        while (str < end) {
            if (arr[str] % 2 == 0) {
                str++;
            }
            if (arr[end] % 2 != 0) {
                end--;
            } else {
                int temp = arr[str];
                arr[str] = arr[end];
                arr[end] = temp;
            }
        }
        System.out.println("The Arranged Array Are:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}
