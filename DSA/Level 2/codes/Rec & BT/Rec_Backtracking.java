import java.util.*;
public class Rec_Backtracking {
    //------------------------------------------26 oct, 2022------------------------------------------------------------------------------
    /////////////Permutation - 1
    public static void permutations(int[] boxes, int ci, int ti){ //ci -> current item, ti -> total items
        if(ci > ti){
            for(int box: boxes){
                System.out.print(box);
            }
            System.out.println();
            return;
        }
        
        for(int i = 0; i < boxes.length; i++){
            if(boxes[i] == 0){
                boxes[i] = ci;
                permutations(boxes, ci + 1, ti);
                boxes[i] = 0;
            }
        }
    }

    /////////////Permutations - 2
    public static void permutations2(int cb, int tb, int[] items, int ssf, int ts, String asf){ //cb - current box, tb - total boxes, ssf - selection so far, ts - total selection
        if(cb > tb){
            if(ssf == ts){
                System.out.println(asf);
            }
            return;
        }
        for(int i = 0; i < items.length; i++){
            if(items[i] == 0){
                items[i] = cb;
                permutations2(cb + 1, tb, items, ssf + 1, ts, asf + (i + 1));
                items[i] = 0;
            }
        }
        
        permutations2(cb + 1, tb, items, ssf, ts, asf + "0");
    }

    //------------------------------------------1 Nov, 2022------------------------------------------------------------------------------
    /////////////Combinations - 1
    public static void combinations(int cb, int tb, int ssf, int ts, String asf){
        if(cb > tb){
            if(ssf == ts){
                System.out.println(asf);
            }
            return;
        }
        
        combinations(cb + 1, tb, ssf + 1, ts, asf + "i");
        combinations(cb + 1, tb, ssf + 0, ts, asf + "-");
    }

    /////////////Combinations - 2
    public static void combinations2(int[] boxes, int ci, int ti, int lb){
        if(ci > ti){
            for(int i = 0; i < boxes.length; i++){
                System.out.print(boxes[i] == 0? "-": "i");
            }
            System.out.println();
            return;  
        }
        
        for(int b = lb + 1; b < boxes.length; b++){
            boxes[b] = ci;
            combinations2(boxes, ci + 1, ti, b);
            boxes[b] = 0;
        }
    }

    /////////////Queens Permutations - 2d As 2d - Queen Chooses
    public static void queensPermutations(int qpsf, int tq, int[][] chess){
        if(qpsf == tq){
            for(int i = 0; i < chess.length; i++){
                for(int j = 0; j < chess[i].length; j++){
                    if(chess[i][j] == 0){
                        System.out.print("-\t");
                    } else {
                        System.out.print("q" + chess[i][j] + "\t");
                    }
                }
                System.out.println();
            }
            System.out.println();
            return;
        }
        
        for(int i = 0; i < chess.length; i++){
            for(int j = 0; j < chess[i].length; j++){
                if(chess[i][j] == 0){
                    chess[i][j] = qpsf + 1;
                    queensPermutations(qpsf + 1, tq, chess);
                    chess[i][j] = 0;
                }
            }
        }
    }

    /////////////Queens Permutations - 2d As 2d - Box Chooses
    public static void queensPermutations2(int qpsf, int tq, int row, int col, String asf, boolean[] queens) {
        if(row == queens.length){
            if(qpsf == tq){
                System.out.println(asf);
                System.out.println();
            }
            return;
        }
        
        int nrow = 0;
        int ncol = 0;
        String sep = "";
        if(col == queens.length - 1){
            nrow = row + 1;
            ncol = 0;
            sep = "\n";
        } else {
            nrow = row;
            ncol = col + 1;
            sep = "\t";
        }
        
        for(int i = 0; i < queens.length; i++){
            if(queens[i] == false){
                queens[i] = true;
                queensPermutations2(qpsf + 1, tq, nrow, ncol, asf + "q" + (i + 1) + sep, queens);
                queens[i] = false;
            }
        }
        
        queensPermutations2(qpsf + 0, tq, nrow, ncol, asf + "-" + sep, queens);
    }

