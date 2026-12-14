import java.util.*;

public class Arrays_Strings {
    //---------------------------------15 July, 22----------------------------------------------------------------------------------------------
    ////////////Container With Most Water - Tc = n^2 - TLE in LC (56/61 tc passed)
    public static int maxArea(int[] height) {
        int maxCap = -1;
        for(int i = 0; i < height.length - 1; i++){
            for(int j = i + 1; j < height.length; j++){
                int width = j - i;
                int hi = Math.min(height[i], height[j]);
                int cap = width * hi;
                maxCap = Math.max(maxCap, cap);
            }
        }

        return maxCap;
    }

    ////////////Container With Most Water Tc = n
    public static int maxArea2(int[] height) {
        int maxArea = -1;
        int l = 0;
        int r = height.length - 1;

        while(l < r){
            int w = r - l;
            int h = Math.min(height[l], height[r]);
            int area = w * h;
            maxArea = Math.max(maxArea, area);

            if(height[l] < height[r]){
                l++;
            }else{
                r--;
            }
        }

        return maxArea;
    }

    ////////////Squares of a Sorted Array
    public static int[] sortedSquares(int[] nums) {
        int[] ans = new int[nums.length];
        int l = 0;
        int r = nums.length - 1;
        int k = nums.length - 1;

        while( l <= r){
            int sql = nums[l] * nums[l];
            int sqr = nums[r] * nums[r];
            if( sqr > sql){
                ans[k] = sqr;
                r--;
                k--;
            }else{
                ans[k] = sql;
                l++;
                k--;
            }
        }

        return ans;
    }

