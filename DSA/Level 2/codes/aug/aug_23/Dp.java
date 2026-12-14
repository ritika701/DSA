import java.util.*;
public class Dp{

    ///////////////fib - rec, memoization, tabular
    public static int fib(int n) {
		if(n == 0 || n == 1) {
			return n;
		}
		
		int fnm1 = fib(n - 1);
		int fnm2 = fib(n - 2);
		int fn = fnm1 + fnm2;
		
		// System.out.println("Fib of " + n + " is " + fn);
		return fn;
	}
	
	public static int fibm(int n, int[] strg) {
		if(n == 0 || n == 1) {
			return n;
		}
		
		if(strg[n] != 0) {
			return strg[n];
		}
		
		int fnm1 = fibm(n - 1, strg);
		int fnm2 = fibm(n - 2, strg);
		int fn = fnm1 + fnm2;
		
		// System.out.println("Fib of " + n + " is " + fn);
		strg[n] = fn;
		return fn;
	}
	
	public static int fibt(int n) {
		int[] strg = new int[n + 1];
		strg[0] = 0;
		strg[1] = 1;
		
		for(int i = 2; i <= n; i++) {
			strg[i] = strg[i - 1] + strg[i - 2];
		}
		
		return strg[n];
	}

    ///////////////
    public static int climbStairs(int n) {
		if(n == 0) {
			return 1;
		} else if(n < 0) {
			return 0;
		}
		
		
		int pfnm1 = climbStairs(n - 1);
		int pfnm2 = climbStairs(n - 2);
		int pfnm3 = climbStairs(n - 3);
		int pfn = pfnm1 + pfnm2 + pfnm3;
		
		return pfn;
	}

    public static int climbStairsM(int n, int[] strg) {
		if(n == 0) {
			return 1;
		} else if(n < 0) {
			return 0;
		}
		
		if(strg[n] != 0) {
			return strg[n];
		}
		
		int pfnm1 = climbStairsM(n - 1, strg);
		int pfnm2 = climbStairsM(n - 2, strg);
		int pfnm3 = climbStairsM(n - 3, strg);
		int pfn = pfnm1 + pfnm2 + pfnm3;
		
		strg[n] = pfn;
		return pfn;
	}
	
	public static int climbStairsTab(int n) {
		int[] strg = new int[n + 1];
		
		strg[0] = 1;
		for(int i = 1; i <= n; i++) {
			if(i >= 3) {
				strg[i] = strg[i - 1] + strg[i - 2] + strg[i - 3];
			} else if(i == 2) {
				strg[i] = strg[i - 1] + strg[i - 2];
			} else if(i == 1) {
				strg[i] = strg[i - 1];
			}
		}
		
		return strg[n];
	}

    ///////////////
    public static void climbStairsVariable() {
		int[] arr = {3, 3, 0, 2, 1, 2, 4, 2, 0, 0};
		int[] strg = new int[arr.length + 1];
		
		strg[strg.length - 1] = 1;
		for(int i = strg.length - 2; i >= 0; i--) {
			for(int step = 1; step <= arr[i]; step++) {
				if(i + step < strg.length) {
					strg[i] += strg[i + step];
				}
			}
		}
		
		System.out.println(strg[0]);
	}

    ///////////////
    public static void minSteps(){
        int[] arr = {3, 3, 0, 2, 1, 2, 4, 2, 0, 0};
		Integer[] strg = new Integer[arr.length + 1];
		
		strg[strg.length - 1] = 0;
		for(int i = strg.length - 2; i >= 0; i--) {
			int min = Integer.MAX_VALUE;
			
			for(int step = 1; step <= arr[i]; step++) {
				if(i + step < strg.length && strg[i + step] != null) {
					min = Math.min(min, strg[i + step]);
				}
			}
			
			if(min != Integer.MAX_VALUE) {
				strg[i] = min + 1;
			} else {
				strg[i] = null;
			}
		}
		
		System.out.println(Arrays.toString(strg));
		System.out.println(strg[0]);
    }

    ///////////////
    public static void minMazePath(){
        int[][] prices = {
				{0, 1, 4, 2, 8, 2},
				{4, 3, 6, 5, 0, 4},
				{1, 2, 4, 1, 4, 6},
				{2, 0, 7, 3, 2, 2},
				{3, 1, 5, 9, 2, 4},
				{2, 7, 0, 8, 5, 1}
		};
		int[][] strg = new int[prices.length][prices[0].length];
		
		for(int i = strg.length - 1; i >= 0; i--) {
			for(int j = strg[0].length - 1; j >= 0; j--) {
				if(i == strg.length - 1 && j == strg[0].length - 1) {
					strg[i][j] = prices[i][j];
				} else if(i == strg.length - 1) {
					strg[i][j] = strg[i][j + 1] + prices[i][j];
				} else if(j == strg[0].length - 1) {
					strg[i][j] = strg[i + 1][j] + prices[i][j];
				} else {
					strg[i][j] = Math.min(strg[i][j + 1], strg[i + 1][j]) + prices[i][j];
				}
			}
		}
		
		System.out.println(strg[0][0]);
    }

    ///////////////
    public static void goldmine(){
        int[][] prices = {
				{0, 1, 4, 2, 8, 2},
				{4, 3, 6, 5, 0, 4},
				{1, 2, 4, 1, 4, 6},
				{2, 0, 7, 3, 2, 2},
				{3, 1, 5, 9, 2, 4},
				{2, 7, 0, 8, 5, 1}
		};
		int[][] strg = new int[prices.length][prices[0].length];
		
		int m = strg.length;
		int n = strg[0].length;
		
		for(int j = n - 1; j >= 0; j--) {
			for(int i = 0; i < m; i++) {
				if(j == n - 1) {
					strg[i][j] = prices[i][j];
				} else if(i == 0) {
					strg[i][j] = Math.max(strg[i][j + 1], strg[i + 1][j + 1]) + prices[i][j];
				} else if(i == m - 1) {
					strg[i][j] = Math.max(strg[i][j + 1], strg[i - 1][j + 1]) + prices[i][j];
				} else {
					strg[i][j] = Math.max(strg[i][j + 1], 
										  Math.max(strg[i + 1][j + 1], strg[i - 1][j + 1])) + prices[i][j];
				}
			}
		}
		
		int max = Integer.MIN_VALUE;
		for(int i = 0; i < m; i++) {
			max = Math.max(max, strg[i][0]);
		}
		System.out.println(max);
    }    

    public static void main(String[] args){
        int n = 6;
		int[] strg = new int[n + 1];

		// int fn = fib(n);
		// int fn = fibm(n, strg);
		// int fn = fibt(n);
		// System.out.println(fn);

        // int paths = climbStairs(n);
		// int paths = climbStairsM(n, strg);
		// int paths = climbStairsTab(n);
		// System.out.println(paths);

        // climbStairsVariable();

        // minSteps();

        // minMazePath();

        goldmine();

    }
}