    /////////////Queens Combinations - 2d As 2d - Box Chooses
    public static void queensCombinations(int qpsf, int tq, int row, int col, String asf){
        // write your code here
        if(row == tq){
            if(qpsf == tq){
                System.out.println(asf);
            }
            return;
        }
        
        int nrow = 0;
        int ncol = 0;
        String sep = "";
        if(col == tq - 1){
            nrow = row + 1;
            ncol = 0;
            sep = "\n";
        } else {
            nrow = row;
            ncol = col + 1;
            sep = "";
        }
        
        queensCombinations(qpsf + 1, tq, nrow, ncol, asf + "q" + sep);
        queensCombinations(qpsf + 0, tq, nrow, ncol, asf + "-" + sep);
    }

    /////////////Queens Combinations - 2d As 2d - Queen Chooses
    public static void queensCombinations2(int qpsf, int tq, boolean[][] chess, int i, int j){
        if(qpsf == tq){
            for(int ii = 0; ii < chess.length; ii++){
                for(int jj = 0; jj < chess.length; jj++){
                    System.out.print(chess[ii][jj] == false? "-\t": "q\t");
                }
                System.out.println();
            }
            System.out.println();
            return;
        }
        
        for(int jj = j + 1; jj < chess[0].length; jj++){
            chess[i][jj] = true; //No need to check if chess[i][j] is false. Aage aage bitha rahe h toh nahi bithaya hoga.
            queensCombinations2(qpsf + 1, tq, chess, i, jj);
            chess[i][jj] = false;
        }
        
        for(int ii = i + 1; ii < chess.length; ii++){
            for(int jj = 0; jj < chess[0].length; jj++){
                chess[ii][jj] = true;
                queensCombinations2(qpsf + 1, tq, chess, ii, jj);
                chess[ii][jj] = false;                
            }
        }
    }

    //------------------------------------------3 Nov, 2022------------------------------------------------------------------------------
    /////////////Queens Combinations - 2d As 1d - Queen Chooses
    public static void queensCombinations2dAs1d(int qpsf, int tq, boolean[][] chess, int lcno) { //lcno - last cell number
        if(qpsf == tq){
            for(int i = 0; i < chess.length; i++){
                for(int j = 0; j < chess.length; j++){
                    if(chess[i][j] == true){
                        System.out.print("q\t");
                    } else {
                        System.out.print("-\t");
                    }
                }
                System.out.println();
            }
            System.out.println();
            return;
        }
        
        for(int i = lcno + 1; i < tq * tq; i++){
            int row = i / tq;
            int col = i % tq;
            chess[row][col] = true;
            queensCombinations2dAs1d(qpsf + 1, tq, chess, i);
            chess[row][col] = false;
        }
    }

    /////////////Nqueens Permutations - 2d As 1d - Queen Chooses
    public static boolean IsQueenSafe(int[][] chess, int row, int col) {
        // write your code here
        for(int i = row, j = col; i >= 0; i--){
            if(chess[i][j] != 0){
                return false;
            }
        }
        
        for(int i = row, j = col; i < chess.length; i++){
            if(chess[i][j] != 0){
                return false;
            }
        }
        
        for(int i = row, j = col; j >= 0; j--){
            if(chess[i][j] != 0){
                return false;
            }
        }
        
        for(int i = row, j = col; j < chess.length; j++){
            if(chess[i][j] != 0){
                return false;
            }
        }
        
        for(int i = row, j = col; i >= 0 && j >= 0; i--, j--){
            if(chess[i][j] != 0){
                return false;
            }
        }
        
        for(int i = row, j = col; i < chess.length && j < chess.length; i++, j++){
            if(chess[i][j] != 0){
                return false;
            }
        }
        
        for(int i = row, j = col; i >= 0 && j < chess.length; i--, j++){
            if(chess[i][j] != 0){
                return false;
            }
        }
        
        for(int i = row, j = col; i < chess.length && j >= 0; i++, j--){
            if(chess[i][j] != 0){
                return false;
            }
        }
        
        return true;
    }

    public static void nqueensPerm(int qpsf, int tq, int[][] chess) {
        // write your code here
        if(qpsf == tq){
            for(int i = 0; i < chess.length; i++){
                for(int j = 0; j < chess.length; j++){
                    if(chess[i][j] == 0){
                        System.out.print("-\t");
                    } else {
                        System.out.print("q" + chess[i][j] + "\t");
                    }
                }
                System.out.println();
            }
            System.out.println();
            return;
        }
        
        for(int i = 0; i < tq * tq; i++){
            int row = i / tq;
            int col = i % tq;
            
            if(chess[row][col] == 0 && IsQueenSafe(chess, row, col) == true){
                chess[row][col] = qpsf + 1;
                nqueensPerm(qpsf + 1, tq, chess);
                chess[row][col] = 0;
            }
        }
    }

