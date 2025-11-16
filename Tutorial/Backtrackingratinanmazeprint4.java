public class Backtrackingratinanmazeprint4 {
    public static void print(int sr,int sc,int er,int ec,boolean flag[][],String s){
        if(sr<0 || sc<0) return;
        if(sr>er || sc>ec) return;
        if(flag[sr][sc]==true) return;
        if(sr==er && sc==ec){
            System.out.println(s);
            return;
        }
        flag[sr][sc]=true;
        print(sr+1,sc,er,ec,flag,s+"D");
        print(sr,sc+1,er,ec,flag,s+"R");
        print(sr-1,sc,er,ec,flag,s+"U");
        print(sr,sc-1,er,ec,flag,s+"L");
        flag[sr][sc]=false;
    }
    public static void main(String[] args) {
        int n=2;
        int m=2;
        boolean flag[][]=new boolean[n+1][m+1];
        String s="";
        print(1,1,n,m,flag,s);
    }
}