import java.util.*;

class Dp{
    //---------------------------------------03_Sept_2022-----------------------------------------------------------------------------
    ///////////////// Matrix Chain Multiplication
    static int matrixMultiplication(int N, int arr[]){
        int[][] dp = new int[arr.length - 1][arr.length - 1];
        
        for(int g = 0; g < dp.length; g++){
            for(int i = 0, j = g; j < dp[0].length; i++, j++){
                if(g == 0){ //no multiplication required for single matrix
                    dp[i][j] = 0;
                } else if(g == 1){
                    dp[i][j] = arr[i] * arr[j] * arr[j + 1];
                } else {
                   // bawaal 
                   int min = Integer.MAX_VALUE;
                   for(int k1 = 1, k2 = g; k1 <= g; k1++, k2--){
                       int left = dp[i][j - k2]; // arr[i] * arr[j - k2 + 1]
                       int right = dp[i + k1][j]; // arr[i + k1] * arr[ j + 1]
                       int multc = arr[i] * arr[j + 1] * arr[i + k1];
                       
                       min = Math.min(min, left + right + multc);
                   }
                   dp[i][j] = min;
                }
            }
        }
        
        
        return dp[0][dp[0].length - 1];
    }

    //---------------------------------------06_Sept_2022-----------------------------------------------------------------------------
    /////////////////Optimal Binary Search Tree
    static int optimalSearchTree(int keys[], int freq[], int n){
        int[][] dp = new int[keys.length][keys.length];
        int[] psa = new int[freq.length];
        psa[0] = freq[0];
        for(int i = 1; i < freq.length; i++){
            psa[i] = psa[i - 1] + freq[i];
        }
        
        for(int g = 0; g < dp[0].length; g++){
            for(int i = 0, j = g; j < dp[0].length; i++, j++){
                if(g == 0){
                    dp[i][j] = freq[i];
                } else if(g == 1){
                    dp[i][j] = Math.min(1 * freq[i] + 2 * freq[j], 2 * freq[i] + 1 * freq[j]);
                } else {
                    dp[i][j] = Integer.MAX_VALUE;
                    
                    for(int k2 = g + 1, k1 = 1; k2 >= 1; k2--, k1++){
                        int left = (j - k2) == -1? 0: dp[i][j - k2];
                        int right = (i + k1) == dp.length? 0: dp[i + k1][j];
                        int factor = psa[j] - (i > 0? psa[i - 1]: 0);
                        
                        dp[i][j] = Math.min(dp[i][j], left + right + factor);
                    }
                }
            }
        }
        
        return dp[0][dp[0].length - 1];
    }

    //---------------------------------------07_Sept_2022-----------------------------------------------------------------------------
    /////////////////Burst Balloons
    public static int maxCoins(int[] nums) {
        int[][] dp = new int[nums.length][nums.length];
        
        for(int g = 0; g < dp[0].length; g++){
            for(int i = 0, j = g; j < dp[0].length; i++, j++){
                
                for(int lk = g + 1, rk = 1; lk >= 1; lk--, rk++){
                    int left = (lk == g + 1? 0: dp[i][j - lk]);
                    int right = (rk == g + 1? 0: dp[i + rk][j]);
                    int val = (i - 1 >= 0? nums[i - 1]: 1) * 
                              nums[i + rk - 1] * 
                              (j + 1 < nums.length? nums[j + 1]: 1);
                    
                    dp[i][j] = Math.max(dp[i][j], left + right + val);
                }
                
            }
        }
        
        return dp[0][dp[0].length - 1];
    }

