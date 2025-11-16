import java.util.*;
public class Sparce{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter The Index:");
        int n=sc.nextInt();
        System.out.println("Enter The Index:");
        int m=sc.nextInt();
        int arr[][]=new int[n][m];
        System.out.println("Enter The Matrix:");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int zerocount=0;
        int positive=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr[i][j]==0){
                    zerocount++;
                }else{
                    positive++;
                }
            }
        }
        if(zerocount>=positive){
            System.out.println("The Matrix Are Sparce..");
        }
    }
}