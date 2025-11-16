import java.util.Scanner;

public class Checkingthesumofanarrayasprefixandsuffix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n = sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int pref[] = new int[n];
        pref[0] = arr[0];
        for (int i = 1; i < n; i++) {
            pref[i] = arr[i] + pref[i - 1];
        }
        int suff[] = new int[n];
        suff[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = arr[i] + suff[i + 1];
        }
        int mid = n / 2;
        boolean flag = false;
        for (int i = 0; i < mid; i++) {
            if (pref[i] == suff[i + 1]) {
                flag = true;
                break;
            }
        }
        if (flag) {
            System.out.println("YES IT HAS THE EQUAL SUM..");
        } else {
            System.out.println("NO IT DOES NOT HAS THE EQUAL SUM..");
        }
    }
}
