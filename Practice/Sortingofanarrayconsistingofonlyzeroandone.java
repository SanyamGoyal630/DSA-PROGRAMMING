import java.util.Scanner;

public class Sortingofanarrayconsistingofonlyzeroandone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int j = 0;
        int temp[] = new int[n];
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                temp[j++] = arr[i];
            }
        }
        while (j < n) {
            temp[j++] = 1;
        }
        for (int i = 0; i < n; i++) {
            System.out.println(temp[i]);
        }
    }
}