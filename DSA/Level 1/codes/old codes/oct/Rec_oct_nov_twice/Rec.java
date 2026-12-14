import java.util.*;
public class Rec{
    //--------------------------------9 nov, 21----------------------------------------------------------------------------
    /////////Fibonacci
    public static int Fib(int n){ // 10
        if(n == 0 || n == 1){
            return n;
        }

        int fibnm1 = Fib(n - 1); // 9 => 34
        int fibnm2 = Fib(n - 2); // 8 => 21
        int fibn = fibnm1 + fibnm2; // 10 => 55

        return fibn;
    }

    //--------------------------------13 nov, 21----------------------------------------------------------------------------
    /////////Get SS
    // xyz = ---, --z, -y-, -yz, x--, x-z, xy-, xyz
    // yz = --, -z, y-, yz
    public static ArrayList<String> gss(String str){
        if(str.length() == 0){
            ArrayList<String> bres = new ArrayList<>();
            bres.add("");
            // System.out.println(bres + " " + bres.size());
            return bres;
        }
        
        char ch = str.charAt(0); // x
        String ros = str.substring(1); //yz
        ArrayList<String> rres = gss(ros);// --, -z, y-, yz
        ArrayList<String> mres = new ArrayList<>();
        
        for(String rstr: rres){
            String mstr = rstr;
            mres.add(mstr);
        } // ---, --z, -y-, -yz
        
        for(String rstr: rres){
            String mstr = ch + rstr;
            mres.add(mstr);
        } // x--, x-z, xy-, xyz
        
        return mres;
    }

    /////////Print SS
    // xyz, .
    public static void pss(String ques, String asf){
        if(ques.length() == 0){
            System.out.println(asf);
            return;
        }

        char ch = ques.charAt(0); // x
        String roq = ques.substring(1); // yz

        pss(roq, asf + ch);
        pss(roq, asf + "-");
    }

    /////////Print SS with AL
    public static void pss(String ques, String asf, ArrayList<String> acont){
        if(ques.length() == 0){
            acont.add(asf);
            return;
        }

        char ch = ques.charAt(0); // x
        String roq = ques.substring(1); // yz

        pss(roq, asf + ch, acont);
        pss(roq, asf + "-", acont);
    }

    //--------------------------------15 nov, 21----------------------------------------------------------------------------
    /////////Fib
    public static int fib(int n){
        if(n == 0 || n == 1){
            return n;
        }
        
        int fnm1 = fib(n - 1);
        int fnm2 = fib(n - 2);
        int fn = fnm1 + fnm2;
        return fn;
    }

    /////////Power
    public static int power1(int x, int n){
        if(n == 0){
            return 1;
        }

        int xpnm1 = power1(x, n - 1);
        int xpn = xpnm1 * x;

        return xpn;
    }

    public static int power2(int x, int n){
        if(n == 0){
            return 1;
        }

        int xpb2 = power1(x, n / 2);
        int xpn = xpb2 * xpb2;

        if(n % 2 == 1){
            xpn = xpn * x;
        } 

        return xpn;
    }

    public static int power3(int x, int n){
        if(n == 0){
            return 1;
        }

        if(n % 2 == 0){
            return power3(x, n / 2) * power3(x, n / 2);
        } else {
            return x * power3(x, n / 2) * power3(x, n / 2);
        }
    }

    //--------------------------------16 nov, 21----------------------------------------------------------------------------
    /////////
    public static ArrayList<String> getStairPaths(int n) {
        if(n < 0){
            ArrayList<String> bps = new ArrayList<>();
            return bps;
        } else if(n == 0){
            ArrayList<String> bps = new ArrayList<>();
            bps.add("");
            return bps;
        }
        
        ArrayList<String> pathsfromnm1 = getStairPaths(n - 1);
        ArrayList<String> pathsfromnm2 = getStairPaths(n - 2);
        ArrayList<String> pathsfromnm3 = getStairPaths(n - 3);
        ArrayList<String> pathsfromn = new ArrayList<>();
        
        for(String pathfromnm1: pathsfromnm1){
            pathsfromn.add("1" + pathfromnm1);
        }
        
        for(String pathfromnm2: pathsfromnm2){
            pathsfromn.add("2" + pathfromnm2);
        }
        
        for(String pathfromnm3: pathsfromnm3){
            pathsfromn.add("3" + pathfromnm3);
        }
        
        return pathsfromn;
    }

    /////////
    public static void printStairPaths(int n, String path) {
        if(n < 0){
            return;
        } else if(n == 0){
            System.out.println(path);
            return;
        }

        printStairPaths(n - 1, path + "1");
        printStairPaths(n - 2, path + "2");
        printStairPaths(n - 3, path + "3");
    }

