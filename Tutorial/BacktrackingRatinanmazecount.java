public class BacktrackingRatinanmazecount {
    public static int maze(int sr, int sc, int er, int ec) {
        if (sr > er || sc > ec)
            return 0;
        if (sr == er || sc == ec)
            return 1;
        int downways = maze(sr + 1, sc, er, ec);
        int rightways = maze(sr, sc + 1, er, ec);
        int totalways = downways + rightways;
        return totalways;
    }

    public static void main(String[] args) {
        int n = 2;
        int m = 2;
        int count = maze(1, 1, n, m);
        System.out.println(count);
    }
}