    ////////////Number of Subarrays with Bounded Maximum
    public static int numSubarrayBoundedMax(int[] nums, int left, int right) {
        int s = -1, e = -1;
        int res = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] >= left && nums[i] <= right){
                e = i;
                
            }else if(nums[i] > right){
                s = i;
                e = i;
            }else if(nums[i] < left){

            }
            res += (e - s);
        }

        return res;
    }

    //---------------------------------20 July, 22----------------------------------------------------------------------------------------------
    ////////////Sort Array By Parity
    public static int[] sortArrayByParity(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        while(l < r){
            if(nums[l] % 2 == 0 && nums[r] % 2 != 0){
                l++;
                r--;
            }else if(nums[l] % 2 != 0 && nums[r] % 2 == 0){
                swap(nums, l, r);
                l++;
                r--;
            }else if(nums[l] % 2 == 0){
                l++;
            }else if(nums[l] % 2 != 0){
                r--;
            }
        }
        return nums;
    }

    public static void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    ////////////Reverse Vowels of a String
    public static String reverseVowels(String s) {
        int l = 0;
        int r = s.length()-1;
        StringBuilder sb = new StringBuilder(s);
        String str = "aeiouAEIOU";

        while(l < r){
            char ch1 = sb.charAt(l);
            char ch2 = sb.charAt(r);

           if(str.indexOf(ch1) != -1 && str.indexOf(ch2) != -1){
               char ch = sb.charAt(l);
               sb.setCharAt(l, sb.charAt(r));
               sb.setCharAt(r, ch);
               l++;
               r--;
           }else if(str.indexOf(ch1) == -1 && str.indexOf(ch2) == -1){
               l++;
               r--;
           }else if(str.indexOf(ch1) == -1){
               l++;
           }else if(str.indexOf(ch2) == -1){
               r--;
           }
        }

        return sb.toString();
    }

    ////////////Minimum Moves to Equal Array Elements II , TC- n^2
    public static int minMoves2(int[] nums) {
        long minMoves = Integer.MAX_VALUE;
        for(int i = 0; i < nums.length; i++){
            long numOfMoves = 0;
            for(int j = 0; j < nums.length; j++){
                numOfMoves += Math.abs(nums[j] - nums[i]);
            }
            // System.out.println(numOfMoves + " " + (int)numOfMoves); //numsOfMoves can be int/long range so used long but minMoves(final leetcode answer) will be in int(as said in ques) so typed cast it back to int while returning
            minMoves = Math.min(minMoves, numOfMoves);
        }
        return (int)minMoves;
    }

    ////////////Product of Array Except Self
    public static int[] productExceptSelf(int[] nums) {
        int[] left = new int[nums.length];
        left[0] = 1;

        for(int i = 1 ; i < nums.length; i++){
            left[i] = left[i-1] * nums[i-1];
        }

        int right = 1;
        for(int i = nums.length-2; i>= 0; i--){
            right = right * nums[i+1];
            left[i] = left[i] * right;
        }

        return left;
    }

    ////////////Maximum Swap
    public static int maximumSwap(int num) {
        int max = 0;
        String s = num + "";
        StringBuilder sb = new StringBuilder(s);

        for(int i = 0; i < s.length() - 1; i++){
            for(int j = i+1; j < s.length(); j++){
                char ch1 = sb.charAt(i);
                char ch2 = sb.charAt(j);

                sb.setCharAt(j, ch1);
                sb.setCharAt(i, ch2);

                String str = sb.toString();
                int a = Integer.parseInt(str);
                max = Math.max(a, max);

                sb.setCharAt(i, ch1);
                sb.setCharAt(j, ch2);
            }
        }
        max = Math.max(num, max);
        return max;
    }

    //---------------------------------21 July, 22----------------------------------------------------------------------------------------------
    ////////////First Missing Positive
    public static int firstMissingPositive(int[] nums) {
        Arrays.sort(nums);
        int max = nums[nums.length-1];
        
        for(int i = 1; i <= max; i++){
            boolean flag = false;
            int l = 0;
            int r = nums.length - 1;

            while(l <= r){
                int midIdx = (l + r) / 2;
                int mid = nums[midIdx];
                if(i < mid){
                    r = midIdx - 1;
                }else if(i > mid){
                    l = midIdx + 1;
                }else{
                    flag = true;
                    break;
                }
            }

            if(!flag){
                return i;
            }
        }

       if(max < 0 || max == 0) return 1; 
       else return max + 1;
    }

    //---------------------------------22 July, 22----------------------------------------------------------------------------------------------
    ////////////Boats to Save People
    public static int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int l = 0;
        int r = people.length - 1;
        int count = 0;

        while(l <= r){
            if(l == r){
                l++;
                r--;
                count++;
            }else if(people[l] + people[r] <= limit){
                l++;
                r--;
                count++;
            }else {
                r--;
                count++;
            }
        }

        return count;
    }

    ////////////Key Pair
    static boolean hasArrayTwoCandidates(int arr[], int n, int x) {
        Arrays.sort(arr);
        int l = 0;
        int r = arr.length-1;
        
        while(l < r){
            if(arr[l] + arr[r] < x){
                l++;
            }else if(arr[l] + arr[r] > x){
                r--;
            }else{
                return true;
            }
        }
        return false;
        
    }

    //---------------------------------27 July, 22----------------------------------------------------------------------------------------------
    ////////////Maximum Subarray
    public static int maxSubArray(int[] nums) {
        int res = Integer.MIN_VALUE;
        int sum = 0;

        for(int i = 0; i < nums.length; i++){

            if(sum < 0){
                sum = nums[i];
            }else{
                sum = sum + nums[i];
            }

            res = Math.max(res, sum);
        }

        return res;
    }





    public static void main(String[] args){
        // System.out.println(maxArea(new int[]{1,8,6,2,5,4,8,3,7}));
        // System.out.println(maxArea2(new int[]{1,8,6,2,5,4,8,3,7}));
        // System.out.println(Arrays.toString(sortedSquares(new int[]{-4,-1,0,3,10})));
        // System.out.println(numSubarrayBoundedMax(new int[]{2,1,4,3},2,3));
        // System.out.println(Arrays.toString(sortArrayByParity(new int[]{3,1,2,4})));
        // System.out.println(reverseVowels("hello"));
        // System.out.println(minMoves2(new int[]{1,2,3}));
        // System.out.println(Arrays.toString(productExceptSelf(new int[]{1,2,3,4})));
        // System.out.println(maximumSwap(2736));
        // System.out.println(firstMissingPositive(new int[]{1,2,0}));
        // System.out.println(numRescueBoats(new int[]{3,2,2,1}, 3));
        // System.out.println(hasArrayTwoCandidates(new int[]{1, 4, 45, 6, 10, 8}, 6, 16));
        System.out.println(maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4}));



    }
}