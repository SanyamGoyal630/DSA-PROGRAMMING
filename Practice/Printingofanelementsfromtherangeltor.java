import java.util.Scanner;

public class Printingofanelementsfromtherangeltor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 1; i < n; i++) {
            arr[i] = arr[i] + arr[i - 1];
        }
        System.out.println("Enter The Total Number Of Queues:");
        int q = sc.nextInt();
        while (q-- > 0) {
            System.out.println("Enter The First Index:");
            int l = sc.nextInt();
            System.out.println("Enter The Second Index:");
            int r = sc.nextInt();
            if()
            int sum = arr[r] - arr[l - 1];
            System.out.println("The Sum Of The Elements Are:" + sum);
        }
    }
}
