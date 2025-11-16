import java.util.*;
public class Mergesortjava{
    public static void merge(int arr[],int l,int r,int mid){
        int n1=mid-l+1;
        int n2=r-mid;
        int left[]=new int[n1];
        int right[]=new int[n2];
        int i;
        int j;
        int k;
        for( i=0;i<n1;i++) left[i]=arr[l+i];
        for( j=0;j<n2;j++)right[j]=arr[mid+1+j];
        i=0;
        j=0;
        k=l;
        while(i<n1 && j<n2){
            if(left[i]<=right[j]){
                arr[k++]=left[i++];
            }else{
                arr[k++]=right[j++];
            }
        } 
        while(i<n1){
            arr[k++]=left[i++];
        }
        while(j<n2){
            arr[k++]=right[j++];
        }
    }
    public static void merges(int arr[],int l,int  r){
        int mid=(l+r)/2;
        if(l>=r){
            return;
        }
        merges(arr,0,mid);
        merges(arr,mid+1,r);
        merge(arr,l,r,mid);
    }
    public static void main(String[] args) {   
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter The Number:");
        int n=sc.nextInt();
        System.out.println("Enter The Element In An Array:");
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        merges(arr,0,n-1);
        System.out.println("The Sorted Array Are:");
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
    }
}