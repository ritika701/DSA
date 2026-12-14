import java.util.*;

class Rec{
    //----------------------------16 Oct, 2021--------------------------------------------------------------------------
    /////////////
    public static void pd(int n){
        if(n == 0) return;

        System.out.println(n);
        pd(n - 1);
    }

    /////////////
    public static void pi(int n){
        if(n == 0) return;

        pi(n - 1);
        System.out.println(n);
    }

    /////////////
    public static void pdi(int n){
        if(n == 0) return;
        
        System.out.println(n);
        pdi(n - 1);
        System.out.println(n);

    }

    //----------------------------17 Oct, 2021--------------------------------------------------------------------------
    /////////////
    public static int factorial(int n){
        if(n == 0) return 1;

        int fnm1 = factorial(n - 1);
        int fn = n * fnm1;
        return fn;
    }

    /////////////
    public static int powerLinear(int x, int n){
        if(n == 0) return 1;

        int xpnm1 = powerLinear(x, n - 1);
        int xpn = x * xpnm1;
        return xpn;
    }

    /////////////
    public static int powerLogarithmic(int x, int n){
        if(n == 0) return 1;

        int xpnb2 = powerLogarithmic(x, n/2);
        int xpn = xpnb2 * xpnb2;

        if(n % 2 == 1){
            xpn = xpn * x;
        }

        return xpn;
    }

    //----------------------------20 Oct, 2021--------------------------------------------------------------------------
    /////////////
    public static void pzz(int n){
        if(n == 0) return;

        System.out.print(n + " ");
        pzz(n - 1);
        System.out.print(n + " ");
        pzz(n - 1);
        System.out.print(n + " ");
    }

    /////////////
    public static void toh(int n, int t1id, int t2id, int t3id){
        if(n == 0) return;

        toh(n - 1, t1id, t3id, t2id);
        System.out.println(n + "[" + t1id + " -> " + t2id + "]");
        toh(n - 1, t3id, t2id, t1id);
    }

    //----------------------------22 Oct, 2021--------------------------------------------------------------------------
    /////////////
    public static void displayArray(int[] arr, int idx){
        if(idx == arr.length) return;

        System.out.println(arr[idx]);
        displayArray(arr, idx + 1);
    }

    /////////////
    public static void displayArrayReverse(int[] arr, int idx){
        if(idx == arr.length) return;

        displayArrayReverse(arr, idx + 1);
        System.out.println(arr[idx]);
    }

    /////////////
    public static int maxOfArray(int[] arr, int idx){
        if(idx == arr.length - 1) return arr[idx];

        int misa = maxOfArray(arr, idx + 1);
        if(arr[idx] > misa){
            return arr[idx];
        } else {
            return misa;
        }
    }

    //----------------------------25 Oct, 2021--------------------------------------------------------------------------
    /////////////
    public static ArrayList<String> gss(String str){
        if(str.length() == 0) {
            ArrayList<String> bres = new ArrayList<>();
            bres.add("");
            return bres;
        }

        char ch = str.charAt(0);
        String ros = str.substring(1);

        ArrayList<String> rres = gss(ros);
        ArrayList<String> mres = new ArrayList<>();

        for(String rstr : rres){
            // mres.add("-" + rstr);
            mres.add("" + rstr);
        }

        for(String rstr : rres){
            mres.add(ch + rstr);
        }

        return mres;
    }

    /////////////
    public static ArrayList<String> getStairPaths(int n){      
        if(n == 0){
            ArrayList<String> bres = new ArrayList<>();
            bres.add("");
            return bres;
        } else if(n < 0){
            ArrayList<String> bres = new ArrayList<>();
            return bres;
        }

        ArrayList<String> paths1 = getStairPaths(n - 1);
        ArrayList<String> paths2 = getStairPaths(n - 2);
        ArrayList<String> paths3 = getStairPaths(n - 3);
        ArrayList<String> paths = new ArrayList<>();

        for(String path : paths1){
            paths.add(1 + path);
        }

        for(String path : paths2){
            paths.add(2 + path);
        }

        for(String path : paths3){
            paths.add(3 + path);
        }

        return paths;
    }

