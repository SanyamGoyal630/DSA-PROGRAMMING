public class Backtrackingratinanmazeprint {
    public static void maze(int sr, int sc, int er, int ec, String s) {
        if (sr == er && sc == ec) {
            System.out.println(s);
            return;
        }
        if (sr > er || sc > ec)
            return;
        maze(sr + 1, sc, er, ec, s + "D");
        maze(sr, sc + 1, er, ec, s + "R");
    }

    public static void main(String[] args) {
        int n = 2;
        int m = 2;
        maze(1, 1, n, m, "");
    }
}
