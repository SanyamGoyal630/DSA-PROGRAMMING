import java.util.Scanner;
public class Backtrackingratinanmazedeadblock {
    public static void maze(int sr,int sc,int er,int ec,int arr[][],boolean b[][],String s){
        if(sr<0 || sc<0) return;
        if(sr>er || sc>ec) return;
        if(sr==er && sc==ec){
            System.out.println(s);
            return;
        }
        if(arr[sr][sc]==0) return;
        if(b[sr][sc]==true) return;
        b[sr][sc]=true;
        maze(sr+1,sc,er,ec,arr,b,s+"D");
        maze(sr,sc+1,er,ec,arr,b,s+"R");
        maze(sr-1,sc,er,ec,arr,b,s+"U");
        maze(sr,sc-1,er,ec,arr,b,s+"L");
        b[sr][sc]=false;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter The First Index:");
        int n=sc.nextInt();
        System.out.println("Enter The Second Index:");
        int m=sc.nextInt();
        int arr[][]=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        String s="";
        boolean b[][]=new boolean[n][m];
        maze(0,0,n-1,m-1,arr,b,s);
    }
}