    //----------------------------27 Oct, 2021--------------------------------------------------------------------------
    /////////////
    static String[] codes = { ".;", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz"};
    public static ArrayList<String> getKPC(String str) {
        if(str.length() == 0){
            ArrayList<String> bres = new ArrayList<>();
            bres.add("");
            return bres;
        }

        char ch = str.charAt(0);
        String ros = str.substring(1);

        ArrayList<String> rres = getKPC(ros);
        ArrayList<String> mres = new ArrayList<>();

        String codeforch = codes[ch - '0'];
        for(int i = 0; i < codeforch.length(); i++){
            char chcode = codeforch.charAt(i);
            for(String rstr : rres){
                mres.add(chcode + rstr);
            }
        }

        return mres;
    }

    /////////////
    public static ArrayList<String> getMazePathsSol1(int sr, int sc, int dr, int dc){
        if(sr == dr && sc == dc){
            ArrayList<String> bres = new ArrayList<>();
            bres.add("");
            return bres;
        }

        ArrayList<String> hpaths = new ArrayList<>();
        ArrayList<String> vpaths = new ArrayList<>();

        if( sc < dc) {
            hpaths = getMazePathsSol1(sr, sc + 1, dr, dc);
        }

        if(sr < dr) {
            vpaths = getMazePathsSol1(sr + 1, sc, dr, dc);
        }

        ArrayList<String> paths = new ArrayList<>();

        for(String hpath : hpaths){
            paths.add("h" + hpath);
        }

        for(String vpath : vpaths){
            paths.add("v" + vpath);
        }

        return paths;
    }

    public static ArrayList<String> getMazePathsSol2(int sr, int sc, int dr, int dc){
        if(sr > dr || sc > dc){
            ArrayList<String> bres = new ArrayList<>();
            return bres;
        } else if(sr == dr && sc == dc){
            ArrayList<String> bres = new ArrayList<>();
            bres.add("");
            return bres;
        }

        ArrayList<String> mypaths = new ArrayList<>();

        ArrayList<String> myhpaths = getMazePathsSol2(sr , sc + 1, dr, dc);
        for(String myhpath : myhpaths){
            mypaths.add("h" + myhpath);
        }

        ArrayList<String> myvpaths = getMazePathsSol2(sr + 1, sc, dr, dc);
        for(String myvpath : myvpaths){
            mypaths.add("v" + myvpath);
        }

        return mypaths;
    }

    //----------------------------28 Oct, 2021--------------------------------------------------------------------------
    /////////////
    public static void printSS(String ques, String ans){
        if(ques.length() == 0){
            System.out.println(ans);
            return;
        }

        char ch = ques.charAt(0);
        String roq = ques.substring(1);
 
        printSS(roq, ans + ch);
        printSS(roq, ans + "");
    }

    /////////////
    public static void printKPC(String ques, String ans){
        if(ques.length() == 0){
            System.out.println(ans);
            return;
        }

        char ch = ques.charAt(0);
        String roq = ques.substring(1);

        String codeforch = codes[ch - '0'];
        for(int i = 0; i < codeforch.length(); i++){
            char cho = codeforch.charAt(i);
            printKPC(roq, ans + cho);
        }
    }

    /////////////
    public static void printSP(int n, String path){
        if(n < 0){
            return;
        }
        
        if(n == 0){
            System.out.println(path);
            return;
        }

        printSP(n - 1, path + "1");
        printSP(n - 2, path + "2");
        printSP(n - 3, path + "3");
    }

    /////////////
    public static void printMP(int sr, int sc, int dr, int dc, String psf){
        if(sr > dr || sc > dc){
            return;
        }
        
        if(sr == dr && sc == dc){
            System.out.println(psf);
            return;
        }

        printMP(sr, sc + 1, dr, dc, psf + "h");
        printMP(sr + 1, sc, dr, dc, psf + "v");
    }

    //----------------------------8 Nov, 2021--------------------------------------------------------------------------
    /////////Power 3
    public static int power3(int x, int n) {
        if(n == 0) {
            return 1;
        }

        if(n % 2 == 0) {
            return power3(x, n/2) * power3(x, n/2);
        } else {
            return power3(x, n/2) * power3(x, n/2) * x;
        }
    }

    //----------------------------9 Nov, 2021--------------------------------------------------------------------------
    /////////Fibonacci
    public static int fib(int n){ // 10
        if(n == 0 || n == 1){
            return n;
        }

        int fibnm1 = fib(n - 1); // 9 => 34
        int fibnm2 = fib(n - 2); // 8 => 21
        int fibn = fibnm1 + fibnm2; // 10 => 55

        return fibn;
    }

    //----------------------------21 Nov, 2021--------------------------------------------------------------------------
    /////////Print Permutations
    public static void printPermutations(String ques, String asf) {
        if(ques.length() == 0){
            System.out.println(asf);
            return;
        }

        for(int i = 0; i < ques.length(); i++){
            char ch = ques.charAt(i);

            String qlpart = ques.substring(0, i);
            String qrpart = ques.substring(i + 1);
            String roq = qlpart + qrpart;

            printPermutations(roq, asf + ch);
        }
    }

    //----------------------------22 Nov, 2021--------------------------------------------------------------------------
    /////////
    public static void printEncodings(String ques, String asf) {
        if(ques.length() == 0){
            System.out.println(asf);
            return;
        } else if(ques.length() == 1){
            char ch = ques.charAt(0);
            if(ch == '0'){  //if last char is 0 then return
                return;
            } else { //if last char is not 0(1 to 9) then convert the char to its integer value('3' -> 3) and find the char corresponding to integer value(3 -> c). Add to asf and print
                int chv = ch - '0'; //character's value, ch = '3', chv = 51 - 48 = 3
                int intCode = 'a' + chv - 1; //'a' + 3 - 1 = 97 + 3 - 1 = 99, whenever character is added to integer it becomes integer. So we need to typecast back the result(in integer) to char
                char code = (char) (intCode); // c
                System.out.println(asf + code);
                // System.out.println(ch + " " + chv + " " + intCode  + " " + code + " " + asf + "----------");
            }
        } else { //ques.length() >= 2
            //extracting one char
            char ch = ques.charAt(0);
            String roq = ques.substring(1);

            if(ch == '0'){ 
                return;
            } else { 
                int chv = ch - '0';
                char code = (char) ('a' + chv - 1); 
                printEncodings(roq, asf + code);
            } 

            //extracting two char
            String ch12 = ques.substring(0, 2);
            String roq12 = ques.substring(2);

            int ch12v = Integer.parseInt(ch12); //"33"(string) -> 33(Integer)
            if(ch12v <= 26){
                char code = (char) ('a' + ch12v - 1);
                printEncodings(roq12, asf + code);
            }
        }
    }

    /////////
    public static void printTargetSumSubsets(int[] arr, int idx, String set, int sos, int tar) {
        if(idx == arr.length){
            if(sos == tar){
                System.out.println(set + ".");
            }
            return;
        }

        printTargetSumSubsets(arr, idx + 1, set + arr[idx] + ", ", sos + arr[idx], tar);
        printTargetSumSubsets(arr, idx + 1, set, sos, tar);
    }

    //----------------------------23 Nov, 2021--------------------------------------------------------------------------
    /////////
    public static void floodfill(int[][] maze, int sr, int sc, String psf, boolean[][] visited) {
        if(sr < 0 || sc < 0 || sr == maze.length || sc == maze[0].length || //-ve base case
           maze[sr][sc] == 1 || visited[sr][sc] == true){
            return;
        } else if(sr == maze.length - 1 && sc == maze[0].length - 1){
            System.out.println(psf);
            return;
        }

        visited[sr][sc] = true; //first thing to do when we visit the cell is to mark the cell visited
        floodfill(maze, sr - 1, sc, psf + "t", visited); // top
        floodfill(maze, sr, sc - 1, psf + "l", visited); // left
        floodfill(maze, sr + 1, sc, psf + "d", visited); // down
        floodfill(maze, sr, sc + 1, psf + "r", visited); // right                       
        visited[sr][sc] = false;
    }
    
    

    //----------------------------24 Nov, 2021--------------------------------------------------------------------------
    /////////
    public static void printKnightsTour(int[][] chess, int r, int c, int move) {
        if(r < 0 ||  c < 0 || r >= chess.length || c >= chess.length || chess[r][c] > 0){
            return;
        }else if(move == chess.length * chess.length){
            chess[r][c] = move;
            displayBoard(chess);
            chess[r][c] = 0;
            return;
        }
        
        chess[r][c] = move;
        printKnightsTour(chess, r - 2, c + 1, move + 1);
        printKnightsTour(chess, r - 1, c + 2, move + 1);
        printKnightsTour(chess, r + 1, c + 2, move + 1);
        printKnightsTour(chess, r + 2, c + 1, move + 1);
        printKnightsTour(chess, r + 2, c - 1, move + 1);
        printKnightsTour(chess, r + 1, c - 2, move + 1);
        printKnightsTour(chess, r - 1, c - 2, move + 1);
        printKnightsTour(chess, r - 2, c - 1, move + 1);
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
        for(int i = r - 1, j = c; i >= 0; i--){ //vertical check
            if(chess[i][j] == 1){
                return false;
            }
        }

        for(int i = r - 1, j = c - 1; i >= 0 && j >= 0; i--, j--){ //left diagonal check
            if(chess[i][j] == 1){
                return false;
            }
        }

        for(int i = r - 1, j = c + 1; i >= 0 && j < chess.length; i--, j++){ //right diagonal check
            if(chess[i][j] == 1){
                return false;
            }
        }

        return true;
    }

    //----------------------------Recursion Questions (From Youtube)--------------------------------------------------------------------------
    /////////////
    public static int firstIndex(int[] arr, int idx, int x){
        if(idx == arr.length) return -1;

        if(arr[idx] == x){
            return idx;
        } else{
            int fiisa = firstIndex(arr, idx + 1, x);
            return fiisa;
        }
    }

    /////////////
    public static int lastIndex(int[] arr, int idx, int x){
        if(idx == arr.length) return -1;

        int liisa = lastIndex(arr, idx + 1, x);
        if(liisa == -1){
            if(arr[idx] == x){
                return idx;
            } else {
                return -1;
            }
        }else{
            return liisa;
        }
    }

    /////////////
    public static int[] allIndices(int[] arr, int idx, int x, int fsf){
        if(idx == arr.length){
            return new int[fsf];
        }

        if(arr[idx] == x){
            int[] iarr = allIndices(arr, idx + 1, x, fsf + 1);
            iarr[fsf] = idx;
            return iarr;
        } else {
            int[] iarr = allIndices(arr, idx + 1, x, fsf);
            return iarr;
        }
    }

    /////////////
    public static ArrayList<String> getMazePathsWithJumps(int sr, int sc, int dr, int dc) {
        if(sr == dr && sc == dc){
            ArrayList<String> bres = new ArrayList<>();
            bres.add("");
            return bres;
        }

        ArrayList<String> paths = new ArrayList<>();

        // horizontal moves
        for(int ms = 1; ms <= dc - sc; ms++) {
            ArrayList<String> hpaths = getMazePathsWithJumps(sr, sc + ms, dr, dc);
            for(String hpath: hpaths){
                paths.add("h" + ms + hpath);
            }
        }

        // vertical moves
        for(int ms = 1; ms <= dr - sr; ms++) {
            ArrayList<String> vpaths = getMazePathsWithJumps(sr + ms, sc, dr, dc);
            for(String vpath: vpaths){
                paths.add("v" + ms + vpath);
            }
        }

        //diagonal moves
        for(int ms = 1; ms <= dr - sr && ms <= dc - sc; ms++) {
            ArrayList<String> dpaths = getMazePathsWithJumps(sr + ms, sc + ms, dr, dc);
            for(String dpath: dpaths){
                paths.add("d" + ms + dpath);
            }
        }

        return paths;
    }

    /////////////
    public static void printMPWithJumps(int sr, int sc, int dr, int dc, String psf){
       if(sr == dr && sc == dc){
            System.out.println(psf);
            return;
        }

        for(int ms = 1; ms <= dc - sc; ms++){
            printMPWithJumps(sr, sc + ms, dr, dc, psf + "h" + ms);
        }

        for(int ms = 1; ms <= dr - sr; ms++){
            printMPWithJumps(sr + ms, sc, dr, dc, psf + "v" + ms);
        }

        for(int ms = 1; ms <= dr - sr && ms <= dc - sc; ms++){
            printMPWithJumps(sr + ms, sc + ms, dr, dc, psf + "d" + ms);
        }
    }

    public static void main(String[] args){
        // pd(5);
        // pi(5);
        // pdi(5);
        // System.out.println(factorial(5));
        // System.out.println(powerLinear(2, 5));
        // System.out.println(powerLogarithmic(2, 5));
        // pzz(3);
        // toh(3, 10, 11, 12);

        // displayArray(new int[]{10, 20, 30, 40, 50}, 0);
        // displayArrayReverse(new int[]{10, 20, 30, 40, 50}, 0);
        // System.out.println(maxOfArray(new int[]{10, 20, 30, 40, 50}, 0));
        
        // System.out.println(gss("abc"));
        // System.out.println(getStairPaths(4));
        // System.out.println(getKPC("678"));
        // System.out.println(getMazePathsSol1(1, 1, 3, 3));
        // System.out.println(getMazePathsSol2(1, 1, 3, 3));

        // printSS("abc", "");
        // printKPC("78", "");
        // printSP(3, "");
        // printMP(1, 1, 3, 3, "");

        // System.out.println(power3(2, 3));

        // System.out.println(fib(5));

        // printPermutations("xyz", "");
        
        // printEncodings("123", "");

        // printTargetSumSubsets(new int[]{10, 20, 30}, 0, "", 0, 30);

        // int[][] arr = {{0, 1, 1}, {0, 0, 1}, {1, 0, 0}, {0, 1, 0}};
        // boolean[][] visited = new boolean[arr.length][arr[0].length]; //By default false everywhere
        // floodfill(arr, 0, 0, "", visited);

        // printKnightsTour(new int[5][5], 2, 0, 1);

        // printNQueens(new int[4][4], "", 0);

        // System.out.println(firstIndex(new int[]{10, 20, 30, 20, 40, 20, 40}, 0, 20));
        // System.out.println(lastIndex(new int[]{10, 20, 30, 20, 40, 20, 40}, 0, 20));
        // System.out.println(Arrays.toString(allIndices(new int[]{10, 20, 30, 20, 40, 20, 40}, 0, 20, 0)));
        // System.out.println(getMazePathsWithJumps(1,1,3,3));
        // printMPWithJumps(1, 1, 3, 3, "");

        ///////////////////////////understanding ascii, char relation
        // char ch = '3';
        // System.out.println(ch);
        // int ch1 = ch;
        // System.out.println(ch1);
        // int chv = ch - '0'; //ch = '3', chv = 51 - 48 = 3
        // // int chv = Integer.parseInt(ch+""); //chv = 3
        // System.out.println(chv);
        // int intCode = 'a' + chv - 1; //'a' + 3 - 1 = 97 + 3 - 1 = 99, whenever character is added to integer it becomes integer. So we need to typecast back the result(in integer) to char
        // System.out.println(intCode);
        // char code = (char) (intCode); // c
        // System.out.println(code);
    }
}