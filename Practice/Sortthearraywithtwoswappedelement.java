import java.util.Scanner;

public class Sortthearraywithtwoswappedelement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        if(n<=1){
            return;
        }
        for (int i = 1; i < n; i++) {
            if (arr[i] < arr[i - 1]) {
                int temp = arr[i];
                arr[i] = arr[i - 1];
                arr[i - 1] = temp;
            }
        }
        System.out.println("The Sorted Array Are:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}