    /////////////////Minimum Score Triangulation of Polygon
    public static int minScoreTriangulation(int[] arr) {
        int[][] dp = new int[arr.length][arr.length];
        
        for(int g = 0; g < dp[0].length; g++){
            for(int i = 0, j = g; j < dp[0].length; i++, j++){
                if(g == 0){
                    dp[i][j] = 0;
                } else if(g == 1){
                    dp[i][j] = 0;
                } else if(g == 2){
                    dp[i][j] = arr[i] * arr[i + 1] * arr[i + 2];
                } else {
                   dp[i][j] = Integer.MAX_VALUE;
                    
                    for(int lk = g - 1, rk = 1; lk >= 1; lk--, rk++){
                        int left = dp[i][j - lk];
                        int right = dp[i + rk][j];
                        int value = arr[i] * arr[i + rk] * arr[j];
                        dp[i][j] = Math.min(dp[i][j], left + right + value);
                    }
                }
            }
        }
        
        return dp[0][dp[0].length - 1];
    }

    //---------------------------------------09_Sept_2022-----------------------------------------------------------------------------
    /////////////////Longest Common Substring
    static int longestCommonSubstr(String S1, String S2, int n, int m){
        int res = 0;
        
        int[][] dp = new int[S1.length() + 1][S2.length() + 1];
        for(int i = 1; i < dp.length; i++){
            for(int j = 1; j < dp[0].length; j++){
                if(S1.charAt(i - 1) == S2.charAt(j - 1)){
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else{
                    dp[i][j] = 0;
                }
                res = Math.max(res, dp[i][j]);
            }
        }
        
        return res;
    }

    /////////////////Palindromic Substrings
    public static int countSubstrings(String s) {
        boolean[][] dp = new boolean[s.length()][s.length()];
        int res = 0;
        
        for(int g = 0; g < dp[0].length; g++){
            for(int i = 0, j = g; j < dp[0].length; i++, j++){
                if(g == 0){
                    dp[i][j] = true;
                } else if(g == 1){
                    dp[i][j] = s.charAt(i) == s.charAt(j);
                } else {
                    dp[i][j] = s.charAt(i) == s.charAt(j) && dp[i + 1][j - 1];
                }
                
                if(dp[i][j]){
                    res++;
                }
            }
        }
        
        return res;
    }

    /////////////////Longest Palindromic Substring
    public static String longestPalindrome(String s) {
        boolean[][] dp = new boolean[s.length()][s.length()];
        String res = "";
        
        for(int g = 0; g < dp[0].length; g++){
            for(int i = 0, j = g; j < dp[0].length; i++, j++){
                if(g == 0){
                    dp[i][j] = true;
                } else if(g == 1){
                    dp[i][j] = s.charAt(i) == s.charAt(j);
                } else {
                    dp[i][j] = s.charAt(i) == s.charAt(j) && dp[i + 1][j - 1];
                }
                
                if(dp[i][j]){
                    res = s.substring(i, j + 1);
                }
            }
        }
        
        return res;
    }

    /////////////////Count Palindromic Subsequences
    static long MOD = 1000000007;

    static long countPS(String str){
        long[][] dp = new long[str.length()][str.length()];

        for(int g = 0; g < dp[0].length; g++){
            for(int i = 0, j = g; j < dp[0].length; i++, j++){
                if(g == 0){
                    dp[i][j] = 1;
                }else {
                    if(str.charAt(i) == str.charAt(j)){
                        dp[i][j] = (dp[i + 1][j] + dp[i][j - 1] + 1) % MOD;
                    } else {
                        dp[i][j] = (dp[i + 1][j] + dp[i][j - 1] - dp[i + 1][j - 1] + MOD) % MOD;
                    }
                }
            }
        }

        return dp[0][dp[0].length-1];
    }

    //---------------------------------------11_Sept_2022-----------------------------------------------------------------------------
    /////////////////Longest Palindromic Subsequence
    public static int longestPalindromeSubseq(String s) {
        int[][] dp = new int[s.length()][s.length()];
        
        for(int g = 0; g < dp[0].length; g++){
            for(int i = 0, j = g; j < dp[0].length; i++, j++){
                if(g == 0){
                    dp[i][j] = 1;
                } else if(g == 1){
                    dp[i][j] = s.charAt(i) == s.charAt(j)? 2: 1;
                } else {
                    if(s.charAt(i) == s.charAt(j)){
                        dp[i][j] = dp[i + 1][j - 1] + 2;
                    } else {
                        dp[i][j] = Math.max(dp[i][j - 1], dp[i + 1][j]);
                    }
                }
            }
        }
        
        return dp[0][dp[0].length - 1];
    }

    /////////////////Longest Common Subsequence
    public static int longestCommonSubsequence(String text1, String text2) {
        int[][] dp = new int[text1.length() + 1][text2.length() + 1];
        
        for(int i = dp.length - 2; i >= 0; i--){
            for(int j = dp[0].length - 2; j >= 0; j--){
                if(text1.charAt(i) == text2.charAt(j)){
                    dp[i][j] = 1 + dp[i + 1][j + 1];
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j + 1]);
                }
            }
        }
        
