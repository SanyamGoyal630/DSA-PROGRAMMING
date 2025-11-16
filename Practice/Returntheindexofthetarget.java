import java.util.*;
public class Returntheindexofthetarget{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter The Index:");
        int n=sc.nextInt();
        System.out.println("Enter The Elements:");
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter The Targeted Element:");
        int target=sc.nextInt();
        int str=0;
        int end=n-1;
        int ans=0;
        while(str<=end){
            int mid=str+(end-str)/2;
            if(arr[mid]==target){
                ans=mid;
                break;
            }
            else if(arr[mid]<arr[end]){
            if(arr[mid]<target && arr[end]>=target){
                str=mid+1;
            }else{
                end=mid-1;
            }
        }else{
            if(arr[mid]>target && arr[str]<=target){
                end=mid-1;
            }
            else{
                str=mid+1;
            }
        }
        }
        System.out.println("The Index Of The Target Is:"+ans);
    }
}