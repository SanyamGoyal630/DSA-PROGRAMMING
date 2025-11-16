import java.util.Scanner;

public class Practicequestionofarrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // calculate the sum
        int arr[] = { 1, 5, 3 };
        int len = arr.length;
        int sum = 0;
        for (int i = 0; i < len; i++) {
            sum += arr[i];
        }
        System.out.println("The Sum Is:" + sum);
        // maximum value in the given array
        int arr1[] = { 1, 5, 3 };
        int max = Integer.MIN_VALUE;
        int len1 = arr1.length;
        for (int i = 0; i < len1; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println(max);
        // Searching of the given element in an array
        int arr2[] = { 10, 20, 30, 40, 50 };
        int target = 10;
        int len2 = arr2.length;
        int ans = -1;
        for (int i = 0; i < len2; i++) {
            if (arr2[i] == target) {
                ans = i;
            }
        }
        System.out.println(ans);
        // count the occurance of an number x
        int x = 20;
        int count = 0;
        int arr_1[] = new int[5];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < 5; i++) {
            arr_1[i] = sc.nextInt();
        }
        for (int j = 0; j < 5; j++) {
            if (arr_1[j] == x) {
                count++;
            }
        }
        System.out.println("The Total Number Of Occurance:" + count);
        // last occurance of an number
        int last_index = -1;
        for (int i = 0; i < 5; i++) {
            if (arr_1[i] == x) {
                last_index = i;
            }
        }
        System.out.println("The Last Index Of An Target Is:" + last_index);
        // Number greater than x
        int G_count = 0;
        for (int i = 0; i < 5; i++) {
            if (arr_1[i] > x) {
                G_count++;
            }
        }
        System.out.println("Strickly Count Of An Target Is:" + G_count);
        // Checking if array is sorted or not
        int arr_3[] = new int[5];
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < n; i++) {
            arr_3[i] = sc.nextInt();
        }
        boolean flag = true;
        for (int j = 1; j < n; j++) {
            if (arr_3[j] < arr_3[j - 1]) {
                flag = false;
            }
        }
        if (flag == true) {
            System.out.println("Array Is Sorted..");
        } else {
            System.out.println("Array Is Not Sorted..");
        }
        // Smallest and the Largest Element in an array
        System.out.println("Enter The Index Of An Array:");
        int m = sc.nextInt();
        int arr_4[] = new int[m];
        System.out.println("Enter The Elements In An Array:");
        for (int i = 0; i < m; i++) {
            arr_4[i] = sc.nextInt();
        }
        int arr_5[] = new int[2];
        int min = Integer.MAX_VALUE;
        int max1 = Integer.MIN_VALUE;
        for (int i = 0; i < m; i++) {
            if (arr_4[i] < min) {
                min = arr_4[i];
            }
            if (arr_4[i] > max) {
                max = arr_4[i];
            }
        }
        arr_5[0] = min;
        arr_5[1] = max;
        System.out.println("The Max. and Min. Element Array Are:");
        System.out.println(arr_5[0]);
        System.out.println(arr_5[1]);
    }
}
