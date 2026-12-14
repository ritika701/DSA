import java.util.*;
public class Searching_Sorting{
    //-------------------------------------------4 Aug, 22-------------------------------------------------------------------------------
    ////////////Find Minimum in Rotated Sorted Array
    public static int findMin(int[] nums) {
        int lo = 0;
        int hi = nums.length - 1;
        while(lo < hi){
            int mid = (lo + hi) / 2;
            if(nums[mid] < nums[hi]){
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        
        return nums[lo];
    }

    ////////////Find the Smallest Divisor Given a Threshold
    public static int smallestDivisor(int[] nums, int threshold) {
        int lo = 1;
        int hi = Integer.MIN_VALUE;
        for(int val: nums){
            if(val > hi){
                hi = val;
            }
        }
        
        while(lo < hi){
            int mid = (lo + hi) / 2;
            
            int sum = 0;
            for(int val: nums){
                int quo = (val + mid - 1) / mid;
                sum += quo;
            }
            
            if(sum > threshold){
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        
        return lo;
    }

    //-------------------------------------------5 Aug, 22-------------------------------------------------------------------------------
    ////////////Chocolate Distribution Problem
    public static long findMinDiff (ArrayList<Integer> a, int n, int m){
        Collections.sort(a);
        
        int ans = Integer.MAX_VALUE;
        for(int e = m - 1; e < a.size(); e++){
            int s = e - m + 1;
            int diff = a.get(e) - a.get(s);
            ans = Math.min(ans, diff);
        }
        
        return ans;
    }

    ////////////Split Array Largest Sum
    public static int splitArray(int[] nums, int m) {
        int highest_sum_allowed = 0;
        int lowest_sum_allowed = Integer.MIN_VALUE;
        
        for(int num: nums){
            highest_sum_allowed += num;
            lowest_sum_allowed = Math.max(lowest_sum_allowed, num);
        }
        
        while(lowest_sum_allowed < highest_sum_allowed){
            int limit = (lowest_sum_allowed + highest_sum_allowed) / 2; //mid
            
            int countParts = 1;
            int currPartSum = 0;
            for(int num: nums){
                if(currPartSum + num <= limit){
                    currPartSum += num; 
                } else {
                    currPartSum = num;
                    countParts++;
                }
            }
            
            if(countParts > m){
                lowest_sum_allowed = limit + 1;
            } else {
                highest_sum_allowed = limit;
            }
        }
        
        return lowest_sum_allowed;
    }

    ////////////Capacity To Ship Packages Within D Days
    public static int shipWithinDays(int[] weights, int days) {
        int lac = Integer.MIN_VALUE;
        int hac = 0;
        for(int wt: weights){
            hac += wt;
            lac = Math.max(lac, wt);
        }
        
        while(lac < hac){
            int ac = (lac + hac) / 2;
            
            int partsReqd = 1;
            int currPartWt = 0;
            for(int wt: weights){
                if(currPartWt + wt <= ac){
                    currPartWt += wt;
                } else {
                    currPartWt = wt;
                    partsReqd++;
                }
            }
            
            if(partsReqd > days){
                lac = ac + 1;
            } else {
                hac = ac;
            }
        }
        
        return lac;
    }

    ////////////Koko Eating Bananas
    public static int minEatingSpeed(int[] piles, int h) {
        int las = 1;
        int has = 0;
        for(int pile: piles){
            has = Math.max(pile, has);
        }
        
        while(las < has){
            int as = (las + has) / 2;
            
            // calculate hours
            int totalTime = 0;
            for(int pile: piles){
                int time = (pile + as - 1) / as;
                totalTime += time;
            }
            
            if(totalTime > h){
                las = as + 1;
            } else {
                has = as;
            }
        }
        
        return las;
    }

    ////////////The Painter's Partition Problem-II
    static long minTime(int[] arr,int n,int k){
        long lta = Long.MIN_VALUE;
        long hta = 0;
        for(int val: arr){
            hta += val;
            lta = Math.max(val, lta);
        }
        
        while(lta < hta){
            long ta = (lta + hta) / 2;
            
            int paintersReqd = 1;
            int currPainterWork = 0;
            for(int val: arr){
                if(currPainterWork + val <= ta){
                    currPainterWork += val;
                } else {
                    paintersReqd++;
                    currPainterWork = val;
                }
            }
            
            if(paintersReqd > k){
                lta = ta + 1;
            } else {
                hta = ta;
            }
        }
        
        return lta;
    }

    ////////////Minimum Limit of Balls in a Bag
    public static int minimumSize(int[] nums, int maxOperations) {
        int lams = 1;
        int hams = 0;
        
        for(int num: nums){
            hams = Math.max(num, hams);
        }
        
        while(lams < hams){
            int ams = (lams + hams) / 2;
            
            int opsReqd = 0;
            for(int ball: nums){
                if(ball > ams){
                    int spare = ball - ams;
                    int ops = (spare + ams - 1) / ams;
                    opsReqd += ops;
                }
            }
            
            // System.out.println(lams + "-" + hams + "-" + ams + "-" + opsReqd);
            
            if(opsReqd > maxOperations){
                lams = ams + 1;
            } else {
                hams = ams;
            }
        }
        
        return lams;
    }

    //-------------------------------------------8 Aug, 22-------------------------------------------------------------------------------
    ////////////Allocate Books
    public static int books(ArrayList<Integer> A, int B) {
        if(A.size() < B){
            return -1;
        }
        
        int lo = Integer.MIN_VALUE;
        int hi = 0;
        for(int val: A){
            lo = Math.max(val, lo);
            hi += val;
        }
        
        while(lo < hi){
            int allot = (lo + hi) / 2;
            
            int reqd = 1;
            int curr = 0;
            for(int val: A){
                if(curr + val <= allot){
                    curr = curr + val;
                } else {
                    curr = val;
                    reqd++;
                }
            }
            
            if(reqd > B){
                lo = allot + 1;
            }  else {
                hi = allot;
            }
        }
        
        return lo;
    }

    ////////////Count Inversions
    static long ans = 0;
    static long inversionCount(long arr[], long N){
        ans = 0;
        mergeSort(arr, 0, arr.length - 1);
        return ans;
    }
    
    static long[] mergeSort(long[] arr, int lo, int hi){
        if(lo == hi){
            long[] barr = new long[1];
            barr[0] = arr[(int)lo];
            return barr;
        }
        
        int mid = (lo + hi) / 2;
        
        long[] sfhalf = mergeSort(arr, lo, mid);
        long[] sshalf = mergeSort(arr, mid + 1, hi);
        long[] sarr = mergeTwoSortedArrays(sfhalf, sshalf);
        return sarr;
    }
    
    static long[] mergeTwoSortedArrays(long[] one, long[] two){
        long[] res = new long[one.length  + two.length];
        
        int i = 0;
        int j = 0;
        int k = 0;
        
        while(i < one.length && j < two.length){
            if(one[i] <= two[j]){
                res[k] = one[i];
                k++;
                i++;
            } else {
                res[k] = two[j];
                k++;
                j++;
                
                ans += (one.length - i);
            }
        }
        
        while(i < one.length){
            res[k] = one[i];
            k++;
            i++;
        }
        
        while(j < two.length){
            res[k] = two[j];
            k++;
            j++;            
        }
        
        return res;
    }

    ////////////Count of Smaller Numbers After Self
    static int[] res;
    
    static class Pair {
        int idx;
        int val;
        
        Pair(int idx, int val){
            this.idx = idx;
            this.val = val;
        }
    }
    
    public static List<Integer> countSmaller(int[] nums) {
        Pair[] pairs = new Pair[nums.length];
        for(int i = 0; i < nums.length; i++){
            pairs[i] = new Pair(i, nums[i]);
        }

        res = new int[pairs.length];
        
        
        mergeSort2(pairs, 0, pairs.length - 1);
        
        ArrayList<Integer> ans = new ArrayList<>();
        for(int val : res){
            ans.add(val);
        } 

        return ans;
    }
    
    static Pair[] mergeSort2(Pair[] pairs, int lo, int hi){
        if(lo == hi){
            Pair[] ba = new Pair[1];
            ba[0] = new Pair(lo, pairs[lo].val);
            return ba;
        }
        
        int mid = (lo + hi) / 2;
        
        Pair[] fh = mergeSort2(pairs, lo, mid);
        Pair[] sh = mergeSort2(pairs, mid + 1, hi);
        Pair[] sa = merge2(fh, sh);
        return sa;
    }
    
    static Pair[] merge2(Pair[] fh, Pair[] sh){
        Pair[] ret = new Pair[fh.length  + sh.length];
        
        int i = 0;
        int j = 0;
        int k = 0;
        
        while(i < fh.length && j < sh.length){
            if(fh[i].val > sh[j].val){
                ret[k] = fh[i];
                res[fh[i].idx] += (sh.length - j);
                
                k++;
                i++;   
            } else {
                ret[k] = sh[j];
                k++;
                j++;
            }
        }
        
        while(i < fh.length){
            ret[k] = fh[i];
            k++;
            i++;
        }
        
        while(j < sh.length){
            ret[k] = sh[j];
            k++;
            j++;            
        }
        
        return ret;
    }
    

    //-------------------------------------------10 Aug, 22-------------------------------------------------------------------------------
    ////////////Kth Smallest Element in a Sorted Matrix
    public static int kthSmallest(int[][] matrix, int k) {
        int m = matrix.length;
        int n = matrix[0].length;
        
        int lo = matrix[0][0];
        int hi = matrix[m - 1][n - 1];
        
        while(lo < hi){
            int mid = lo + (hi - lo) / 2;
            
            int count = 0;
            int j = n - 1;
            for(int i = 0; i < m; i++){
                while(j >= 0 && matrix[i][j] > mid){
                    j--;
                }
                
                count += (j + 1);
            }
            
            if(count < k){
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        
        return lo;
    }

    ////////////Kth Smallest Number in Multiplication Table
    public static int findKthNumber(int m, int n, int k) {
        int lo = 1;
        int hi = m * n;
        
        while(lo < hi){
            int mid = lo + (hi - lo) / 2;
            
            int count = 0;
            int j = n;
            for(int i = 1; i <= m; i++){
                while(j >= 1 && i * j > mid){
                    j--;
                }
                
                count += j;
            }
            
            if(count < k){
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        
        return lo;
    }

    ////////////Find K-th Smallest Pair Distance
    public static int smallestDistancePair(int[] nums, int k) {
        Arrays.sort(nums);
        
        int lo = 0;
        for(int i = 0; i < nums.length - 1; i++){
            lo = Math.min(lo, nums[i + 1] - nums[i]);
        }
        
        int hi = nums[nums.length - 1] - nums[0];
        while(lo < hi){
            int mid = (lo + hi) / 2;
            
            int count = 0;
            
            int j = 0;
            for(int i = 0; i < nums.length; i++){
                while(j < nums.length && nums[j] - nums[i] <= mid){
                    j++;
                }
                
                count += (j - i - 1);
            }
            
            if(count < k){
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        
        return lo;
    }

    ////////////K-th Smallest Prime Fraction
    public static int[] kthSmallestPrimeFraction(int[] arr, int k) {
        double lo = 0.0;
        double hi = 1.0;
        int reqd = k;
        
        while(lo <= hi){
            double mid = (lo + hi) / 2;
            int p = 0;
            int q = 1;
            
            int actual = 0;
            int j = 0;
            for(int i = 0; i < arr.length; i++){
                while(j < arr.length && arr[i] > mid * arr[j]){
                    j++;
                }
                
                if(j == arr.length){
                    break;
                }
            
                actual += (arr.length - j);   
                if(arr[i] * q > p * arr[j]){
                    p = arr[i];
                    q = arr[j];
                }
            }
            
            
            if(actual < k){
                lo = mid;
            } else if(actual > k){
                hi = mid;
            } else {
                return new int[]{p, q};
            }
        }
        
        return null;
    }

    ////////////Search in Rotated Sorted Array
    public static int search(int[] nums, int target) {
        int lo = 0;
        int hi = nums.length - 1;
        
        while(lo < hi){
            int mid = (lo + hi) / 2;
            if(nums[mid] < nums[hi]){
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        
        int rot = lo;
        int s1 = binarySearch(nums, 0, rot - 1, target);
        if(s1 != -1){
            return s1;
        }

        int s2 = binarySearch(nums, rot, nums.length - 1, target);
        return s2;
    }

    public static int binarySearch(int[] arr, int lo, int hi, int val){
        while(lo <= hi){
            int mid = (lo + hi)/2;
            
            if(val > arr[mid]){
                lo = mid + 1;
            } else if(val < arr[mid]){
                hi = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    //-------------------------------------------12 Aug, 22-------------------------------------------------------------------------------




    public static void main(String[] args){
        // System.out.println(findMin(new int[]{3,4,5,1,2}));
        // System.out.println(smallestDivisor(new int[]{1,2,5,9}, 6));
        // System.out.println(findMinDiff(new ArrayList<Integer>(Arrays.asList(3, 4, 1, 9, 56, 7, 9, 12)), 8, 5));
        // System.out.println(splitArray(new int[]{7,2,5,10,8}, 2));
        // System.out.println(shipWithinDays(new int[]{1,2,3,4,5,6,7,8,9,10}, 5));
        // System.out.println(minEatingSpeed(new int[]{3,6,7,11}, 8));
        // System.out.println(minTime(new int[]{5,10,30,20,15}, 5, 3));
        // System.out.println(minimumSize(new int[]{2,4,8,2}, 4));
        // System.out.println(books(new ArrayList<Integer>(Arrays.asList(12, 34, 67, 90)), 2));
        // System.out.println(inversionCount(new long[]{2, 4, 1, 3, 5}, 5));
        // System.out.println(countSmaller(new int[]{5,2,6,1}));
        // System.out.println(kthSmallest(new int[][]{{1,5,9}, {10,11,13}, {12,13,15}}, 8));
        // System.out.println(findKthNumber(3, 3, 5));
        // System.out.println(smallestDistancePair(new int[]{1,3,1}, 1));
        // System.out.println(Arrays.toString(kthSmallestPrimeFraction(new int[]{1,2,3,5}, 3)));
        // System.out.println(search(new int[]{4,5,6,7,0,1,2}, 0));

    }
}