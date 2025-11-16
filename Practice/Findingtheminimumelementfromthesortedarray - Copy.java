import java.util.*;
public class Findingtheminimumelementfromthesortedarray{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter The Index No:");
        int n=sc.nextInt();
        System.out.println("Enter The Elements In An Array:");
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int str=0;
        int end=n-1;
        int ans=0;
        while(str<end){
            int mid=end-str/2;
            if(arr[mid]>arr[n-1]){
                str=mid+1;
            }
            else if(arr[mid]<=arr[n-1]){
                ans=mid;
                end=mid-1;
            }
        }
        System.out.println(ans);
    }
}