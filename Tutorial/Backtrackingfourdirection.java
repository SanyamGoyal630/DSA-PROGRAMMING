public class Backtrackingfourdirection {
    public static int maze(int sr, int sc, int er, int ec, boolean flag[][]) {
        if (sr == er && sc == ec) return 1;
        if (sr < 1 || sc < 1 || sr > er || sc > ec || flag[sr][sc]) return 0;
        flag[sr][sc] = true;
        int down = maze(sr + 1, sc, er, ec, flag);
        int right = maze(sr, sc + 1, er, ec, flag);
        int left = maze(sr, sc - 1, er, ec, flag);
        int up = maze(sr - 1, sc, er, ec, flag);
        flag[sr][sc] = false;
        return down + right + left + up;
    }

    public static void main(String[] args) {
        int n = 4, m = 4;
        boolean flag[][] = new boolean[n + 1][m + 1]; 
        int c = maze(1, 1, n, m, flag);
        System.out.println(c);
    }
}
