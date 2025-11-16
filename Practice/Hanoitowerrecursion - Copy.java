import java.util.*;
public class Hanoitowerrecursion{
    public static void Hanoi(int n,String scr,String help,String dest){
        if(n==1){
            System.out.println("The Disk "+n+"Is Transfered from"+scr+"to"+dest);
            return;
        }
        Hanoi(n-1,scr,dest,help);
        System.out.println("The Disk"+n+"Is Transfered From"+scr+"to"+dest);
        Hanoi(n-1,help,scr,dest);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter The Total Number Of Disk:");
        int n=sc.nextInt();
        Hanoi(n,"S","H","D");
    }
}