public class Quicksorted {
    public static int partition(int arr[], int l, int r) {
        int pivot = arr[0];
        int count = 0;
        for (int i = l + 1; i < r; i++) {
            if (arr[i] < pivot) {
                count++;
            }
        }
        int pivinx = count + l;
        int temp = arr[pivinx];
        arr[pivinx] = arr[l];
        arr[l] = temp;
        int i = l;
        int j = r;
        while (i < pivinx && j > pivinx) {
            while (arr[i] < pivot)
                i++;
            while (arr[j] > pivot)
                j--;
            if (i < pivinx && j > pivinx) {
                int temp1 = arr[i];
                arr[i] = arr[j];
                arr[j] = temp1;
            }
            i++;
            j--;
        }
        return pivinx;
    }

    public static void quicksort(int arr[], int l, int r) {
        if (l >= r)
            return;
        int mid = l + (r - l) / 2;
        int pi = partition(arr, l, r);
        quicksort(arr, 0, pi - 1);
        quicksort(arr, pi + 1, r);
    }

    public static void main(String[] args) {

    }
}
