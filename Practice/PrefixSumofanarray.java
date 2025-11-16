import java.util.*;
public class PrefixSumofanarray{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter The Elements In An Array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=1;i<n;i++){
            arr[i]=arr[i]+arr[i-1];
        }
        System.out.println("The Prefix Sum Array Are:");
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
    }
}