        return dp[0][0];
    }

    /////////////////Palindrome Partitioning
    static boolean[][] ip;

    public static List<List<String>> partition(String s) {
        IsPalindrome(s);
        List<List<String>>[] dp = new List[s.length()];
        return helper(s, s.length() - 1, dp);
    }
    
    static void IsPalindrome(String s){
        ip = new boolean[s.length()][s.length()];
        for(int g= 0; g < ip[0].length; g++){
            for(int i = 0, j = g; j < ip[0].length; i++, j++){
                if(g == 0){
                    ip[i][j] = true;
                } else if(g == 1){
                    ip[i][j] = s.charAt(i) == s.charAt(j);
                } else {
                   ip[i][j] = s.charAt(i) == s.charAt(j) && ip[i + 1][j - 1] == true; 
                }
            }
        }
    }
    
    public static List<List<String>> helper(String s, int j, List[] dp){
        if(j < 0){
            List<List<String>> bres = new ArrayList<>();
            List<String> blist = new ArrayList<>();
            bres.add(blist);
            return bres;
        } 
        
        if(dp[j] != null){
            return (List<List<String>>)dp[j];
        }
      
        
        List<List<String>> mres = new ArrayList<>();
        
        for(int i = j; i >= 0; i--){
            if(ip[i][j] == true){
                String palin = s.substring(i, j + 1);
                
                List<List<String>> rres = helper(s, i - 1, dp);
                for(List<String> rlist: rres){
                    ArrayList<String> mlist = new ArrayList<>(rlist);
                    mlist.add(palin);
                    mres.add(mlist);
                }
            }
        }
        
        dp[j] = mres;
        return mres;
    }

    /////////////////Palindrome Partitioning II

    /////////////////Number of subsequences of the form a^i b^j c^k
    public static void numOfSq_abc(String str) {
        int ca = 0;
        int cab = 0;
        int cabc = 0;
        
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(ch == 'a'){
                ca = 2 *ca + 1;
            } else if(ch == 'b'){
                cab = 2 *cab  + ca;
            } else if(ch == 'c'){
                cabc = 2 *cabc + cab;
            }
        }
        
        System.out.println(cabc);
    }

    //---------------------------------------12_Sept_2022-----------------------------------------------------------------------------
    /////////////////Ugly Number
    public static boolean isUgly(int n) {
        if(n == 0){
            return false;
        }
        
        int[] divs = {2, 3, 5};
        for(int div: divs){
            while(n % div == 0){
                n = n / div;
            }
        }
        
        return n == 1;
    }

    /////////////////Ugly Number II
    public static int nthUglyNumber(int n) {
        int[] dp = new int[n + 1];
        dp[1] = 1;
        
        int p2 = 1;
        int p3 = 1;
        int p5 = 1;
        
        for(int i = 2; i < dp.length; i++){
            int f2 = dp[p2] * 2;
            int f3 = dp[p3] * 3;
            int f5 = dp[p5] * 5;
            
            dp[i] = Math.min(f2, Math.min(f3, f5));
            
            if(dp[i] == f2){
                p2++;
            }
            if(dp[i] == f3){
                p3++;
            }
            if(dp[i] == f5){
                p5++;
            }
        }
        
        return dp[n];
    }

    /////////////////Super Ugly Number
    public static int nthSuperUglyNumber(int n, int[] primes) {
        long[] dp = new long[n + 1];
        dp[1] = 1;
        
        int[] idxs = new int[primes.length];
        Arrays.fill(idxs, 1);
        
        for(int i = 2; i < dp.length; i++){
            long ans = Long.MAX_VALUE;
            for(int j = 0; j < primes.length; j++){
                int prime = primes[j];
                int idx = idxs[j];
                
                ans = Math.min(ans, dp[idx] * prime);
            }
            
            for(int j = 0; j < primes.length; j++){
                int prime = primes[j];
                int idx = idxs[j];
                
                if(ans == dp[idx] * prime){
                    idxs[j] = idx + 1;
                }
            }
            
            dp[i] = ans;
        }
        
        return (int)dp[n];
    }

    /////////////////Distinct Subsequences II
    public static int distinctSubseqII(String s) {
        long[] dp = new long[s.length() + 1];
        dp[0] = 1;
        dp[1] = 2;
        
        int[] lo = new int[26];
        lo[s.charAt(0) - 'a'] = 1;
        
        for(int i = 2; i < dp.length; i++){
            dp[i] = (2 * dp[i - 1]) % MOD;
            
            int ch = s.charAt(i - 1) - 'a';
            if(lo[ch] != 0){
                dp[i] = (dp[i] - dp[lo[ch] - 1] + MOD) % MOD;
            }
            
            lo[ch] = i;
        }
        
        return (int)dp[s.length()] - 1;
    }

    /////////////////Distinct Subsequences 
    public static int numDistinct(String s, String t) {
        int[][] dp = new int[t.length() + 1][s.length() + 1];
        
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[0].length; j++){
                if(i == 0 && j == 0){
                    dp[i][j] = 1;
                } else if(i == 0){
                    dp[i][j] = 1;
                } else if(j == 0){
                    dp[i][j] = 0;
                } else {
                    if(s.charAt(j - 1) == t.charAt(i - 1)){
                        dp[i][j] = dp[i - 1][j - 1] + dp[i][j - 1];
                    } else {
                        dp[i][j] = dp[i][j - 1];
                    }
                }
            }
        }
        
        return dp[t.length()][s.length()];
    }

    //---------------------------------------14_Sept_2022-----------------------------------------------------------------------------
    ////////////////Knight Probability in Chessboard
    public static double knightProbability(int n, int k, int row, int column) {
        double[][][] dp = new double[n][n][k + 1];
        dp[row][column][0] = 1;
        
        int[][] dirs = {{1, -2}, {2, -1}, {2, 1}, {1, 2}, {-1, 2}, {-2, 1}, {-2, -1}, {-1, -2}};
        for(int move = 1; move <= k; move++){
            for(int i = 0; i < dp.length; i++){
                for(int j = 0; j < dp[0].length; j++){
                    for(int[] dir: dirs){
                        int x = i + dir[0];
                        int y = j + dir[1];
                        
                        if(x >= 0 && x < n && y >= 0 && y < n){
                            dp[x][y][move] += dp[i][j][move - 1] / 8;
                        }
                    }
                }
            }
        }
        
        double res = 0;
        
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[0].length; j++){
                res += dp[i][j][k];
            }
        }
        
        return res;
    }

    ////////////////Longest Repeating Subsequence
    public static int LongestRepeatingSubsequence(String str){
        int[][] dp = new int[str.length() + 1][str.length() + 1];
        
        for(int i = dp.length - 2; i >= 0; i--){
            for(int j = dp[0].length - 2; j >= 0; j--){
                if(str.charAt(i) == str.charAt(j) && i != j){
                    dp[i][j] = 1 + dp[i + 1][j + 1];
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j + 1]);
                }
            }
        }
        
        return dp[0][0];
    }

    ////////////////Wildcard Matching
    static boolean isMatch(String s, String p){
        boolean[][] dp = new boolean[s.length() + 1][p.length() + 1];

        int n = s.length();
        int m = p.length();
        
        for(int i = n; i >= 0; i--){
            for(int j = m; j >= 0; j--){
                if(i == n && j == m){
                    dp[i][j] = true;
                } else if(i == n){
                    if(p.charAt(j) == '*'){
                        dp[i][j] = dp[i][j + 1];
                    } else {
                        dp[i][j] = false;
                    }
                    
                } else if(j == m){
                    dp[i][j] = false;
                } else {
                    if(p.charAt(j) == s.charAt(i)){
                        dp[i][j] = dp[i + 1][j + 1];
                    } else if(p.charAt(j) == '?'){
                        dp[i][j] = dp[i + 1][j + 1];
                    } else if(p.charAt(j) == '*'){
                        dp[i][j] = dp[i + 1][j] || dp[i][j + 1];
                    } else {
                        dp[i][j] = false;
                    }
                }
            }
        }
        
        return dp[0][0];
    }

    ////////////////Frog Jump
    public static boolean canCross(int[] stones) {
        HashMap<Integer, HashSet<Integer>> map = new HashMap<>();
        for(int stone : stones){
            map.put(stone, new HashSet<>());
        }

        map.get(0).add(1);

        for(int i = 0; i < stones.length - 1; i++){
            int stone = stones[i];
            for(int step : map.get(stone)){
                int reach = stone + step;

                if(reach == stones[stones.length -1]){
                    return true;
                }else if(map.containsKey(reach)){
                    HashSet<Integer> steps = map.get(reach);
                    if(step - 1 > 0){
                        steps.add(step - 1);
                    }

                    steps.add(step);
                    steps.add(step + 1);
                }
            }
        }

        return false;
    }

    //---------------------------------------16_Sept_2022-----------------------------------------------------------------------------
    ////////////////Largest Sum Subarray of Size at least K
    public static long maxSumWithK(long a[], long n, long k){
        long[] res = new long[a.length];
        res[0] = a[0];
        long csum = a[0];
        
        for(int i = 1; i < a.length; i++){
            if(csum > 0){
                csum = csum + a[i];
            } else {
                csum = a[i];
            }
            
            res[i] = csum;
        }
        
        long[] win = new long[(int)n - (int)k + 1];
        for(int i = 0; i < k; i++){
            win[0] = win[0] +  a[i];
        }

        for(int i = 1; i < win.length; i++){
            win[i] = win[i-1] - a[i-1] + a[i + (int)k - 1];
        }

        
        long ans = 0 + win[0];
        for(int i = 0; i < win.length -1; i++){
            ans = Math.max(ans, Math.max(win[i+1], res[i] + win[i+1]));
        }
        
        return ans;
    }

    ////////////////Regular Expression Matching
    // public static boolean isMatch(String s, String p) {}

    ////////////////Jump Game II
    public static int jump(int[] nums) {
        if(nums.length <= 1){
            return 0;
        }
        
        int ans = 0;
        
        int curr = 0;
        int prev = 0;
        while(curr < nums.length){
            if(curr + nums[curr] >= nums.length - 1){
                ans++;
                break;
            }
            
            int inter = curr;
            for(int j = prev + 1; j <= curr + nums[curr] && j < nums.length; j++){
                if(j + nums[j] >= inter + nums[inter]){
                    inter = j;
                }
            }
            
            prev = curr + nums[curr];
            curr = inter;
            ans++;
        }
        
        
        return ans;
    }

    //---------------------------------------18_Sept_2022-----------------------------------------------------------------------------
    ////////////////Longest Subsequence Repeated k Times
    public static String longestSubsequenceRepeatedK(String s, int k) {
        int[] map = new int[26];
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            map[ch - 'a']++;
        }
        
        ArrayList<Character> valid = new ArrayList<>();
        for(int i = 0; i < 26; i++){
            if(map[i] >= k){
                valid.add((char)('a' + i));
            }
        }
        
        String ans = "";
        
        LinkedList<String> queue = new LinkedList<>();
        queue.addLast("");
        while(queue.size() > 0){
            String rem = queue.removeFirst();
            for(char ch: valid){
                String next = rem + ch;
                if(isKSub(s, next, k)){
                    queue.addLast(next);
                    ans = next;
                }
            }
        }
        
        return ans;
    }
    
    static boolean isKSub(String s, String sub, int k){
        int j = 0;
        int rep = 0;
        
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == sub.charAt(j)){
                j++;
                
                if(j == sub.length()){
                    rep++;
                    j = 0;
                    
                    if(rep == k){
                        return true;
                    }
                }
            }
        }
        
        return false;
    }

    ////////////////Remove Boxes
    // public static int removeBoxes(int[] boxes) {}

    //---------------------------------------20_Sept_2022-----------------------------------------------------------------------------
    ////////////////Word Break
    public static int wordBreak(String A, ArrayList<String> B ){
        HashSet<String> dict = new HashSet<>();
        for(String word: B){
            dict.add(word);
        }
        
        int[] dp = new int[A.length()];
        for(int i = 0; i < dp.length; i++){
            if(dict.contains(A.substring(0, i + 1))){
                dp[i] = 1;
            } else {
                for(int j = 0; j < i; j++){
                    if(dp[j] == 1 && dict.contains(A.substring(j + 1, i + 1))){
                        dp[i] = 1;
                    }
                }
            }
        }
        
        return dp[A.length() - 1];
    }

    //---------------------------------------24_Sept_2022-----------------------------------------------------------------------------
    /////////////////////Shortest Common Supersequence
    public static int shortestCommonSupersequence(String X,String Y,int m,int n){
        int[][] lcs = new int[m + 1][n + 1];

        for(int i = m - 1; i >= 0; i--){
            for(int j = n - 1; j >= 0; j--){
                if(X.charAt(i) == Y.charAt(j)){
                    lcs[i][j] = 1 + lcs[i + 1][j + 1];
                }else{
                    lcs[i][j] = Math.max(lcs[i + 1][j], lcs[i][j + 1]);
                }
            }
        } 

        return m + n - lcs[0][0];
    }


    /////////////////////Longest Increasing Subsequence II
    // public int lengthOfLIS(int[] nums, int k) {}

    //---------------------------------------26_Sept_2022-----------------------------------------------------------------------------
    /////////////////////Number of Digit One
    // public int countDigitOne(int n) {}

    /////////////////////Ones and Zeroes
    // public int findMaxForm(String[] strs, int m, int n) {}

    /////////////////////Minimum Cost to Cut a Stick
    // public int minCost(int n, int[] cuts) {}

    /////////////////////Super Egg Drop
    // public int superEggDrop(int k, int n) {}

    //---------------------------------------28_Sept_2022-----------------------------------------------------------------------------
    /////////////////////Dungeon Game
    public static int calculateMinimumHP(int[][] dungeon) {
        int[][] dp = new int[dungeon.length][dungeon[0].length];
        for(int i = dungeon.length - 1; i >= 0; i--){
            for(int j = dungeon[0].length - 1; j >= 0; j--){
                int min = 0;
                
                if(i == dungeon.length - 1 && j == dungeon[0].length - 1){
                    min = 1;
                } else if(i == dungeon.length - 1){
                    min = dp[i][j + 1];
                } else if(j == dungeon[0].length - 1){
                    min = dp[i + 1][j];
                } else {
                    min = Math.min(dp[i][j + 1], dp[i + 1][j]);
                }
                
                dp[i][j] = Math.max(1, min - dungeon[i][j]);
            }
        }
        
        return dp[0][0];
    }

    /////////////////////Cherry Pickup II
    public static int cherryPickup2(int[][] grid) {
        Integer[][][] dp = new Integer[grid.length][grid[0].length][grid[0].length];
        return helper(grid, 0, 0, grid[0].length - 1, dp);
    }
    
    public static int helper(int[][] grid, int r1, int c1, int c2, Integer[][][] dp){
        
        int r2 = r1;
        if(c1 < 0 || c2 < 0 || c1 >= grid[0].length || c2 >= grid[0].length || r1 >= grid.length){
            return 0;
        } else if(dp[r1][c1][c2] != null){
            return dp[r1][c1][c2];
        }
        
        
        int max = Integer.MIN_VALUE;
        max = Math.max(max, helper(grid, r1 + 1, c1 - 1, c2 - 1, dp));
        max = Math.max(max, helper(grid, r1 + 1, c1 - 1, c2, dp));
        max = Math.max(max, helper(grid, r1 + 1, c1 - 1, c2 + 1, dp));
        max = Math.max(max, helper(grid, r1 + 1, c1, c2 - 1, dp));
        max = Math.max(max, helper(grid, r1 + 1, c1,  c2, dp));
        max = Math.max(max, helper(grid, r1 + 1, c1, c2 + 1, dp));
        max = Math.max(max, helper(grid, r1 + 1, c1 + 1, c2 - 1, dp));
        max = Math.max(max, helper(grid, r1 + 1, c1 + 1, c2, dp));
        max = Math.max(max, helper(grid, r1 + 1, c1 + 1, c2 + 1, dp));
        

        int res = max;
        res += grid[r1][c1];
        if(c1 != c2){
            res += grid[r2][c2];
        }
        
        dp[r1][c1][c2] = res;
        return res;
    }

    /////////////////////Cherry Pickup
    // public int cherryPickup(int[][] grid) {}

    /////////////////////Scramble String
    // public boolean isScramble(String s1, String s2) {}




    public static void main(String[] args){
        // System.out.println(matrixMultiplication(5, new int[]{1, 2, 3, 4, 3}));
        // System.out.println(optimalSearchTree(new int[]{10,12}, new int[]{34,50}, 2));
        // System.out.println(maxCoins(new int[]{3,1,5,8}));
        // System.out.println(minScoreTriangulation(new int[]{1,2,3}));
        // System.out.println(longestCommonSubstr("ABCDGH", "ACDGHR", 6, 6));
        // System.out.println(countSubstrings( "abc"));
        // System.out.println(longestPalindrome("babad"));
        // System.out.println(longestPalindromeSubseq("cbbd"));
        // System.out.println(longestCommonSubsequence("abcde", "ace" ));
        // System.out.println(partition("aab"));
        // numOfSq_abc("abbc");
        // System.out.println(isUgly(300));
        // System.out.println(nthUglyNumber(10));
        // System.out.println(nthSuperUglyNumber(12, new int[]{2,7,13,19}));
        // System.out.println(distinctSubseqII("abc"));
        // System.out.println(numDistinct("rabbbit","rabbit"));
        // System.out.println(knightProbability(3,2,0,0));
        // System.out.println(LongestRepeatingSubsequence("axxzxy"));
        // System.out.println(isMatch("aa", "*"));
        // System.out.println(canCross(new int[]{0,1,3,5,6,8,12,17}));
        // System.out.println(maxSumWithK(new long[]{-4, -2, 1, -3}, 4, 2));
        // System.out.println(jump(new int[]{2,3,1,1,4}));
        // System.out.println(longestSubsequenceRepeatedK("letsleetcode", 2));

        // String[] s = { "i", "like", "sam","sung", "samsung", "mobile","ice","cream", "icecream","man", "go", "mango" };
        // ArrayList<String> al = new ArrayList<String>(Arrays.asList(s));
        // System.out.println(wordBreak("ilike",al));

        // System.out.println(shortestCommonSupersequence("abcd", "xycd", 4, 4));
        // System.out.println(calculateMinimumHP(new int[][] {{-2,-3,3},{-5,-10,1},{10,30,-5}}));
        System.out.println(cherryPickup2(new int[][]{{3,1,1},{2,5,1},{1,5,5},{2,1,1}}));





    }
}
