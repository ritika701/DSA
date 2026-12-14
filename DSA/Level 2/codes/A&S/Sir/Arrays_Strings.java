import java.util.*;
public class Arrays_Strings {
    //---------------------------------15 July, 22----------------------------------------------------------------------------------------------
    ////////////Container With Most Water
    public static int maxArea(int[] height) {
        int res = 0;
        
        int l = 0;
        int r = height.length - 1;
        while(l < r){
            int area = Math.min(height[l], height[r]) * (r - l);
            res = Math.max(res, area);
            
            if(height[l] < height[r]){
                l++;
            } else {
                r--;
            }
        }
        
        return res;
    }

    ////////////Squares of a Sorted Array
    public static int[] sortedSquares(int[] nums) {
        int[] res = new int[nums.length];
        
        int l = 0;
        int r = nums.length - 1;
        int k = res.length - 1;
        while(k >= 0){
            if(Math.abs(nums[l]) > Math.abs(nums[r])){
                res[k] = nums[l] * nums[l];
                l++;
            } else {
                res[k] = nums[r] * nums[r];
                r--;
            }
            
            k--;
        }
        
        return res;
    }

    ////////////Next Greater Element III
    public static int nextGreaterElement(int n) {
        char[] arr = (n + "").toCharArray(); //(n + "") -> n converted to string and then using toCharArray() converted to character array
        
        int i = arr.length - 1;
        while(i > 0){
            if(arr[i - 1] >= arr[i]){
                i--;
            } else {
                break;
            }
        }
        
        if(i == 0){
            return -1;
        }
        
        int idx1 = i - 1;
        
        int j = arr.length - 1;
        while(j > idx1){
            if(arr[j] > arr[idx1]){
                break;
            }
            j--;
        }
        
        // swap
        swap(arr, idx1, j);
        
        // reverse from end to i
        int left = i;
        int right = arr.length - 1;
        while(left < right){
            swap(arr, left, right);
            left++;
            right--;
        }
        
        String res = new String(arr);
        long val = Long.parseLong(res);  //value can be out of int range so putting the value in long
        return (val > Integer.MAX_VALUE? -1: (int)val);
    }
    
    static void swap(char[] arr, int i, int j){
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    ////////////Majority Element
    public static int majorityElement(int[] nums) {
        int count = 0;
        Integer me = null;
        
        for(int i = 0; i < nums.length; i++){
            if(count == 0){
                me = nums[i];
                count = 1;
            } else if(nums[i] == me){
                count++;
            } else {
                count--;
            }
        }
        return me;
    }

    //---------------------------------18 July, 22----------------------------------------------------------------------------------------------
    ////////////Max Chunks To Make Sorted
    public static int maxChunksToSorted(int[] arr) {
        if(arr.length == 0){
            return 0;
        }
        
        int count = 0;
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            max = Math.max(max, arr[i]);
            if(max == i){
                count++;
            }
        }
        
        return count;
    }

