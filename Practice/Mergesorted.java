import java.util.Scanner;

public void merge(int arr[], int l, int mid, int r) {
    int n1 = mid - l + 1;
    int n2 = r - mid;
    int left[] = new int[n1];
    int right[] = new int[n2];
    int i, j, k;
    for (i = 0; i < n1; i++)
        left[i] = arr[l + i];
    for (j = 0; j < n2; j++)
        right[j] = arr[mid + 1 + j];
    i = 0;
    j = 0;
    k = l;
    while (i < n1 && j < n2) {
        if (left[i] < right[j]) {
            arr[k++] = left[i];
            i++;
        } else {
            arr[k++] = right[j];
            j++;
        }
        while (i < n1)
            arr[k++] = left[i++];
        while (j < n2)
            arr[k++] = right[j++];
    }
}

public void mergesort(int arr[], int l, int r) {
    int mid = l + (r - l) / 2;
    if (l >= r)
        return;
    mergesort(arr, 0, mid);
    mergesort(arr, mid + 1, r);
    merge(arr, l, mid, r);
}

public class Mergesorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index:");
        int n = sc.nextInt();
        System.out.println("Enter The Element In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        mergesort(arr, 0, n - 1);
    }
}