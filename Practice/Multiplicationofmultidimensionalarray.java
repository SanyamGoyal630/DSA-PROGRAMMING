import java.util.Scanner;

public class Multiplicationofmultidimensionalarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First Index Of First Matrix:");
        int r1 = sc.nextInt();
        System.out.println("Enter The Second Index Of The First Array:");
        int c1 = sc.nextInt();
        System.out.println("Enter The First Index Of Second Matrix:");
        int r2 = sc.nextInt();
        System.out.println("Enter The Second Index Of The Second Array:");
        int c2 = sc.nextInt();
        int arr[][] = new int[r1][c1];
        int arr_1[][] = new int[r2][c2];
        System.out.println("Enter The Elements In First Matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter The Elements In Second Matrix:");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                arr_1[i][j] = sc.nextInt();
            }
        }
        int mul[][] = new int[r1][c2];
        if (c1 != r2) {
            System.out.println("Matrix Can Not Be Multiplied:");
        } else {
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {
                    for (int k = 0; k < c1; k++) {
                        for (int q = 0; q < r2; q++) {
                            mul[i][j] = arr[i][k] * arr[q][k];
                        }
                    }
                }
            }
        }
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.println(mul[i][j]);
            }
        }
    }
}
