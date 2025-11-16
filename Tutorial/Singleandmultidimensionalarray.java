class Arrays {
    public void single() {
        int arr[] = { 10, 20, 30, 40, 50 };
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
    }

    public void multi() {
        int arr1[][] = { { 10, 20, 30 }, { 10, 20, 30 }, { 10, 20, 30 } };
        System.out.println(arr1[0][0]);
        System.out.println(arr1[0][1]);
        System.out.println(arr1[0][2]);
        System.out.println(arr1[1][0]);
        System.out.println(arr1[1][1]);
        System.out.println(arr1[1][2]);
        System.out.println(arr1[2][0]);
        System.out.println(arr1[2][1]);
        System.out.println(arr1[2][2]);
    }
}

public class Singleandmultidimensionalarray {
    public static void main(String[] args) {
        Arrays a = new Arrays();
        a.single();
        a.multi();
    }
}