    /////////////Nqueens Combinations - 2d As 1d - Queen Chooses
    public static boolean IsQueenSafe2(boolean[][] chess, int row, int col) {
        // write your code here
        for(int i = row, j = col; i >= 0; i--){
            if(chess[i][j] != false){
                return false;
            }
        }
        
        for(int i = row, j = col; i < chess.length; i++){
            if(chess[i][j] != false){
                return false;
            }
        }
        
        for(int i = row, j = col; j >= 0; j--){
            if(chess[i][j] != false){
                return false;
            }
        }
        
        for(int i = row, j = col; j < chess.length; j++){
            if(chess[i][j] != false){
                return false;
            }
        }
        
        for(int i = row, j = col; i >= 0 && j >= 0; i--, j--){
            if(chess[i][j] != false){
                return false;
            }
        }
        
        for(int i = row, j = col; i < chess.length && j < chess.length; i++, j++){
            if(chess[i][j] != false){
                return false;
            }
        }
        
        for(int i = row, j = col; i >= 0 && j < chess.length; i--, j++){
            if(chess[i][j] != false){
                return false;
            }
        }
        
        for(int i = row, j = col; i < chess.length && j >= 0; i++, j--){
            if(chess[i][j] != false){
                return false;
            }
        }
        
        return true;
    }

    public static void nqueensComb(int qpsf, int tq, boolean[][] chess, int lcno) { //this code was already written in the pepcoding editor and only IsQueenSafe2 code needs to be written
        if (qpsf == tq) {
            for (int row = 0; row < chess.length; row++) {
                for (int col = 0; col < chess.length; col++) {
                    System.out.print(chess[row][col] ? "q\t" : "-\t");
                }
                System.out.println();
            }
            System.out.println();
            return;
        }

        for (int i = lcno + 1; i < chess.length * chess.length; i++) {
            int row = i / chess.length;
            int col = i % chess.length;

            if (chess[row][col] == false && IsQueenSafe2(chess, row, col)) { //No need to check if queen sitting or not in comb. so chess[row][col] == false check not needed ?
                chess[row][col] = true;
                nqueensComb(qpsf + 1, tq, chess, row * chess.length + col); //lcno = i ?
                chess[row][col] = false;
            }
        }
    }

    /////////////Nknights Combinations - 2d As 1d - Knight Chooses
    static int[][] dirs = {{-2, 1}, {-1, 2}, {1, 2}, {2, 1}, {2, -1}, {1, -2}, {-1, -2}, {-2, -1}};
    public static boolean IsKnightSafe(boolean[][] chess, int i, int j) {
        // write your code here
        for(int[] dir: dirs){
            int ii = i + dir[0];
            int jj = j + dir[1];
            if(ii >= 0 && ii < chess.length && jj >= 0 && jj < chess.length && chess[ii][jj] == true){
                return false;
            }
        }
        
        return true;
    }

    public static void nknights(int kpsf, int tk, boolean[][] chess, int lcno) {//this code was already written in the pepcoding editor and only IsKnightSafe code needs to be written
        if (kpsf == tk) {
            for (int row = 0; row < chess.length; row++) {
                for (int col = 0; col < chess.length; col++) {
                    System.out.print(chess[row][col] ? "k\t" : "-\t");
                }
                System.out.println();
            }
            System.out.println();
            return;
        }

        for (int i = lcno + 1; i < chess.length * chess.length; i++) {
            int row = i / chess.length;
            int col = i % chess.length;

            if (chess[row][col] == false && IsKnightSafe(chess, row, col)) {
                chess[row][col] = true;
                nknights(kpsf + 1, tk, chess, row * chess.length + col);
                chess[row][col] = false;
            }
        }
    }

