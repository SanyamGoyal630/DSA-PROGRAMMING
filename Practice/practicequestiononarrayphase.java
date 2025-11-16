import java.util.Scanner;

public class practicequestiononarrayphase {
    public static void main(String[] args) {
        // Kth smallest and largest as the value of k is 2
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        int secondmax = Integer.MIN_VALUE;
        int secondmin = Integer.MAX_VALUE;
        for (int j = 0; j < n; j++) {
            if (arr[j] < secondmin && secondmin != min) {
                secondmin = arr[j];
            }
            if (arr[j] > secondmax && secondmax != max) {
                secondmax = arr[j];
            }
        }
        int arr_1[] = new int[2];
        arr_1[0] = secondmin;
        arr_1[1] = secondmax;
        System.out.println(arr_1[0]);
        System.out.println(arr_1[1]);
    }
}
