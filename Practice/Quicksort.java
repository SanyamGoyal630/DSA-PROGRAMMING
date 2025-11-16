import java.util.Scanner;
public class Quicksort{
    public static int partition(int arr[],int str,int end){
        int pivot=arr[str];
        int count=0;
        for(int i=str+1;i<end;i++){
            if(arr[i]<=pivot)  count++;
        }
        int pininx=str+count;
        int temp=arr[pininx];
        arr[pininx]=arr[str];
        arr[str]=temp;
        int i=str;
        int j=end;
        while(i<pininx && j>pininx){
            while(arr[i]<=pivot)i++;
            while(arr[j]>pivot)j--;
            if(i<pininx && j>pininx){
            int temp1=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            }
            i++;
            j--;
        }
        return pininx;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter The Index Of An Array:");
        int n=sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
    }
}