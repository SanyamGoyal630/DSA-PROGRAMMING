import java.util.Scanner;
public class Backtrackingdeadmaze {
    public static void maze(int sr,int sc,int er,int ec,int arr[][],String s){
        if(sr>=er || sc>=ec) return;
        if(arr[sr][sc]==0) return;
        if(sr==er-1 && sc==ec-1){
            System.out.println(s);
            return;
        }
        maze(sr+1,sc,er,ec,arr,s+"D");
        maze(sr,sc+1,er,ec,arr,s+"R");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter The First Index:");
        int n=sc.nextInt();
        System.out.println("Enter The Second Index:");
        int m=sc.nextInt();
        int arr[][]=new int[n][m];
        System.out.println("Enter The Element In An Array:");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        String s="";
        maze(0,0,n,m,arr,s);
    }    
}

