import java.util.Scanner;

public class Squaringofanelementsinanarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int temp[] = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            temp[j++] = arr[i] * arr[i];
        }
        for (int i = 0; i < n; i++) {
            for (int k = i; k < n; k++) {
                if (temp[i] > temp[k]) {
                    int tem = temp[i];
                    temp[i] = temp[k];
                    temp[k] = tem;
                }
            }
        }
        System.out.println("The Squared Array Are:");
        for (int i = 0; i < n; i++) {
            System.out.println(temp[i]);
        }
    }
}
