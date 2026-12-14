class Dp{
    public static int BS1(int[] prices) {
        int bp = prices[0];  // buying point
        int prof = 0;   
        
        for(int i = 1; i < prices.length; i++){
            bp = Math.min(bp, prices[i]);  // best buying point
            int pist = prices[i] - bp;     // profit if sold today
            prof = Math.max(prof, pist); 
        }
        
        return prof;
    }

    public static int BS2(int[] prices) {
        int bd = 0;   // buying date
        int sd = 0;  // selling date 
        int prof = 0;
        
        for(int i = 1; i < prices.length; i++){
            if(prices[i] >= prices[i - 1]){
                sd++;
            } else {
                prof += prices[sd] - prices[bd];
                bd = sd = i;
            }
        }
        
        prof += prices[sd] - prices[bd]; // last transaction   
        
        return prof;
    }

    public static int BS3(int[] prices, int fee) {
         int obsp = -prices[0];  // old bought state profit
        int ossp = 0;           // old sold state profit
        for(int i = 1; i < prices.length; i++){
            int nbsp = Math.max(ossp - prices[i], obsp); // new bought state profit
            int nssp = Math.max(obsp + prices[i] - fee, ossp);
            obsp = nbsp;
            ossp = nssp;
        }
        
        return ossp;
    }

    public static int BS4(int[] prices) {
        int obsp = -prices[0];
        int ossp = 0;
        int ocsp = 0;
        
        for(int i = 1; i < prices.length; i++){
            int nbsp = Math.max(ocsp - prices[i], obsp);
            int nssp = Math.max(obsp + prices[i], ossp);
            int ncsp = Math.max(ossp, ocsp);
            // or int ncsp = ossp;

            
            obsp = nbsp;
            ossp = nssp;
            ocsp = ncsp;
        }
        
        return ossp;
    }

    public static int BS5(int[] prices) {
        int[] dps = new int[prices.length];
        
        int lpsf = prices[0];
        dps[0] = 0;
        for(int i = 1; i < prices.length; i++){
            lpsf = Math.min(lpsf, prices[i]);
            
            int pist = prices[i] - lpsf;
            dps[i] = Math.max(dps[i - 1], pist);
        }
        
        int[] dpb = new int[prices.length];
        dpb[dpb.length - 1] = 0;
        int mpsf = prices[prices.length - 1];
        for(int i = prices.length - 2; i >= 0; i --){
            mpsf = Math.max(mpsf, prices[i]);
            
            int pibt = mpsf - prices[i];
            dpb[i] = Math.max(dpb[i + 1], pibt);
        }
        
        int val = 0;
        for(int i = 0; i < prices.length; i++){
            val = Math.max(dps[i] + dpb[i], val);
        }
        
        return val;
    }

    public static void main(String[] args){
        System.out.println(BS1(new int[]{7,1,5,3,6,4}));
        // System.out.println(BS2(new int[]{7,1,5,3,6,4}));
        
    }
}