    /////////
    // sr - source row
    // sc - source column
    // dr - destination row
    // dc - destination column
    public static ArrayList<String> getMazePaths(int sr, int sc, int dr, int dc) {
        if(sr > dr || sc > dc){
            ArrayList<String> bpaths = new ArrayList<>();
            return bpaths;
        } else if(sr == dr && sc == dc){
            ArrayList<String> bpaths = new ArrayList<>();
            bpaths.add("");
            return bpaths;
        }
        
        ArrayList<String> hpaths = getMazePaths(sr, sc + 1, dr, dc);
        ArrayList<String> vpaths = getMazePaths(sr + 1, sc, dr, dc);
        ArrayList<String> paths = new ArrayList<>();
        
        for(String hpath: hpaths){
            paths.add("h" + hpath);
        }
        
        for(String vpath: vpaths){
            paths.add("v" + vpath);
        }
        
        return paths;
    }

    /////////
    public static void printMazePaths(int sr, int sc, int dr, int dc, String path){
        if(sr > dr || sc > dc){
            return;
        } else if(sr == dr && sc == dc){
            System.out.println(path);
            return;
        }

        printMazePaths(sr, sc + 1, dr, dc, path + "h");
        printMazePaths(sr + 1, sc, dr, dc, path + "v");
    }

    /////////
    static String[] codes = {".;", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz"};
    public static ArrayList<String> getKPC(String str) { // 196
        if(str.length() == 0){
            ArrayList<String> bwords = new ArrayList<>();
            bwords.add("");
            return bwords;
        }
        
        char ch = str.charAt(0); //'1' => abc
        String ros = str.substring(1); //96
        ArrayList<String> rres = getKPC(ros); // 96 => yp, yq, yr, ys, zp, zq, zr, zs
        ArrayList<String> mres = new ArrayList<>(); // []
        String code = codes[ch - 48]; // codes['1' - 48] = codes[1] = abc
        
        for(int i = 0; i < code.length(); i++){ // abc
            char chcode = code.charAt(i); // a, b, c
            for(String rstr: rres){ // yp, yq, yr, ys, zp, zq, zr, zs
                mres.add(chcode + rstr);
            }
        }
        
        return mres;
    }

    /////////
    public static void printKPC(String str, String asf) { // 196
        if(str.length() == 0){
            System.out.println(asf);
            return;
        }
        
        char ch = str.charAt(0); // '1'
        String roq = str.substring(1); // 96
        
        String code = codes[ch - 48]; // codes['1' - 48] = codes[49 - 48] = codes[1] = abc
        for(int i = 0; i < code.length(); i++){
            char chcode = code.charAt(i); // a, b, c
            printKPC(roq, asf + chcode);
        }
    }

    //--------------------------------17 nov, 21----------------------------------------------------------------------------
    /////////
    public static void printMazePathsWithJumps(int sr, int sc, int dr, int dc, String psf) {
        if(sr == dr && sc == dc){
            System.out.println(psf);
            return;
        }

        for(int hss = 1; hss <= dc - sc; hss++){
            printMazePaths(sr, sc + hss, dr, dc, psf + "h" + hss);
        }

        for(int vss = 1; vss <= dr - sr; vss++){
            printMazePaths(sr + vss, sc, dr, dc, psf + "v" + vss);
        }

        for(int dss = 1; dss <= dr - sr && dss <= dc - sc; dss++){
            printMazePaths(sr + dss, sc + dss, dr, dc, psf + "d" + dss);
        }
    }

    //--------------------------------21 nov, 21----------------------------------------------------------------------------
    /////////
    public static void printPermutations(String str, String asf) {
        if(str.length() == 0){
            System.out.println(asf);
            return;
        }
        
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            String left = str.substring(0, i);
            String right = str.substring(i + 1);
            printPermutations(left + right, asf + ch);
        }
    }

    //--------------------------------22 nov, 21----------------------------------------------------------------------------
    /////////
    public static void printEncodings(String str, String asf) {
        if(str.length() == 0){
            System.out.println(asf);
            return;
        } else if(str.length() == 1){
            String ch0 = str.substring(0, 1); // only get the 0th char as string
            if(ch0.equals("0")){
                return;
            }

            int numForch0 = Integer.parseInt(ch0);  
            String alphabetForch0 = (char)('a' + numForch0 - 1) + "";          
            String roq0 = str.substring(1); // the string except 0th char
            printEncodings(roq0, asf + alphabetForch0);
        } else { // 2 or more length
            String ch0 = str.substring(0, 1); // only get the 0th char as string
            if(ch0.equals("0")){
                return;
            }

            int numForch0 = Integer.parseInt(ch0);  
            String alphabetForch0 = (char)('a' + numForch0 - 1) + "";          
            String roq0 = str.substring(1); // the string except 0th char
            printEncodings(roq0, asf + alphabetForch0);

            // 2 numbers ka khel
            String ch01 = str.substring(0, 2); // only get the 0th and 1st char as string
            int numForch01 = Integer.parseInt(ch01);
            if(numForch01 <= 26){
                String alphabetForch01 = (char)('a' + numForch01 - 1) + "";
                String roq01 = str.substring(2); // the string except 0th and 1st char   
                printEncodings(roq01, asf + alphabetForch01);
            }
        }
    }

    /////////
    // set is the subset
    // sos is sum of subset
    // tar is target
    public static void printTargetSumSubsets(int[] arr, int idx, String set, int sos, int tar) {
        if(idx == arr.length){
            if(sos == tar){
                System.out.println(set + ".");
            }
            return;
        }
        printTargetSumSubsets(arr, idx + 1, set + arr[idx] + ", ", sos + arr[idx], tar);
        printTargetSumSubsets(arr, idx + 1, set + "", sos + 0, tar);
    }

