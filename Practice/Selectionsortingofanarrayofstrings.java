import java.util.Scanner;

public class Selectionsortingofanarrayofstrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Number:");
        int n = sc.nextInt();
        System.out.println("Enter The Element In An Array Of String:");
        String arr[] = new String[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLine();
        }
        for (int i = 0; i < n; i++) {
            int mininx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].compareTo(arr[mininx]) < 0) {
                    mininx = j;
                }
            }
            String temp = arr[i];
            arr[i] = arr[mininx];
            arr[mininx] = temp;
        }
        System.out.println("The Sorted Array Of String:"); 
        for (String i : arr) {
            System.out.println(i);
        }
    }
}