    /////////////Solve Sudoku
    public static void display(int[][] board){
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean IsSafe(int[][] board, int i, int j, int val){
        for(int jj = 0; jj < board[0].length; jj++){ //check row
            if(board[i][jj] == val){
                return false;
            }
        }    
        
        for(int ii = 0; ii < board.length; ii++){ //check column
            if(board[ii][j] == val){
                return false;
            }
        }
        
        int ii = i / 3 * 3; //corner of submatrix
        int jj = j / 3 * 3;

        for(int ci = 0; ci < 3; ci++){ //check submatrix
            for(int cj = 0; cj < 3; cj++){
                if(board[ii + ci][jj + cj] == val){
                    return false;
                }
            }
        }
        
        return true;
    }
    
    
    public static void solveSudoku(int[][] board, int i, int j) {
        if(i == board.length){
            display(board);
            return;
        }
        
        int ni = 0;
        int nj = 0;
        
        if(j == board[0].length - 1){
            ni = i + 1;
            nj = 0;
        } else {
            ni = i;
            nj = j + 1;
        }
        
        if(board[i][j] != 0){ //If non zero value exsists then no need to do anything
            solveSudoku(board, ni, nj); 
        } else {
            for(int val = 1; val <= 9; val++){
                if(IsSafe(board, i, j, val) == true){
                    board[i][j] = val;
                    solveSudoku(board, ni, nj);
                    board[i][j] = 0;
                }
            }
        }
    }

    //------------------------------------------8 Nov, 2022------------------------------------------------------------------------------
    /////////////Josephus Problem
    public static int josephusProblem(int n, int k){
        //write your code here
        if(n == 1){
            return 0;
        }
        
        int x = josephusProblem(n - 1, k);
        int y = (x + k) % n;
        return y;
    }

    /////////////Crossword Puzzle
    public static void crosswordPuzzle(char[][] arr, String[] words, int vidx) {
        if(vidx == words.length){
            print(arr);
            return;
        }

        String word = words[vidx];
        
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                if(arr[i][j] == '-' || arr[i][j] == word.charAt(0)){
                    if(canPlaceWordHori(arr, i, j, word) == true){
                        boolean[] res = placeWordHori(arr, i, j, word);
                        crosswordPuzzle(arr, words, vidx + 1);
                        unplaceWordHori(arr, i, j, res);
                    }
                    
                    if(canPlaceWordVert(arr, i, j, word) == true){
                        boolean[] res = placeWordVert(arr, i, j, word);
                        crosswordPuzzle(arr, words, vidx + 1);
                        unplaceWordVert(arr, i, j, res);
                    }
                }
            }
        }
    }
    
    static void unplaceWordHori(char[][] arr, int i, int j, boolean[] res){
        for(int k = 0; k < res.length; k++){
            if(res[k] == true){
                arr[i][j + k] = '-';
            } 
        }
    }
    
    static void unplaceWordVert(char[][] arr, int i, int j, boolean[] res){
        for(int k = 0; k < res.length; k++){
            if(res[k] == true){
                arr[i + k][j] = '-';
            } 
        }
    }
    
    static boolean[] placeWordHori(char[][] arr, int i, int j, String word){ //return a boolean array. Hamne character place kiya (true) ya phele se pada tha (false). Unplace karenge toh phele se place kiye words nahi uda sakte. 
        boolean[] res = new boolean[word.length()];
        
        for(int k = 0; k < word.length(); k++){
            char ch = word.charAt(k);
            if(arr[i][j + k] == '-'){
                arr[i][j + k] = ch;
                res[k] = true;
            } 
        }
        
        return res;
    }
    
    static boolean[] placeWordVert(char[][] arr, int i, int j, String word){
        boolean[] res = new boolean[word.length()];
        
        for(int k = 0; k < word.length(); k++){
            char ch = word.charAt(k);
            if(arr[i + k][j] == '-'){
                arr[i + k][j] = ch;
                res[k] = true;
            } 
        }
        
        return res;
    }
    
    static boolean canPlaceWordHori(char[][] arr, int i, int j, String word){
        for(int k = 0; k < word.length(); k++){
            char ch = word.charAt(k);
            if(j + k < arr[0].length && (arr[i][j + k] == '-' || arr[i][j + k] == ch)){
                continue;
            } else {
                return false;
            }
        }
        
        return true;
    }
    
    static boolean canPlaceWordVert(char[][] arr, int i, int j, String word){
        for(int k = 0; k < word.length(); k++){
            char ch = word.charAt(k);
            if(i + k < arr.length && (arr[i + k][j] == '-' || arr[i + k][j] == ch)){
                continue;
            } else {
                return false;
            }
        }
        
        return true;
    }

    public static void print(char[][] arr) {
        for (int i = 0 ; i < arr.length; i++) {
            for (int j = 0 ; j < arr.length; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }

    /////////////Cryptarithmetic
    public static void cryptarithmetic(String s1, String s2, String s3) {
        HashMap<Character, Integer> charIntMap = new HashMap<>();
        String unique = "";
        for (int i = 0; i < s1.length(); i++) {
            if (!charIntMap.containsKey(s1.charAt(i))) {
                charIntMap.put(s1.charAt(i), -1);
                unique += s1.charAt(i);
            }
        }

        for (int i = 0; i < s2.length(); i++) {
            if (!charIntMap.containsKey(s2.charAt(i))) {
                charIntMap.put(s2.charAt(i), -1);
                unique += s2.charAt(i);
            }
        }

        for (int i = 0; i < s3.length(); i++) {
            if (!charIntMap.containsKey(s3.charAt(i))) {
                charIntMap.put(s3.charAt(i), -1);
                unique += s3.charAt(i);
            }
        }

        boolean[] usedNumbers = new boolean[10];
        solution(unique, 0, charIntMap, usedNumbers, s1, s2, s3);
    }


    public static int getNum(String s, HashMap<Character, Integer> map){
        String num = "";
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            int x = map.get(ch);
            num += x;
        }
        
        return Integer.parseInt(num);
    }
    
    public static void solution(String unique, int idx, 
                                HashMap<Character, Integer> charIntMap, boolean[] usedNumbers, 
                                String s1, String s2, String s3) {
        if(idx == unique.length()){
            int n1 = getNum(s1, charIntMap);
            int n2 = getNum(s2, charIntMap);
            int n3 = getNum(s3, charIntMap);
            if(n1 + n2 == n3){
                for(char ch = 'a'; ch <= 'z'; ch++){
                    if(charIntMap.containsKey(ch))
                    System.out.print(ch + "-" + charIntMap.get(ch) + " ");
                }
                System.out.println();
            }
            return;
        }
        
        char ch = unique.charAt(idx);
        for(int o = 0; o <= 9; o++){
            if(usedNumbers[o] == false){
                charIntMap.put(ch, o);
                usedNumbers[o] = true;
                solution(unique, idx + 1, charIntMap, usedNumbers, s1, s2, s3);
                charIntMap.put(ch, -1);
                usedNumbers[o] = false;
            }
        }
    }

    /////////////Lexicographical Numbers
    static void lexico(int i, int n){
	    if(i > n){
	        return;
	    }
	    System.out.println(i);
	    for(int k = 0; k <= 9; k++){
	        lexico(10 * i + k, n);
	    }
	}

    /////////////Friends Pairing - 2
    static int counter = 1;

    public static void friendsPairing2(int i, int n, boolean[] used, String asf) {
        // write your code here
        if(i > n){
            System.out.println(counter + "." + asf);
            counter++;
            return;
        }
        
        if(used[i] == true){
            friendsPairing2(i + 1, n, used, asf);
        } else {
            used[i] = true;
            friendsPairing2(i + 1, n, used, asf + "(" + i + ") ");
            used[i] = false;
            
            for(int j = 1; j < used.length; j++){
                if(used[j] == false && i != j){
                    used[i] = true;
                    used[j] = true;
                    friendsPairing2(i + 1, n, used, asf + "(" + i + "," + j + ") ");
                    used[i] = false;
                    used[j] = false;
                }
            }
        }
    }

    //------------------------------------------12 Nov, 2022------------------------------------------------------------------------------
    /////////////K Subsets With Equal Sum
    public static void kSubsetsWithEqualSum(int n, int[] arr, int k){
        int sum = 0;
		for(int i =  0 ; i < arr.length; i++) {
			sum += arr[i];
		}

		// if k is equal to 1, then whole array is your answer 
		if(k == 1) {
			System.out.print("[");
			for(int i = 0 ; i  < arr.length; i++) {
				System.out.print(arr[i] + ", ");
			}
			System.out.println("]");
			return;
		}

		//if there are more subsets than no. of elements in array or sum of all elements is not divisible by k
		if(k > n || sum % k != 0) {
			System.out.println("-1");
			return;
		}

		int[] subsetSum = new int[k];
		ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
		for(int i = 0; i < k; i++) {
			ans.add(new ArrayList<>());
		}
		solution2(arr,0,n,k,subsetSum,0,ans);
    }

    public static void solution2(int[] arr, int vidx,int n , int k,int[] subsetSum,int ssssf, ArrayList<ArrayList<Integer>> ans) {
		//write your code here
		if(vidx == arr.length){
		    int sum = subsetSum[0];
		    boolean flag = true;
		    for(int i = 1; i < k; i++){
		        if(subsetSum[i] != sum){
		            flag = false;
		            break;
		        }
		    }
		    
		    if(flag){
		        for(ArrayList<Integer> set: ans){
		            System.out.print(set + " ");
		        }
		        System.out.println();
		    }
		    
		    
		    return;
		}
		
		for(int i = 0; i < k; i++){
		    if(ans.get(i).size() > 0){
    		    ans.get(i).add(arr[vidx]);
    		    subsetSum[i] += arr[vidx];
    		    solution2(arr, vidx + 1, n, k, subsetSum, ssssf, ans);
    		    subsetSum[i] -= arr[vidx];
    		    ans.get(i).remove(ans.get(i).size() - 1);
		    } else {
		        ans.get(i).add(arr[vidx]);
    		    subsetSum[i] += arr[vidx];
    		    solution2(arr, vidx + 1, n, k, subsetSum, ssssf + 1, ans);
    		    subsetSum[i] -= arr[vidx];
    		    ans.get(i).remove(ans.get(i).size() - 1);
		        break;
		    }
		}
	}

    /////////////Abbreviation Using Backtracking
    public static void abbreviationUsingBacktracking(String str, String asf,int count, int pos){
        //write your code here
        if(pos == str.length()){
            if(count > 0){
                asf = asf + count;
            }
            System.out.println(asf);
            return;
        }
        
        char ch = str.charAt(pos);
        abbreviationUsingBacktracking(str, asf + (count != 0? count+"": "") + ch, 0, pos + 1);
        abbreviationUsingBacktracking(str, asf, count + 1, pos + 1);
    }

    /////////////Largest Number Possible After At Most K Swaps
    static String max;
	public static void findMaximum(String str, int k) {
		//write your code here
		if(k == 0){
		    return;
		}
		
		
		for(int i = 0; i < str.length() - 1; i++){
		    for(int j = i + 1; j < str.length(); j++){
		        if(str.charAt(j) > str.charAt(i)){
		            str = swap(str, i, j);
		            
		            if(Integer.parseInt(str) > Integer.parseInt(max)){
		                max = str;
		            }
		            
		            findMaximum(str, k - 1);
		            
		            str = swap(str, i, j);
		        }
		    }
		}
		
	}
	
	static String swap(String s, int i, int j){
	    StringBuilder sb = new StringBuilder(s);
	    char chi = sb.charAt(i);
	    char chj = sb.charAt(j);
	    sb.setCharAt(i, chj);
	    sb.setCharAt(j, chi);
	    return sb.toString();
	}

    /////////////Remove Invalid Parenthesis
    public static void removeInvalidParenthesis(String str, int minRemoval, HashSet<String> ans) {
		//write your code here
		if(IsValid(str)){ //shouldnt we put this inside if(minRemoval == 0){}?, as the exp will be valid when minRemoval == 0. Why to call IsValid fun after every removal ?
		    if(!ans.contains(str)){
		        System.out.println(str);
		        ans.add(str);
		    }
		    return;
		}
		
		if(minRemoval == 0){
		    return;
		}
		
		for(int i = 0; i < str.length(); i++){
		    StringBuilder sb = new StringBuilder(str);
		    sb.deleteCharAt(i);
		    removeInvalidParenthesis(sb.toString(), minRemoval - 1, ans);
		}
	}
	
	public static boolean IsValid(String  str){
	    Stack<Character> st = new Stack<>();
		for(int i = 0; i < str.length(); i++){
		    char ch = str.charAt(i);
		    if(ch == '('){
		        st.push(ch);
		    } else {
		        if(st.size() == 0){
		            return false;
		        } else {
		            st.pop();
		        }
		    }
		}
		
		return st.size() == 0;
	}

	public static int getMin(String str){
		//write your code here
		Stack<Character> st = new Stack<>();
		for(int i = 0; i < str.length(); i++){
		    char ch = str.charAt(i);
		    if(ch == '('){
		        st.push(ch);
		    } else {
		        if(st.size() == 0 || st.peek() == ')'){
		            st.push(ch);
		        } else {
		            st.pop();
		        }
		    }
		}
		
		return st.size();
	}

    /////////////Word Break - I
    public static void wordBreak(String str, String ans, HashSet<String> dict){
		// write your code here
		if(str.length() == 0){
		    System.out.println(ans);
		    return;
		}
		
		for(int i = 0; i < str.length(); i++){
		    String pre = str.substring(0, i + 1);
		    if(dict.contains(pre)){
		        wordBreak(str.substring(i + 1), ans + pre + " ", dict);
		    }
		}
	}

    //------------------------------------------13 Nov, 2022------------------------------------------------------------------------------


    public static void main(String[] args){
        // permutations(new int[3], 1, 2);
        // permutations2(1, 3, new int[2], 0, 2, "");
        // combinations(1, 3, 0, 2, "");
        // combinations2(new int[3], 1, 2, -1);
        // queensPermutations(0, 2, new int[2][2]);
        // queensPermutations2(0, 2, 0, 0, "", new boolean[2]);
        // queensCombinations(0, 2, 0, 0, "");
        // queensCombinations2(0, 2, new boolean[2][2], 0, -1);
        // queensCombinations2dAs1d(0, 2, new boolean[2][2], -1);
        // nqueensPerm(0, 4, new int[4][4]);
        // nqueensComb(0, 4, new boolean[4][4], -1);
        // nknights(0, 2, new boolean[2][2], -1);

        // int[][] arr = {
        //     {3, 0, 6, 5, 0, 8, 4, 0, 0},
        //     {5, 2, 0, 0, 0, 0, 0, 0, 0},
        //     {0, 8, 7, 0, 0, 0, 0, 3, 1},
        //     {0, 0, 3, 0, 1, 0, 0, 8, 0},
        //     {9, 0, 0, 8, 6, 3, 0, 0, 5},
        //     {0, 5, 0, 0, 9, 0, 6, 0, 0},
        //     {1, 3, 0, 0, 0, 0, 2, 5, 0},
        //     {0, 0, 0, 0, 0, 0, 0, 7, 4},
        //     {0, 0, 5, 2, 0, 6, 3, 0, 0}
        // };
        // solveSudoku(arr, 0, 0);

        // System.out.println(josephusProblem(6, 4));

        // char[][] arr1 = new char[10][10];
        // String[] strs = {"+-++++++++", "+-++++++++", "+-++++++++", "+-----++++", "+-+++-++++", "+-+++-++++", "+++++-++++", "++------++", "+++++-++++", "+++++-++++"};
        // for (int i = 0 ; i < arr1.length; i++) {
        //     String str = strs[i];
        //     arr1[i] = str.toCharArray();
        // }
        // String[] words = {"LONDON", "DELHI", "ICELAND", "ANKARA"};
        // print(arr1);
        // System.out.println();
        // crosswordPuzzle(arr1, words, 0);

        // cryptarithmetic("team", "pep", "toppr");

        // for(int i = 1; i <= 9; i++){
		//     lexico(i, 14);
		// }

        // friendsPairing2(1, 3, new boolean[4], "");
        // kSubsetsWithEqualSum(6, new int[]{1, 2, 3, 4, 5, 6}, 3);
        // abbreviationUsingBacktracking("pep", "", 0, 0);

        // String str = "1234567";
        // max = str;
        // findMaximum(str, 4);
		// System.out.println(max);
    
        // removeInvalidParenthesis("()())()", getMin("()())()"),new HashSet<>());

        // HashSet<String> dict = new HashSet<>();
        // dict.add("i");
        // dict.add("like");
        // dict.add("pep");
        // dict.add("coding");
        // dict.add("pepper");
        // dict.add("eating");
        // dict.add("mango");
        // dict.add("man");
        // dict.add("go");
        // dict.add("in");
        // dict.add("pepcoding");
		// wordBreak("ilikepeppereatingmangoinpepcoding", "", dict);
    }
}