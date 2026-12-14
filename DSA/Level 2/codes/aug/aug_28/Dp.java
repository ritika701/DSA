public class Dp{

    public static void tss(int[] arr, int tar){
        boolean[][] dp = new boolean[arr.length + 1][tar + 1];
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[0].length; j++){
                if(i == 0 && j == 0){  // 1 cell
                    dp[i][j] = true;
                } else if(i == 0){   // 1 row 
                    dp[i][j] = false;
                } else if(j == 0){  // 1 col
                    dp[i][j] = true;
                } else {  //rest
                    if(dp[i - 1][j] == true){  //exclude - didn't bat
                        dp[i][j] = true;
                    } else {  // include - bat
                        int curr = arr[i - 1];
                        if(j >= curr){
                            if(dp[i - 1][j - curr] == true){
                                dp[i][j] = true;
                            } else {
                                dp[i][j] = false;
                            }
                        }
                    }
                    
                }
            }
        } 
        System.out.println(dp[arr.length][tar]);
    }

    public static boolean canPartition(int[] arr) {  // tss in leetcode
        int sum = 0;
        for(int val: arr){
            sum += val;
        }
        
        if(sum % 2 == 1){
            return false;
        }
        
        int tar = sum / 2;
        
        boolean[][] dp = new boolean[arr.length + 1][tar + 1];
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[0].length; j++){
                if(i == 0 && j == 0){
                    dp[i][j] = true;
                } else if(i == 0){
                    dp[i][j] = false;
                } else if(j == 0){
                    dp[i][j] = true;
                } else {
                    if(dp[i - 1][j] == true){
                        dp[i][j] = true;
                    } else {
                        int curr = arr[i - 1];
                        if(j >= curr){
                            if(dp[i - 1][j - curr] == true){
                                dp[i][j] = true;
                            } else {
                                dp[i][j] = false;
                            }
                        }
                    }
                    
                }
            }
        }
        
        return dp[arr.length][tar];
    }

    public static int coinChangeComb(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        
        dp[0] = 1;
        for(int coin: coins){
            for(int a = 0; a <= amount; a++){
                if(a >= coin){
                    dp[a] += dp[a - coin];
                }
            }
        }
        
        return dp[amount];
    }

    public static void coinChangePerm(int amt, int[] coins) {
        int[] dp = new int[amt + 1];
        dp[0] = 1;

        for (int i = 1; i < dp.length; i++) {
            for (int coin : coins) {
                if (i >= coin) {
                    dp[i] += dp[i - coin];
                }
            }
        }

        System.out.println(dp[amt]);
    }

    public static void zeroOneKS(int n, int[] values, int[] wts, int cap){
        int[][] dp = new int[n + 1][cap + 1];
        for (int i = 1; i < dp.length; i++) {
            for(int j = 1; j < dp[0].length; j++){
                int val = values[i - 1];
                int wt = wts[i - 1];

                if(j >= wt){
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i - 1][j - wt] + val);
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        System.out.println(dp[n][cap]);
    }

    public static void unBoundedKS(int n, int[] values, int[] wts, int cap){
        int[] dp = new int[cap + 1];
        for (int i = 1; i < dp.length; i++) {
           for(int j = 0; j < wts.length; j++){
               int val = values[j];
               int wt = wts[j];

               if(i >= wt){
                   int factor = dp[i - wt] + val;
                   if(factor > dp[i]){
                       dp[i] = factor;
                   }
               }
           }
        }

        System.out.println(dp[cap]);
    }


    public static void main(String[] args){
        // tss(new int[]{4,2,7,1,3},10);
        // System.out.println(canPartition(new int[]{1,5,11,5}));
        // System.out.println(coinChangeComb(7,new int[]{2,3,5,6}));
        // coinChangePerm(7,new int[]{2,3,5,6});
        // zeroOneKS(5,new int[]{15,14,10,45,30}, new int[]{2,5,1,3,4},7);
        // unBoundedKS(5,new int[]{15,14,10,45,30}, new int[]{2,5,1,3,4},7);
    }

}