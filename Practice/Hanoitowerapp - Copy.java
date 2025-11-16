import java.util.Scanner;

public class Hanoitowerapp {
    public static void print(int n, String str, String help, String dest) {
        if (n == 1) {
            System.out.println("The Disk " + n + "Is Transfered From" + str + "to" + dest);
            return;
        }
        print(n - 1, "Str", "dest", "help");
        System.out.println("The Disk " + n + "Is Transfered Form" + str + "to" + dest);
        print(n - 1, "help", "str", "Dest");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Total Number Of Terms:");
        int n = sc.nextInt();
        print(n, "Str", "help", "dest");
    }
}
