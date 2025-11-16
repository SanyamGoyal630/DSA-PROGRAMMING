import java.util.Scanner;

public class Hanoitower {
    public static void hanoi(int n, String scr, String help, String dest) {
        if (n == 1) {
            System.out.println("The Source Disc" + n + "Transfered From" + scr + "to" + dest);
            return;
        }
        hanoi(n - 1, scr, dest, help);
        System.out.println("The Disc " + n + "Is Tranfer From" + scr + "to" + dest);
        hanoi(n - 1, help, scr, dest);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Number Of Disc:");
        int n = sc.nextInt();
        hanoi(n, "S", "H", "D");
    }
}