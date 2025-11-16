public class Loopsinanarray {
    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
        int len = arr.length;
        for (int i = 0; i < len; i++) {
            System.out.println(arr[i]);
        }
        for (int i : arr) {
            System.out.println(i);
        }
        int j = 0;
        while (j < len) {
            System.out.println(arr[j]);
            j++;
        }
    }
}
