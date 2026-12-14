import java.util.*;

public class Dp{
    ///////////////
    public static int lengthOfLIS_nxn(int[] nums) {
        int[] lis = new int[nums.length];
        lis[0] = 1;
        
        for(int i = 1; i < lis.length; i++){
            int max = 0;
            for(int j = 0; j < i; j++){
                if(nums[j] < nums[i]){
                    max = Math.max(max, lis[j]);
                }
            }
            
            lis[i] = max + 1;
        }

        int len = 0;
        for(int val: lis){
            len = Math.max(val, len);
        }
        
        return len;
    }

    ///////////////
    public static int lengthOfLIS_nlogn(int[] nums) {
        int len = 1;
        
        int[] tails = new int[nums.length];
        tails[0] = nums[0];
        
        
        for(int i = 0; i < nums.length; i++){
            if(nums[i] > tails[len - 1]){
                len++;
                tails[len - 1] = nums[i];
            } else {
                int idx = Arrays.binarySearch(tails, 0, len - 1, nums[i]);
                
                if(idx < 0){
                    idx = -idx;
                    idx = idx - 1;
                }
                
                tails[idx] = nums[i];
            }
        }
        
        return len;
    }

    ///////////////
    static int maxNonOverlappingBridges(int[][] arr){
	    Arrays.sort(arr, (b1, b2) -> {
	        if(b1[0] != b2[0]){   //sort on north and if north same then sort on south
	            return b1[0] - b2[0];
	        } else {
	            return b1[1] - b2[1];
	        }
	    });
	    
	    int[] lis = new int[arr.length];
	    lis[0] = 1;
	    
	    for(int i = 1; i < arr.length; i++){
	        int max = 0;
	        for(int j = 0; j < i; j++){
	            if(arr[j][1] <= arr[i][1]){
	                max = Math.max(max, lis[j]);
	            }
	        }
	        
	        lis[i] = max + 1;
	    }
	    
	    int len = 0;
	    for(int val: lis){
	        len = Math.max(len, val);
	    }
	    
	    return len;
	}

    ///////////////
    public static int maxEnvelopes(int[][] envelopes){
        Arrays.sort(envelopes,(e1,e2) -> {
            if(e1[0] != e2[0]){   
	            return e1[0] - e2[0];
	        } else {
	            return e2[1] - e1[1];
	        }
        });

        int[] lis = new int[envelopes.length];
        lis[0] = 1;

        for(int i = 1; i < lis.length; i++){
            int max = 0;
            for(int j = 0; j < i; j++){
                if(envelopes[j][1] < envelopes[i][1]){
                    max = Math.max(max,lis[j]);
                }
            }

            lis[i] = max + 1;
        }

        int len = 0;
        for(int val : lis){
            len = Math.max(val,len);
        }

        return len;
    }
        
    ///////////////
    public static int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int[][] arr = new int[startTime.length][3];
        for(int i = 0; i < arr.length; i++){
            arr[i][0] = startTime[i];
            arr[i][1] = endTime[i];
            arr[i][2] = profit[i];
        }
        
        Arrays.sort(arr, (b1, b2) -> {
	        if(b1[0] != b2[0]){
	            return b1[0] - b2[0];
	        } else {
	            return b1[1] - b2[1];
	        }
	    });
	    
	    int[] lis = new int[arr.length];
	    lis[0] = arr[0][2];
	    
	    for(int i = 1; i < arr.length; i++){
	        int max = 0;
	        for(int j = 0; j < i; j++){
	            if(arr[j][1] <= arr[i][0]){
	                max = Math.max(max, lis[j]);
	            }
	        }
	        
	        lis[i] = max + arr[i][2];
	    }
	    
	    int len = 0;
	    for(int val: lis){
	        len = Math.max(len, val);
	    }
	    
	    return len;
    }

    public static void main(String[] args){
        // System.out.println(lengthOfLIS_nxn(new int[]{10,9,2,5,3,7,101,6}));
        // System.out.println(lengthOfLIS_nlogn(new int[]{10,9,2,5,3,7,101,6}));

        // int[][] arr = {{8, 1}, {1, 2}, {4, 3}, {3, 4}, {5, 5}, {2, 6}, {6, 7}, {7, 8}};
		// System.out.println(maxNonOverlappingBridges(arr));

        // int[][] envelopes = {{5,4},{6,4},{6,7},{2,3}};
		// System.out.println(maxEnvelopes(envelopes));

        int[] startTime = {1,2,3,4,6};
        int[] endTime = {3,5,10,6,9};
        int[] profit = {20,20,100,70,60};
        System.out.println(jobScheduling(startTime,endTime,profit));

    }
}