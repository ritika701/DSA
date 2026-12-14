public class Dp{

    ////////////
    public static void countBinary(int n){
        int zero = 1;
        int one = 1;
        for(int i = 2; i <= n; i++){
            int nzero = one;
            int none = zero + one;
            
            one = none;
            zero = nzero;
        }
        
        System.out.println(one + zero);
    }

    ////////////
    static int MOD = 1000000007;
    public static int countHousePlacements(int n) {
        long zero = 1;
        long one = 1;
        
        for(int i = 2; i <= n; i++){
            long nz = one;
            long no = (zero + one) % MOD;
            
            one = no;
            zero = nz;
        }
        
        long tot = (one + zero) % MOD;
        long ans = (tot * tot) % MOD;
        return (int)ans;
    }

    ////////////
    public static void paintFence(int n, int k){
        int ii = k * 1;
        int ij = k * (k - 1);
        int tot = ii + ij;
        
        for(int i = 3; i <= n; i++){
            ii = ij * 1;
            ij = tot * (k - 1);
            tot = ii + ij;
        }
        
        System.out.println(tot);
    }

    public static void paintHouse(int n, int[][] arr){
        // Scanner scn = new Scanner(System.in);
        // int n = scn.nextInt();
        
        // int[][] arr = new int[n][3];
        // for(int i = 0; i < n; i++){    // took input of 2d array in o(n) and not o(n2)
        //     arr[i][0] = scn.nextInt();
        //     arr[i][1] = scn.nextInt();
        //     arr[i][2] = scn.nextInt();
        // }

        int r = arr[0][0];
        int g = arr[0][1];
        int b = arr[0][2];
        for(int i = 1; i < arr.length; i++){
            int nr = arr[i][0] + Math.min(g, b);
            int ng = arr[i][1] + Math.min(r, b);
            int nb = arr[i][2] + Math.min(r, g);
            r = nr;
            g = ng;
            b = nb;
        }
        
        int ans = Math.min(r, Math.min(g, b));
        System.out.println(ans);
    }

    public static void paintHouseManyColors(int n, int k, int[][] arr){
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // String line = br.readLine();
        // int n = Integer.parseInt(line.split(" ")[0]);
        // int k = Integer.parseInt(line.split(" ")[1]);
        // int[][] arr = new int[n][k];
        // for (int i = 0; i < n; i++) {
        //     String str = br.readLine();
        //     String[] items = str.split(" ");
        //     for(int j = 0; j < k; j++){
        //         arr[i][j] = Integer.parseInt(items[j]);
        //     }
        // }

        int min = Integer.MAX_VALUE;
        int smin = Integer.MAX_VALUE;
        for(int j = 0; j < arr[0].length; j++){
            if(arr[0][j] <= min){
                smin = min;
                min = arr[0][j];
            } else if(arr[0][j] <= smin){
                smin = arr[0][j];
            }
        }

        for (int i = 1; i < arr.length; i++) {
            int cmin = Integer.MAX_VALUE;
            int csmin = Integer.MAX_VALUE;

            for(int j = 0; j < arr[i].length; j++){
                if(arr[i - 1][j] != min){
                    arr[i][j] += min;
                } else {
                    arr[i][j] += smin;
                }

                if(arr[i][j] <= cmin){
                    csmin = cmin;
                    cmin = arr[i][j];
                } else if(arr[i][j] <= csmin){
                    csmin = arr[i][j];
                }
            }

            min = cmin;
            smin = csmin;
        }

        System.out.println(min);
    }

    public static void main(String[] args){
        // countBinary(5);

        // System.out.println(countHousePlacements(2));
        
        // paintFence(6,3);

        int[][] arr = {
            {1, 5, 7},
            {5, 8, 4},
            {3, 2, 9},
            {1, 2, 4}
        };
        // paintHouse(4,arr);

        // paintHouseManyColors(4,3,arr);

        
    }
}