    //--------------------------------23 nov, 21----------------------------------------------------------------------------
    /////////
    public static void floodfill(int[][] maze, boolean[][] visited, int sr, int sc, String asf) {
        if(sr == maze.length || sc == maze[0].length || sr == -1 || sc == -1 || 
           maze[sr][sc] == 1 || visited[sr][sc] == true){
            return;
        } else if(sr == maze.length - 1 && sc == maze[0].length - 1){
            System.out.println(asf);
            return;
        }

        visited[sr][sc] = true;
        floodfill(maze, visited, sr - 1, sc, asf + "t"); // top
        floodfill(maze, visited, sr, sc - 1, asf + "l"); // left
        floodfill(maze, visited, sr + 1, sc, asf + "d"); // down
        floodfill(maze, visited, sr, sc + 1, asf + "r"); // right                       
        visited[sr][sc] = false;
    }

    //--------------------------------24 nov, 21----------------------------------------------------------------------------
    /////////
    public static void printKnightsTour(int[][] chess, int r, int c, int upcomingMove) {
        if(r < 0 || c < 0 || r >= chess.length || c >= chess.length || chess[r][c] != 0){ // subtle baat 3 if(chess[r][c] != 0 || r < 0 || c < 0 || r >= chess.length || c >= chess.length)-> can lead to array index out of bound(as r,c values can be invalid index)
            return;
        } else if(upcomingMove == chess.length * chess.length){
            chess[r][c] = upcomingMove; // subtle baat 1(if forgot to write this) -> you would see 1 to 24 and 0 in 25th spot
            displayBoard(chess);
            chess[r][c] = 0; // subtle baat 2(if forgot to write this)  -> you would get just one answer
            return;
        }
        
        chess[r][c] = upcomingMove;
        printKnightsTour(chess, r - 2, c + 1, upcomingMove + 1);
        printKnightsTour(chess, r - 1, c + 2, upcomingMove + 1);
        printKnightsTour(chess, r + 1, c + 2, upcomingMove + 1);
        printKnightsTour(chess, r + 2, c + 1, upcomingMove + 1);
        printKnightsTour(chess, r + 2, c - 1, upcomingMove + 1);
        printKnightsTour(chess, r + 1, c - 2, upcomingMove + 1);
        printKnightsTour(chess, r - 1, c - 2, upcomingMove + 1);
        printKnightsTour(chess, r - 2, c - 1, upcomingMove + 1);
        chess[r][c] = 0;
    }

    public static void displayBoard(int[][] chess){
        for(int i = 0; i < chess.length; i++){
            for(int j = 0; j < chess[0].length; j++){
                System.out.print(chess[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();
    }

    /////////
    public static void printNQueens(int[][] chess, String qsf, int row) {
        if(row == chess.length){
            System.out.println(qsf + ".");
            return;
        }
        
        for(int col = 0; col < chess.length; col++){
            if(isItSafeForTheQueen(chess, row, col) == true){
                chess[row][col] = 1;
                printNQueens(chess, qsf + row + "-" + col + ", ", row + 1);
                chess[row][col] = 0;
            }
        }
    }

    public static boolean isItSafeForTheQueen(int[][] chess, int r, int c){
        for(int i = r - 1, j = c; i >= 0; i--){
            if(chess[i][j] > 0){
                return false;
            }
        }

        for(int i = r - 1, j = c - 1; i >= 0 && j >= 0; i--, j--){
            if(chess[i][j] > 0){
                return false;
            }
        }

        for(int i = r - 1, j = c + 1; i >= 0 && j < chess.length; i--, j++){
            if(chess[i][j] > 0){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args){
        // System.out.println(Fib(5));
        // System.out.println(gss("xyz"));
        // pss("xyz", "");

        // ArrayList<String> acont = new ArrayList<>();
        // pss("xyz", "", acont);
        // System.out.println(acont);

        // System.out.println(fib(5));
        // System.out.println(power1(2, 5));
        // System.out.println(power2(2, 5));
        // System.out.println(power3(2, 5));
        // System.out.println(getStairPaths(3));
        // printStairPaths(3, "");
        // System.out.println(getMazePaths(1, 1, 3, 3));
        // printMazePaths(1, 1, 3, 3, "");
        // System.out.println(getKPC("196"));
        // printKPC("196", "");
        // printMazePathsWithJumps(1,1,3,3,"");
        // printPermutations("xyz", "");
        // printEncodings("123", "");
        // printTargetSumSubsets(new int[]{10, 20, 30}, 0, "", 0, 30);

        // int[][] arr = {{0, 0, 0,}, {1, 0, 1}, {0, 0, 0,}};
        // boolean[][] visited = new boolean[arr.length][arr[0].length];
        // floodfill(arr, visited, 0, 0, "");

        // printKnightsTour(new int[5][5], 2, 0, 1);

        printNQueens(new int[4][4], "", 0);
    }
}