    ////////////Max Chunks To Make Sorted
    public static int maxChunksToSorted2(int[] arr) {
        int[] minfr = new int[arr.length];
        
        minfr[arr.length - 1] = arr[arr.length - 1];
        for(int i = arr.length - 2; i >= 0; i--){
            minfr[i] = Math.min(arr[i], minfr[i + 1]);
        }
        
        int res = 0;
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length - 1; i++){
            max = Math.max(max, arr[i]);
            if(max <= minfr[i + 1]){
                res++;
            }
        }
        return res + 1;
    }

    ////////////Number of Subarrays with Bounded Maximum
    public static int numSubarrayBoundedMax(int[] nums, int left, int right) {
        int s = -1;
        int e = -1;
        
        int res = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] >= left && nums[i] <= right){
                e = i;
            } else if(nums[i] > right){
                e = s = i;
            } else {
                // lesser than left
            }
            
            res += (e - s);
        }
        
        return res;
    }

    ////////////Long Pressed Name
    public static boolean isLongPressedName(String n, String t) {
        int i = 0;
        int j = 0;
        while(i < t.length()){
            if(j < n.length() && t.charAt(i) == n.charAt(j)){
                i++;
                j++;
            } else if(i > 0 && t.charAt(i) == t.charAt(i - 1)){
                i++;
            } else {
                return false; // ssaaedd saeed
            }
        }
        
        return j == n.length(); // aalexx alexa
    }

    ////////////Largest Number At Least Twice of Others
    public static int dominantIndex(int[] nums) {
        int idx1 = -1;
        int idx2 = -1;
        
        for(int i = 0; i < nums.length; i++){
            if(idx1 == -1 || nums[i] >= nums[idx1]){
                idx2 = idx1;
                idx1 = i;
            } else if(idx2 == -1 || nums[i] >= nums[idx2]){
                 idx2 = i;
            }
        }
        
        if(nums[idx1] >= 2 * nums[idx2]){
            return idx1;
        } else {
            return -1;
        } 
    }

    //---------------------------------20 July, 22----------------------------------------------------------------------------------------------
    ////////////Sort Array By Parity
    public static int[] sortArrayByParity(int[] nums) {
        int i = 0;
        int j = 0;
        
        while(i < nums.length){
            if(nums[i] % 2 == 1){
                i++;
            } else {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                
                i++;
                j++;
            }
        }
        
        return nums;
    }

    ////////////Reverse Vowels of a String
    public static String reverseVowels(String s) {
        String check = "aeiouAEIOU";
        
        StringBuilder sb = new StringBuilder(s);
        int li = 0;
        int ri = sb.length() - 1;
        
        while(li < ri){
            while(li < ri && check.indexOf(sb.charAt(li)) == -1){
                li++;
            }
            
            while(li < ri && check.indexOf(sb.charAt(ri)) == -1){
                ri--;
            }
            
            char temp = sb.charAt(li);
            sb.setCharAt(li, sb.charAt(ri));
            sb.setCharAt(ri, temp);
            
            li++;
            ri--;
        }
        
        return sb.toString();
    }

    ////////////Minimum Moves to Equal Array Elements II 
    public static int minMoves2(int[] nums) {
        Arrays.sort(nums);
        
        int li = 0;
        int ri = nums.length - 1;
        int res = 0;
        while(li < ri){
            res += nums[ri] - nums[li];
            li++;
            ri--;
        }
        
        return res;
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
        char[] arr = (num + "").toCharArray();
        
        int[] right = new int[arr.length];
        for(int i = arr.length - 1; i >= 0; i--){
            if(i == arr.length - 1){
                right[i] = -1;
            } else if(i == arr.length - 2){
                right[i] = arr.length - 1;
            } else {
                if(arr[i + 1] > arr[right[i + 1]]){ //ascii value of character is compared. Bigger Num -> Bigger ascii value
                    right[i] = i + 1;
                } else {
                    right[i] = right[i + 1]; 
                }
            }
        }
        
        for(int i = 0; i < arr.length - 1; i++){
            if(arr[i] < arr[right[i]]){
                char temp = arr[i];
                arr[i] = arr[right[i]];
                arr[right[i]] = temp;
                break;
            }
        }
        
        return Integer.parseInt(new String(arr));
    }

    ////////////Maximize Distance to Closest Person
    public static int maxDistToClosest(int[] seats) {
        int j = -1;
        
        int res = 0;
        for(int i = 0; i < seats.length; i++){
            if(seats[i] == 1){
                int ans = 0;
                
                if(j < 0){
                    ans = i;
                } else {
                    ans = (i - j) / 2;
                }
                
                res = Math.max(res, ans);
                j = i;
            }
        }
        
        int ans = seats.length - 1 - j;
        res = Math.max(res, ans);
        
        return res;
    }

    //---------------------------------21 July, 22----------------------------------------------------------------------------------------------
    ////////////Sort the Matrix Diagonally - Method 1
    public static int[][] diagonalSort1(int[][] mat) {
        HashMap<Integer, PriorityQueue<Integer>> map = new HashMap<>();
        
        int m = mat.length;
        int n = mat[0].length;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                int gap = i - j;
                
                if(map.containsKey(gap) == false){
                    map.put(gap, new PriorityQueue<>());
                }
                
                map.get(gap).add(mat[i][j]);
            }
        }
        
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                int gap = i - j;
                mat[i][j] = map.get(gap).remove();
            }
        }
        
        return mat;
    }

    ////////////Sort the Matrix Diagonally - Method 2
    public static int[][] diagonalSort2(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        
        for(int gap = -(m - 1); gap <= (n - 1); gap++){
            ArrayList<Integer> diag = new ArrayList<>();
            int i = gap < 0? -gap: 0;
            int j = gap < 0? 0: gap;
            while(i < m && j < n){
                diag.add(mat[i][j]);
                i++;
                j++;
            }
            
            Collections.sort(diag);
            i = gap < 0? -gap: 0;
            j = gap < 0? 0: gap;
            int idx = 0;
            while(i < m && j < n){
                mat[i][j] = diag.get(idx);
                idx++;
                i++;
                j++;
            }
        }
        
        return mat;
    }

    ////////////First Missing Positive
    public static int firstMissingPositive(int[] nums) {
        int n = nums.length;
        
        for(int i = 0; i < nums.length; i++){
            if(nums[i] <= 0 || nums[i] > n){
                nums[i] = n + 1;
            }
        }
        
        for(int i = 0; i < nums.length; i++){
            int val = Math.abs(nums[i]);
            
            if(val <= n){
                int idx = val - 1;
                
                if(nums[idx] > 0){ //if numbers are duplicate. If 3 comes 2 times it will make index 2 +ve again
                    nums[idx] = -1 * nums[idx];
                }
            }
        }
        
        for(int i = 0; i < nums.length; i++){
            if(nums[i] > 0){
                return i + 1;
            }
        }
        
        return n + 1;
    }

    ////////////Pairs of Songs With Total Durations Divisible by 60
    public static int numPairsDivisibleBy60(int[] time) {
        int[] fmap = new int[60];
        
        int res = 0;
        for(int t: time){
            int val = t % 60;
            
            if(val == 0){
                res += fmap[0];
            } else {
                res += fmap[60 - val];
            }
            
            fmap[val]++;
        }
        
        return res;
    }

    ////////////Minimum Number of Platforms Required for a Railway/Bus Station
    static int findPlatform(int arr[], int dep[], int n){
        Arrays.sort(arr);
        Arrays.sort(dep);
        
        int count = 0;
        int max = 0;
        
        int i = 0;
        int j = 0;
        while(i < arr.length && j < dep.length){
            if(arr[i] <= dep[j]){
                i++;
                count++;
            } else {
                j++;
                count--;
            }
            
            max = Math.max(count, max);
        }
        
        return max;
        
    }

    ////////////Car Pooling - Method 1 - Using HashMap
    public static boolean carPooling1(int[][] trips, int capacity) {
        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> stops = new ArrayList<>();
        
        for(int[] trip: trips){
            int people = trip[0];
            int from = trip[1];
            int to = trip[2];
            
            if(map.containsKey(from) == false){
                map.put(from, +people);
                stops.add(from);
            } else {
                map.put(from, map.get(from) + people);
            }
            
            if(map.containsKey(to) == false){
                map.put(to, -people);
                stops.add(to);
            } else {
                map.put(to, map.get(to) - people);
            }
        }
        
        Collections.sort(stops);
        int pic = 0;
        for(int stop: stops){
            int delta = map.get(stop);
            pic += delta;
            
            if(pic > capacity){
                return false;
            }
        }
        
        return true;
    }

    ////////////Car Pooling - Method 2 - Using TreeMap
    public static boolean carPooling2(int[][] trips, int capacity) {
        int[] map = new int[1001]; 
        TreeSet<Integer> stops = new TreeSet<>();

        for(int[] trip: trips){
            int people = trip[0];
            int from = trip[1];
            int to = trip[2];

            map[from] += people;
            stops.add(from);

            map[to] -= people;
            stops.add(to);
        }

        int pic = 0;
        for(int stop: stops){
            int delta = map[stop];
            pic += delta;

            if(pic > capacity){
                return false;
            }
        }
        return true;
    }

    ////////////Car Pooling - Method 3 - Using PQ
    static class Pair implements Comparable<Pair> {
        int time;
        int delta;
        
        Pair(int time, int delta){
            this.time = time;
            this.delta = delta;
        }
        
        public int compareTo(Pair o){
            if(this.time != o.time){
                return this.time - o.time;
            } else {
                if(this.delta < 0){
                    return -1;
                } else if(o.delta < 0){
                    return +1;
                } else {
                    return 0;
                }
            }
        }
    }
    
    public static boolean carPooling3(int[][] trips, int capacity) {
        int[] map = new int[1001];
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        
        for(int[] trip: trips){
            pq.add(new Pair(trip[1], +trip[0]));
            pq.add(new Pair(trip[2], -trip[0]));
        }
        
        int pic = 0;
        while(pq.size() > 0){
            Pair rem = pq.remove();
            pic += rem.delta;
            
            if(pic > capacity){
                return false;
            } else if(pic < 0){
                pic = 0;
            }
        }
        
        return true;
    }

    //---------------------------------22 July, 22----------------------------------------------------------------------------------------------
    ////////////Minimum Moves to Equal Array Elements
    public static int minMoves(int[] nums) {
        int min = Integer.MAX_VALUE;
        for(int num: nums){
            min = Math.min(min, num);
        }
        
        int res = 0;
        for(int num: nums){
            res += num - min;
        }
        
        return res;
    }

    ////////////Boats to Save People
    public static int numRescueBoats(int[] people, int limit) {
        int ans = 0;
        
        Arrays.sort(people);
        int l = 0;
        int r = people.length - 1;
        
        while(l < r){
            int val = people[l] + people[r];
            
            if(val <= limit){
                ans++;
                l++;
                r--;
            } else {
                ans++;
                r--;
            }
        }
        
        if(l == r){ //if we come out of loop eithr l > r (elements are finished) or l == r (one ele is left to process)
            ans += 1;
        }
        
        return ans;
    }

    ////////////Key Pair
    static boolean hasArrayTwoCandidates(int arr[], int n, int x) {
        Arrays.sort(arr);
        
        int l = 0;
        int r = arr.length - 1;
        
        while(l < r){
            if(arr[l] + arr[r] < x){
                l++;
            } else if(arr[l] + arr[r] > x){
                r--;
            } else {
                return true;
            }
        }
        
        return false;
    }

    ////////////Find Pair Given Difference
    public static boolean findPair(int arr[], int size, int n){
        Arrays.sort(arr);
        
        int j = 0;
        int i = 1;
        
        while(i < arr.length){
            if(arr[i] - arr[j] > n){
                j++;
                if(j == i){
                    i++;
                }
            } else if(arr[i] - arr[j] < n){
                i++;
            } else {
                return true;
            }
        }
        
        return false;
    }

    ////////////Best Meeting Point - Method 1 (Happend in class, not submitted becuase code got lost in pepcoding portal)
    public static int minTotalDistance1(int[][] grid){
        ArrayList<Integer> rows = new ArrayList<>();

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[i].length; j++){
                if(grid[i][j] == 1){
                    rows.add(i);
                }
            }
        }

        ArrayList<Integer> columns = new ArrayList<>();

        for(int j = 0; j < grid[0].length; j++){
            for(int i = 0; i < grid.length; i++){
                if(grid[i][j] == 1){
                    columns.add(j);
                }
            }
        }

        int r = rows.get(rows.size() / 2);
        int c = columns.get(columns.size() / 2);

        int d1 = 0;
        for(int row: rows){
            d1 += Math.abs(row - r);
        }

        int d2 = 0;
        for(int column: columns){
            d2 += Math.abs(column - c);
        }

        return d1 + d2;
    }

    ////////////Best Meeting Point - Method 2 (Github code, not discussed in the class)
    public static int minTotalDistance2(int[][] grid) {
        ArrayList<Integer> xcord = new ArrayList<>();
        ArrayList<Integer> ycord = new ArrayList<>();

        // for row coordinates
        for(int r = 0; r < grid.length; r++) {
            for(int c = 0; c < grid[0].length; c++) {
                if(grid[r][c] == 1) {
                    xcord.add(r);
                }
            }
        }

        // for col coordinates
        for(int c = 0; c < grid[0].length; c++) {
            for(int r = 0; r < grid.length; r++) {
                if(grid[r][c] == 1) {
                    ycord.add(c);
                }
            }
        }

        int x = xcord.get(xcord.size() / 2);
        int y = ycord.get(ycord.size() / 2);
        
        // calculate distance
        int dist = 0;
        for(int i = 0; i < xcord.size(); i++) {
            dist += Math.abs(xcord.get(i) - x) + Math.abs(ycord.get(i) - y);
        }
        return dist;
    }

    //---------------------------------25 July, 22----------------------------------------------------------------------------------------------
    ////////////Partition Labels
    public static List<Integer> partitionLabels(String s) {
        int[] map = new int[26];
        Arrays.fill(map, -1);
        
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            map[ch - 'a'] = i;
        }
        
        int beg = 0;
        int end = 0;
        ArrayList<Integer> res = new ArrayList<>();
        
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            end = Math.max(end, map[ch - 'a']);
            
            if(i == end){
                int len = end - beg + 1;
                res.add(len);
                end = beg = i + 1;
            }
        }
        
        return res;
    }

    ////////////Partition Array into Disjoint Intervals - method 1
    public static int partitionDisjoint1(int[] nums) {
        int[] left = new int[nums.length];
        int[] right = new int[nums.length];
        
        for(int i = 0; i < nums.length; i++){
            if(i == 0){
                left[i] = nums[i];
            } else {
                left[i] = Math.max(nums[i], left[i - 1]);
            }
        }
        
        for(int i = nums.length - 1; i >= 0; i--){
            if(i == nums.length - 1){
                right[i] = nums[i];
            } else {
                right[i] = Math.min(nums[i], right[i + 1]);
            }
        }
        
        int ans = -1;
        for(int i = 0; i < nums.length - 1; i++){
            if(left[i] <= right[i + 1]){
                ans = i + 1;
                break;
            }
        }
        
        return ans;
    }

    ////////////Partition Array into Disjoint Intervals - method 2
    public static int partitionDisjoint2(int[] nums) {
        int pi = 0;
        int mtp = nums[0];
        int mts = nums[0];
        
        for(int i = 1; i < nums.length; i++){
            mts = Math.max(nums[i], mts);
            
            if(nums[i] < mtp){
                pi = i;
                mtp = mts;
            }
        }
        
        return pi + 1;
    }

    ////////////Reach a Number
    public static int reachNumber(int target) {
        int x = 0;
        target = Math.abs(target);

        while(true){
            int range = x * (x + 1) / 2;
            if(range >= target && range % 2 == target % 2){
                break;
            }
            x++;
        }   
        return x;
    }

    //---------------------------------27 July, 22----------------------------------------------------------------------------------------------
    ////////////Consecutive Numbers Sum
    public static int consecutiveNumbersSum(int n) {
        int res = 0;
        int k = 1;
        
        int check = k * (k - 1) / 2;
        while(check < n){
            if ((n - check) % k == 0){
                res++;
            }
            k++;
            check = k * (k - 1) / 2;
        }
        
        return res;
    }

    ////////////Push Dominoes
    public static String pushDominoes(String dominoes) {
        dominoes = "L" + dominoes + "R";
        int pi = 0;
        
        char[] arr = dominoes.toCharArray();
        for(int i = 1; i < arr.length; i++){  //loop starting from 1 to arr.length-2 because we have added L at first and R at last
            if(arr[i] == 'R'){
                if(arr[pi] == 'L'){
                    // nothing to do
                } else if(arr[pi] == 'R'){
                    for(int x = pi + 1; x < i; x++){
                        arr[x] = 'R';
                    }
                }
                
                pi= i;
            } else if(arr[i] == 'L'){
                if(arr[pi] == 'L'){
                    for(int x = pi + 1; x < i; x++){
                        arr[x] = 'L';
                    }
                } else if(arr[pi] == 'R'){
                    int left = pi + 1;
                    int right = i - 1;
                    while(left < right){
                        arr[left] = 'R';
                        arr[right] = 'L';
                        left++;
                        right--;
                    }
                }
                
                pi = i;
            }
        }
        
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i < arr.length - 1; i++){
            sb.append(arr[i]);
        }
        
        return sb.toString();
    }

    ////////////Maximum Subarray
    public static int maxSubArray(int[] nums) {
        int res = Integer.MIN_VALUE;
        
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            if(sum < 0){
                sum = nums[i];
            } else {
                sum += nums[i];
            }
            
            res = Math.max(res, sum);
        }
        
        return res;
    }

    ////////////Maximum Product Subarray - method 1
    public static int maxProduct1(int[] nums) {
        int res = Integer.MIN_VALUE;
        
        int prd = 1;
        for(int i = 0; i < nums.length; i++){
            prd = prd * nums[i];
            if(prd > res){
                res = prd;
            }
            
            if(prd == 0){
                prd = 1;
            }
        }
        
        prd = 1;
        for(int i = nums.length - 1; i >= 0; i--){
            prd = prd * nums[i];
            if(prd > res){
                res = prd;
            }
            
            if(prd == 0){
                prd = 1;
            }
        }
        
        return res;
    }

    ////////////Maximum Product Subarray- method 2
    public static int maxProduct2(int[] nums) {
        int res = nums[0];
        int max = nums[0];
        int min = nums[0];
        
        for(int i = 1; i < nums.length; i++){
            if(nums[i] >= 0){
                max = Math.max(max * nums[i], nums[i]);
                min = Math.min(min * nums[i], nums[i]);
            } else {
                int temp = max;
                max = Math.max(min * nums[i], nums[i]);
                min = Math.min(temp * nums[i], nums[i]);
            }
            
            res = Math.max(res, max);
        }
        
        return res;
    }

    ////////////Count Primes
    public static int countPrimes(int n) {
        if(n < 2){
            return 0;
        }
        
        boolean[] primes = new boolean[n + 1];
        Arrays.fill(primes, true);
        
        primes[0] = false;
        primes[1] = false;
        
        for(int tbl = 2; tbl * tbl <= n; tbl++){
            if(primes[tbl] == false){
                continue;
            }
            
            for(int ja = tbl; tbl * ja <= n; ja++){
                primes[tbl * ja] = false;
            }
        }
        
        int count = 0;
        for(int i = 0; i < primes.length - 1; i++){
            if(primes[i] == true){
                count++;
            }
        }
        
        return count;
    }

    //---------------------------------28 July, 22----------------------------------------------------------------------------------------------
    ////////////Maximum Sum of Two Non-Overlapping Subarrays
    public static int maxSumTwoNoOverlap(int[] nums, int fl, int sl) {
        int max1 = getMax(nums, fl, sl);
        int max2 = getMax(nums, sl, fl);
        return Math.max(max1, max2);
    }
    
    public static int getMax(int[] nums, int fl, int sl){
        int[] left = new int[nums.length];
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];
            if(i == fl - 1){
                left[i] = sum;
            } else if(i >= fl){
                sum -= nums[i - fl];
                left[i] = Math.max(left[i - 1], sum);
            }
        }
        
        int[] right = new int[nums.length];
        sum = 0;
        for(int i = nums.length - 1; i >= 0; i--){
            sum += nums[i];
            if(i == nums.length - sl){
                right[i] = sum;
            } else if(i < nums.length - sl){
                sum -= nums[i + sl];
                right[i] = Math.max(sum, right[i + 1]);
            }
        }
        
        int max = Integer.MIN_VALUE;
        
        for(int i = fl - 1; i < nums.length - sl; i++){
            max = Math.max(max, left[i] + right[i + 1]);
        }
        
        return max;
    }

    ////////////Trapping Rain Water
    public static int trap(int[] height) {
        int[] left = new int[height.length];
        for(int i = 0; i < left.length; i++){
            if(i == 0){
                left[i] = height[i];
            } else {
                left[i] = Math.max(height[i], left[i - 1]);
            }
        }
        
        int[] right = new int[height.length];
        for(int i = right.length - 1; i >= 0; i--){
            if(i == right.length - 1){
                right[i] = height[i];
            } else {
                right[i] = Math.max(height[i], right[i + 1]);
            }
        }
        
        int val = 0;
        for(int i = 0; i < height.length; i++){
            val += Math.min(left[i], right[i]) - height[i];
        }
        return val;
    }

    ////////////Merge Intervals
    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a , b) -> {
            return a[0] - b[0];
        });
        
        ArrayList<int[]> list = new ArrayList<>();
        for(int[] interval: intervals){
            if(list.size() == 0){
                list.add(interval);
            } else {
                int[] last = list.get(list.size() - 1);
                if(interval[0] > last[1]){
                    list.add(interval);
                } else {
                    last[1] = Math.max(last[1], interval[1]);
                }
            }
        }
        
        return list.toArray(new int[list.size()][2]);
    }

    ////////////Insert Interval
    public static int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int[]> res = new ArrayList<>();
        
        int i = 0;
        while(i < intervals.length && intervals[i][1] < newInterval[0]){
            res.add(intervals[i]);
            i++;
        }
        
        int[] interval = newInterval;
        while(i < intervals.length && intervals[i][0] <= interval[1]){
            interval[0] = Math.min(intervals[i][0], interval[0]);
            interval[1] = Math.max(intervals[i][1], interval[1]);
            i++;
        }
        
        res.add(interval);
        while(i < intervals.length){
            res.add(intervals[i]);
            i++;
        }
        
        return res.toArray(new int[res.size()][2]);
    }

    ////////////Interval List Intersections
    public static int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        ArrayList<int[]> list = new ArrayList<>();
        int i = 0;
        int j = 0;
        
        while(i < firstList.length && j < secondList.length){
            int lo = Math.max(firstList[i][0], secondList[j][0]);
            int hi = Math.min(firstList[i][1], secondList[j][1]);
            
            if(lo <= hi){
                list.add(new int[]{lo, hi});
            }
            
            if(firstList[i][1] < secondList[j][1]){
                i++;
            } else {
                j++;
            }
        }
        
        return list.toArray(new int[list.size()][2]);
    }

    //---------------------------------28 July, 22----------------------------------------------------------------------------------------------
    ////////////Sum of Subsequence Widths
    static long MOD = 1000000007L;
    
    public static int sumSubseqWidths(int[] nums) {
        Arrays.sort(nums);
        
        
        long ans = 0;
        long p = 1;
        
        int j = nums.length-1;
        for(int i = 0; i < nums.length; i++){
            ans = (ans + p * nums[i] - p * nums[j]) % MOD;
            p = (p * 2) % MOD;
            j--;
        }
        
        return (int)ans;
    }

    ////////////Minimum Number of Arrows to Burst Balloons
    public static int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a, b) -> {
            if(a[0] > b[0]){
                return 1;
            } else if(a[0] == b[0]){
                return 0;
            } else {
                return -1;
            }
        });
        
        int count = 1;
        int end = points[0][1];
        for(int i = 0; i < points.length; i++){
            int[] p = points[i];
            if(p[0] > end){
                count++;
                end = p[1];
            } else {
                end = Math.min(end, p[1]);
            }
        }
        
        return count;
    }

    ////////////Gas Station
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int csum = 0;
        int osum = 0;
        int si = 0;
        
        for(int i = 0; i < gas.length; i++){
            osum += (gas[i] - cost[i]);
            csum += (gas[i] - cost[i]);

            if(csum < 0){
                csum = 0;
                si = i + 1;
            }
        }
        
        if(osum >= 0){
            return si;
        } else {
            return -1;
        }
    }

    ////////////Sliding Window Maximum
    public static int[] maxSlidingWindow(int[] nums, int k) {
        int[] nge = new int[nums.length];
        Stack<Integer> st = new Stack<>();
        
        st.push(nums.length - 1);
        nge[nums.length - 1] = nums.length;
        
        for(int i = nums.length - 2; i >= 0; i--){
            int val = nums[i];
            while(st.size() > 0 && val >= nums[st.peek()]){
                st.pop();
            }
            
            if(st.size() == 0){
                nge[i] = nums.length;
            } else {
                nge[i] = st.peek();
            }
            
            st.push(i);
        }
        
        
        int[] res = new int[nums.length - k + 1];
        int j = 0;
        for(int i = 0; i < res.length; i++){
            if(j < i){
                j = i;
            }
            
            while(nge[j] <= i + k - 1){
                j = nge[j];
            }
            
            res[i] = nums[j];
        }
     
        return res;
    }

    ////////////Maximum Product of Three Numbers
    public static int maximumProduct(int[] nums) {
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;
        
        for(int num: nums){
            if(num <= min1){
                min2 = min1;
                min1 = num;
            } else if(num <= min2){
                min2 = num;
            }
            
            if(num >= max1){
                max3 = max2;
                max2 = max1;
                max1 = num;
            } else if(num >= max2){
                max3 = max2;
                max2 = num;
            } else if(num >= max3){
                max3 = num;
            }
        }
        
        return Math.max(min1 * min2 * max1, max3 * max2 * max1);
    }

    //---------------------------------1 Aug, 22----------------------------------------------------------------------------------------------
    ////////////Balance Array
    public static int solve(ArrayList<Integer> A) {
        int os = 0;
        int es = 0;
        for(int i = 0; i < A.size(); i++){
            if(i % 2 == 0){
                es += A.get(i);
            } else {
                os += A.get(i);
            }
        }
        
        int los = 0;
        int les = 0;
        int ans = 0;
        for(int i = 0; i < A.size(); i++){
            if(i % 2 == 0){
                int res = es - les - A.get(i);
                int ros = os - los;
                
                if(los + res == les + ros){
                    ans++;
                }
                
                les += A.get(i);
            } else {
                int res = es - les;
                int ros = os - los - A.get(i);
                
                if(los + res == les + ros){
                    ans++;
                }
                
                los += A.get(i);
            }
        }
        
        return ans;
    }

    ////////////Car Fleet - Method 1
    public static int carFleet1(int target, int[] position, int[] speed) {
        TreeMap<Integer, Integer> map = new TreeMap<>(Collections.reverseOrder());
        for(int i = 0; i < position.length; i++){
            map.put(position[i], speed[i]);
        }
        
        double time = 0;
        int groups = 0;
        for(Map.Entry<Integer, Integer> car: map.entrySet()){
            int pos = car.getKey();
            int sp = car.getValue();

            int dist = target - pos;
            double ctime = dist * 1.0 / sp;
            if(ctime > time){
                time = ctime;
                groups++;
            }
        }
        
        return groups;
    }

    ////////////Car Fleet - Method 2
    static class Car2 implements Comparable<Car2> {
        int pos;
        int speed;
        
        Car2(int pos, int speed){
            this.pos = pos;
            this.speed = speed;
        }
        
        public int compareTo(Car2 c){
            return c.pos - this.pos;
        }
    }

    public static int carFleet2(int target, int[] position, int[] speed) {
        PriorityQueue<Car2> pq = new PriorityQueue<>();
        for(int i = 0; i < position.length; i++){
            Car2 c = new Car2(position[i], speed[i]);
            pq.add(c);
        }
         
        int groups = 0;
        double time = 0;
        while(pq.size() > 0){
            Car2 c = pq.remove();
            double ctime = (target - c.pos) * 1.0 / c.speed;
            if(ctime > time){
                time = ctime;
                groups++;
            }
        }
        
        return groups;
    }

    ////////////Car Fleet - Method 3
    static class Car implements Comparable<Car> {
        int pos;
        int speed;
        
        Car(int pos, int speed){
            this.pos = pos;
            this.speed = speed;
        }
        
        public int compareTo(Car c){
            return this.pos - c.pos;
        }
    }

    public static int carFleet3(int target, int[] position, int[] speed) {
        Car[] cars = new Car[position.length];
        for(int i = 0; i < position.length; i++){
            cars[i] = new Car(position[i], speed[i]);
        }
        
        Arrays.sort(cars);
        
        int groups = 0;
        double time = 0;
        for(int i = cars.length - 1; i >= 0; i--){
            Car c = cars[i];
            double ctime = (target - c.pos) * 1.0 / c.speed;
            if(ctime > time){
                time = ctime;
                groups++;
            }
        }
        
        return groups;
    }
    
    ///////////Maximum sum of smallest and second smallest in an array
    public static long pairWithMaxSum(long arr[], long N){
        long ans = 0;
        
        for(int i = 0; i < N - 1; i++){
            if(arr[i] + arr[i + 1] > ans) {
                ans = arr[i] + arr[i + 1];
            }
        }
        
        return ans;
    }

    ////////////Smallest Range Covering Elements from K Lists
    static class RPair implements Comparable<RPair> {
        int li;
        int di;
        int val;

        RPair(int li, int di, int val){
            this.li = li;
            this.di = di;
            this.val = val;
        }

        public int compareTo(RPair o){
            return this.val - o.val;
        }
    }

    public static int[] smallestRange(List<List<Integer>> nums){
        PriorityQueue<RPair> pq = new PriorityQueue<>();

        int max = Integer.MIN_VALUE;
        for(int i = 0; i < nums.size(); i++){
            pq.add(new RPair(i, 0, nums.get(i).get(0)));
            max = Math.max(max, nums.get(i).get(0));
        }

        int rbeg = 0;
        int rend = 0;
        int rsize = Integer.MAX_VALUE;

        while(pq.size() == nums.size()){
            RPair p = pq.remove();
            int crsize = max - p.val;
            if(crsize < rsize){
                rsize = crsize;
                rbeg = p.val;
                rend = max;
            }

            if(p.di < nums.get(p.li).size() - 1){
                p.di++;
                p.val = nums.get(p.li).get(p.di);
                pq.add(p);

                if(p.val > max){
                    max = p.val;
                }
            }
        }

        return new int[] {rbeg, rend};
    }


    ////////////First negative integer in every window of size k
    public static long[] printFirstNegativeInteger(long A[], int N, int K){
        long[] ans = new long[N - K + 1];
        int j = 0;
        for(int i = 0; i <= N - K; i++){
            if(j < i){
                j = i;
            }
            
            while(j < i + K - 1 && A[j] >= 0){
                j++;
            }
            
            if(A[j] < 0){
                ans[i] = A[j];
            }
        }
        
        return ans;
    }

    //---------------------------------4 Aug, 22----------------------------------------------------------------------------------------------
    ////////////Max Consecutive Ones III
    public static int longestOnes(int[] nums, int k) {
        int i = 0;
        int j = 0;
        
        int res = 0;
        int countz = 0;
        
        while(i < nums.length){
            if(nums[i] == 0){
                countz++;
            }
            
            while(countz > k){
                if(nums[j] == 0){
                    countz--;
                }
                j++;
            }
            
            
            res = Math.max(res, i - j + 1);
            i++;
        }
        
        return res;
    }

    ////////////Digit multiplier
    static String getSmallest(Long N) {
        // code here
        StringBuilder sb = new StringBuilder();
        if(N < 10){
            return N + "";
        }
        
        for(int div = 9; div > 1; div--){
            while(N % div == 0){
                N = N / div;
                sb.append(div);
            }
        }
        
        if(N >= 10){
            return "-1";
        }
        
        
        return sb.reverse().toString();
    }


    public static void main(String[] args){
        // System.out.println(maxArea(new int[]{1,8,6,2,5,4,8,3,7}));
        // System.out.println(Arrays.toString(sortedSquares(new int[]{-4,-1,0,3,10})));
        // System.out.println(nextGreaterElement(12));
        // System.out.println(majorityElement(new int[]{2,2,1,1,1,2,2}));
        // System.out.println(maxChunksToSorted(new int[]{1,0,2,3,4}));
        // System.out.println(maxChunksToSorted2(new int[]{2,1,3,4,4}));
        // System.out.println(numSubarrayBoundedMax(new int[]{2,1,4,3},2,3));
        // System.out.println(isLongPressedName("alex", "aaleex"));
        // System.out.println(dominantIndex(new int[]{3,6,1,0}));
        // System.out.println(Arrays.toString(sortArrayByParity(new int[]{3,1,2,4})));
        // System.out.println(reverseVowels("hello"));
        // System.out.println(minMoves2(new int[]{1,2,3}));
        // System.out.println(Arrays.toString(productExceptSelf(new int[]{1,2,3,4})));
        // System.out.println(maximumSwap(2736));
        // System.out.println(maxDistToClosest(new int[]{1,0,0,0,1,0,1}));

        // int[][] arr1 = diagonalSort1(new int[][]{{3,3,1,1},{2,2,1,2},{1,1,1,2}});
        // int[][] arr2 = diagonalSort2(new int[][]{{3,3,1,1},{2,2,1,2},{1,1,1,2}});
        // for(int i = 0; i < arr2.length; i++){
        //     for(int j = 0; j < arr2[0].length; j++){
        //         System.out.print(arr2[i][j] + " ");
        //     }
        //     System.out.println();
        // }

        // System.out.println(firstMissingPositive(new int[]{1,2,0}));
        // System.out.println(numPairsDivisibleBy60(new int[]{30,20,150,100,40}));
        // System.out.println(findPlatform(new int[]{900, 940, 950, 1100, 1500, 1800}, new int[]{910, 1200, 1120, 1130, 1900, 2000}, 6)); //removed 0 from front of the number as it was giving error
        // System.out.println(carPooling1(new int[][]{{2,1,5},{3,3,7}}, 5));
        // System.out.println(carPooling2(new int[][]{{2,1,5},{3,3,7}}, 5));
        // System.out.println(carPooling3(new int[][]{{2,1,5},{3,3,7}}, 5));
        // System.out.println(minMoves(new int[]{1,2,3}));
        // System.out.println(numRescueBoats(new int[]{3,2,2,1}, 3));
        // System.out.println(hasArrayTwoCandidates(new int[]{1, 4, 45, 6, 10, 8}, 6, 16));
        // System.out.println(findPair(new int[]{5, 20, 3, 2, 5, 80}, 6, 78));
        // System.out.println(minTotalDistance1(new int[][]{{1,0,0,0,1}, {0,0,0,0,0}, {0,0,1,0,0}}));
        // System.out.println(minTotalDistance2(new int[][]{{1,0,0,0,1}, {0,0,0,0,0}, {0,0,1,0,0}}));
        // System.out.println(partitionLabels("ababcbacadefegdehijhklij"));
        // System.out.println(partitionDisjoint1(new int[]{5,0,3,8,6}));
        // System.out.println(partitionDisjoint2(new int[]{5,0,3,8,6}));
        // System.out.println(reachNumber(8));
        // System.out.println(consecutiveNumbersSum(5));
        // System.out.println(pushDominoes(".L.R...LR..L.."));
        // System.out.println(maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4}));
        // System.out.println(maxProduct1(new int[]{2,3,-2,4}));
        // System.out.println(maxProduct2(new int[]{2,3,-2,4}));
        // System.out.println(countPrimes(10));
        // System.out.println(maxSumTwoNoOverlap(new int[]{2,1,5,6,0,9,5,0,3,8}, 4, 3));
        // System.out.println(trap(new int[]{0,1,0,2,1,0,1,3,2,1,2,1}));
        // System.out.println(Arrays.deepToString(merge(new int[][]{{1,4}, {4,5}})));
        // System.out.println(Arrays.deepToString(insert(new int[][]{{1,3}, {6,9}}, new int[]{2,5})));
        // System.out.println(Arrays.deepToString(intervalIntersection(new int[][]{{1,3}, {5,9}}, new int[][]{})));
        // System.out.println(sumSubseqWidths(new int[]{2,1,3}));
        // System.out.println(findMinArrowShots(new int[][]{{10,16}, {2,8}, {1,6}, {7,12}}));
        // System.out.println(canCompleteCircuit(new int[]{1,2,3,4,5}, new int[]{3,4,5,1,2}));
        // System.out.println(Arrays.toString(maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7}, 3)));
        // System.out.println(maximumProduct(new int[]{1,2,3}));
        // System.out.println(solve(new ArrayList<>(Arrays.asList(5, 5, 2, 5, 8))));
        // System.out.println(carFleet1(12, new int[]{10,8,0,5,3}, new int[]{2,4,1,1,3}));
        // System.out.println(carFleet2(12, new int[]{10,8,0,5,3}, new int[]{2,4,1,1,3}));
        // System.out.println(carFleet3(12, new int[]{10,8,0,5,3}, new int[]{2,4,1,1,3}));
        // System.out.println(pairWithMaxSum(new long[]{4, 3, 1, 5, 6}, 5));

        // List<List<Integer>> al = new ArrayList<>();
        // al.add(new ArrayList<Integer>(Arrays.asList(4,10,15,24,26)));
        // al.add(new ArrayList<Integer>(Arrays.asList(0,9,12,20)));
        // al.add(new ArrayList<Integer>(Arrays.asList(5,18,22,30)));
        // System.out.println(Arrays.toString(smallestRange(al)));

        // System.out.println(Arrays.toString(printFirstNegativeInteger(new long[]{-8, 2, 3, -6, 10}, 5, 2)));
        // System.out.println(longestOnes(new int[]{1,1,1,0,0,0,1,1,1,1,0}, 2));
        System.out.println(getSmallest(100l));

    }
}