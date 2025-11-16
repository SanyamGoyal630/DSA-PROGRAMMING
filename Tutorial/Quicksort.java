import java.util.*;
public class Quicksort{
    public static int partition(int arr[],int str,int end){
        int pivot=arr[str];
        int count=0;
        for(int i=str+1;i<=end;i++){
            if(arr[i]<=pivot) count++;
        }
        int pivinx=str+count;
        int temp=arr[pivinx];
        arr[pivinx]=arr[str];
        arr[str]=temp;
        int i=str;
        int j=end;
        while(i<pivinx && j>pivinx){
            while(arr[i]<=pivot)i++;
            while(arr[j]>pivot)j--;
            if(i<pivinx && j>pivinx){
                int temp1=arr[i];
                arr[i]=arr[j];
                arr[j]=temp1;
            }
            i++;
            j--;
        }
        return pivinx;
    }
    public static void quick(int arr[],int str,int end){
        if(str>=end) return;
        int pi=partition(arr,str,end);
        quick(arr,str,pi-1);
        quick(arr,pi+1,end);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n=sc.nextInt();
        System.out.println("Enter The Element In An Array:");
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        quick(arr,0,n-1);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}