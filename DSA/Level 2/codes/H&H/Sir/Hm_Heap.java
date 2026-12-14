import java.util.*;

public class Hm_Heap{
    //-------------------------------8_OCT_2022------------------------------------------------------------------------------------
    ///////////X of a kind in a deck
    public static boolean hasGroupsSizeX(int[] deck) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int card: deck){
            map.put(card, map.getOrDefault(card, 0) + 1);
        }
        
        int ans = 0;
        
        // System.out.println(map.keySet());
        for(int card: map.keySet()){
            int count = map.get(card);
            ans = gcd(ans, count);
            // System.out.println(ans);
        } 
        
        return ans > 1;
    }
    
    public static int gcd(int a, int b){
        if(a % b == 0){
            return b;
        } else {
            return gcd(b, a % b);    
        }    
    }

    ///////////Check Arithmetic Progression
    static boolean checkIsAP(int arr[] ,int n){
        HashSet<Integer> set = new HashSet<>();
        int min = Integer.MAX_VALUE;
        int smin = Integer.MAX_VALUE;
        for(int val: arr){
            set.add(val);
            
            if(val < min){
                smin = min;
                min = val;
            } else if(val < smin){
                smin = val;
            }
        }
        
        int d = smin - min;
        for(int i = 1; i <= n; i++){
            if(set.contains(min) == false){
                return false;
            } else {
                min += d;
            }
        }
        
        return true;
    }

    ///////////Rabbits in Forest
    public static int numRabbits(int[] answers) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int val: answers){
            map.put(val, map.getOrDefault(val, 0) + 1);
        }
        
        int res = 0;
        
        for(int key: map.keySet()){
            int gs = key + 1;
            int count = map.get(key);
            
            int numGroups = (count + gs - 1) / gs;
            int rabbits = numGroups * gs;
            res += rabbits;
        }
        
        return res;
    }

    ///////////Minimum Number of Refueling Stops
    public static int minRefuelStops(int target, int startFuel, int[][] stations) {
        int range = startFuel;
        int stops = 0;
        int idx = 0;
        
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        while(range < target){
            while(idx < stations.length && stations[idx][0] <= range){
                pq.add(stations[idx][1]);
                idx++;
            }
            
            if(range >= target){
                return stops;
            } else if(pq.isEmpty()){
                return -1;
            } else {
                int petrol = pq.remove();
                range += petrol;
                stops++;
            }
        }
        
        return stops;
    }

    ///////////Tricky Sorting Cost
    static int sortingCost(int N, int arr[]){
        HashMap<Integer, Integer> map = new HashMap<>();
        int max = 0;
        
        for(int val: arr){
            if(map.containsKey(val - 1) == false){
                map.put(val, 1);
            } else {
                map.put(val, map.get(val - 1) + 1);
            }
            
            max = Math.max(max, map.get(val));
        }
        
        return N - max;
    }

    ///////////Array of Doubled Pairs
    public static boolean canReorderDoubled(int[] arr) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for(int val: arr){
            map.put(val, map.getOrDefault(val, 0) + 1);
        }
        
        for(int key: map.keySet()){
            if(map.get(key) == 0){
                continue;
            }
            
            int reqd = 0;
            
            if(key < 0){
                if(key % 2 != 0){
                    return false;
                } else {
                    reqd = key / 2;
                }
            } else {
                reqd = 2 * key;
            }
            
            if(map.getOrDefault(reqd, 0) < map.get(key)){
                return false;
            } else {
                map.put(reqd, map.get(reqd) - map.get(key));
            }
        }
        
        return true;
    }

    //-------------------------------11_OCT_2022------------------------------------------------------------------------------------
    ///////////Longest Consecutive Sequence
    public static int longestConsecutive(int[] nums) {
        HashMap<Integer, Boolean> map = new HashMap<>();
        for(int val: nums){
            map.put(val, true);
        }
        
        for(int val: nums){
            if(map.containsKey(val - 1)){
                map.put(val, false);
            }
        }
        
        int res = 0;
        
        for(int val: nums){ //this loops is on, will run for true values only
            if(map.get(val) == true){
                int len = 1;
                while(map.containsKey(val + len)){
                    len++;
                }
                
                if(len > res){
                    res = len;
                }
            }
        }
        
        return res;
    }
    
    ///////////Subarray Sum Equals K
    public static int subarraySum(int[] nums, int k) {
        int res = 0;

        HashMap<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        map.put(sum,1);

        for(int val : nums){
            sum += val;
            if(map.containsKey(sum-k)){
                res += map.get(sum-k);
            }

            map.put(sum, map.getOrDefault(sum,0)+1); //update later because this should not mix with old result
        }
        return res;
    }

    ///////////Count all sub-arrays having sum divisible by k
    public static int subarraysDivByK(int[] nums, int k) {
        int res = 0;
        
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        map.put(sum, 1);
        
        for(int val: nums){
            sum += val;
            int rem = sum % k;
            if(rem < 0){
                rem += k;
            }
            
            res += map.getOrDefault(rem, 0);
            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }
       
        
        return res;
    }

    ///////////Count subarrays with equal number of 1’s and 0’s
    static int countSubarrWithEqualZeroAndOne(int arr[], int n){
        int ans = 0;
        
        int sum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        
        for(int val: arr){
            sum += (val == 0? -1: 1);
            ans += map.getOrDefault(sum,0);
            map.put(sum, map.getOrDefault(sum,0) + 1);
        }
        
        return ans;
    }

    ///////////Equal 0, 1 and 2
    static long getSubstringWithEqual012(String str) { 
        long ans = 0;
        int c0 = 0;
        int c1 = 0;
        int c2 = 0;

        HashMap<String, Integer> map = new HashMap<>();
        String key = (c1 - c0) + "#" + (c2 - c1); //String key = "0#0";
        map.put(key, 1);
        
        for(char ch : str.toCharArray()){
            if(ch == '0'){
                c0++;    
            } else if(ch == '1'){
                c1++;
            } else {
                c2++;
            }
            
            key = (c1 - c0) + "#" + (c2 - c1);
            ans += map.getOrDefault(key,0);
            map.put(key, map.getOrDefault(key,0) + 1);
        }
        
        return ans;
    }


    ///////////Count pairs in array whose sum is divisible by K
    public static long countKdivPairs(int arr[], int n, int k){
        
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int val: arr){
            int rem = val % k;
            if(rem < 0){  //for negative numbers
                rem += k;
            }
            
            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }
        
        long res = 0;
        
        int left = 1;
        int right = k - 1;
        while(left < right){  
            int pairs = map.getOrDefault(left, 0) * map.getOrDefault(right, 0); 
            res += pairs;
            left++;
            right--;
        }

        int f = map.getOrDefault(0, 0);  //pairs of 0
        res += (f * (f - 1) / 2);  //nc2 = (n * (n-1) / 2)
        
        if(k % 2 == 0){
            f = map.getOrDefault(k/2, 0); //pairs of k/2
            res += (f * (f - 1) / 2);  //nc2 = (n * (n-1) / 2)
        }
        
        return res;
    }

    //-------------------------------13_OCT_2022------------------------------------------------------------------------------------
    ///////////Max Consecutive Ones
    public static int findMaxConsecutiveOnes(int[] nums) {
        int res = 0;
        
        int len = 0;
        for(int val: nums){
            if(val == 1){
                len++;
            } else {
                res = Math.max(res, len);
                len = 0;
            }
        }
        
        res = Math.max(res, len); //If seq ends with 1 then max will not be updated  
        return res;
    }

    ///////////String Modification
    static class Pair implements Comparable<Pair>{
        char ch;
        int freq;

        Pair(char ch, int freq){
            this.ch = ch;
            this.freq = freq;
        }

        public int compareTo(Pair o){
            return this.freq - o.freq;
        }
    }

    public static String rearrangeString(String str){
        HashMap<Character,Integer> map = new HashMap<>();

        for(char ch : str.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0) + 1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(Collections.reverseOrder());  //so max elements come first. other way to write pq in decreasing order is -> PriorityQueue<Pair> pq = new PriorityQueue<>(); and in Pair class inside compareTo function write return o.freq - this.freq;

        for(char ch : map.keySet()){
            pq.add(new Pair(ch,map.get(ch)));
        }

        StringBuilder sb = new StringBuilder();

        Pair prev = null;
        while(pq.size() > 0){
            Pair rem = pq.remove();
            sb.append(rem.ch);
            rem.freq--;

            if(prev != null && prev.freq > 0){
                pq.add(prev);
            }

            prev = rem;
        }

        return sb.toString();
    }

    ///////////Grid Illumination

    ///////////Pairs of Non Coinciding Points
    static int numOfPairs(int[] X, int[] Y, int N) {
        // code here
        int res = 0;
        
        int xres = 0;
        HashMap<Integer, Integer> xmap = new HashMap<>();
        for(int i = 0; i < N; i++){
            int x = X[i];
            xmap.put(x, xmap.getOrDefault(x, 0) + 1);
        }
        
        for(int x: xmap.keySet()){
            int freq = xmap.get(x);
            xres += (freq * (freq - 1)) / 2;    
        }
        
        int yres = 0;
        HashMap<Integer, Integer> ymap = new HashMap<>();
        for(int i = 0; i < N; i++){
            int y = Y[i];
            ymap.put(y, ymap.getOrDefault(y, 0) + 1);
        }
        
        for(int y: ymap.keySet()){
            int freq = ymap.get(y);
            yres += (freq * (freq - 1)) / 2;    
        }
        
        int xyres = 0;
        HashMap<String, Integer> xymap = new HashMap<>();
        for(int i = 0; i < N; i++){
            int x = X[i];
            int y = Y[i];
            String key = x + "#" + y;
            xymap.put(key, xymap.getOrDefault(key, 0) + 1);
        }
        
        for(String key: xymap.keySet()){
            int freq = xymap.get(key);
            xyres += (freq * (freq - 1)) / 2;    
        }
        
        res = xres + yres - 2*xyres;
        
        return res;
    }

    ///////////Length of the largest subarray with contiguous elements | Set 1
    // Returns length of the longest contiguous subarray
    static int findLength(int arr[], int n){
        int max_len = 1;  // Initialize result
        for (int i = 0; i < n - 1; i++)
        {
            // Initialize min and max for all subarrays starting with i
            int mn = arr[i], mx = arr[i];
 
            // Consider all subarrays starting with i and ending with j
            for (int j = i + 1; j < n; j++)
            {
                // Update min and max in this subarray if needed
                mn = Math.min(mn, arr[j]);
                mx = Math.max(mx, arr[j]);
 
                // If current subarray has all contiguous elements
                if ((mx - mn) == j - i)
                    max_len = Math.max(max_len, mx - mn + 1);
            }
        }
        return max_len;  // Return result
    }

    ///////////Length of the largest subarray with contiguous elements | Set 2
    // This function prints all distinct elements
    static int findLength2(int arr[]){
        int n = arr.length;
        int max_len = 1; // Initialize result
 
        // One by one fix the starting points
        for (int i=0; i<n-1; i++)
        {
            // Create an empty hash set and add i'th element
            // to it.
            HashSet<Integer> set = new HashSet<>();
            set.add(arr[i]);
 
            // Initialize max and min in current subarray
            int mn = arr[i], mx = arr[i];
 
            // One by one fix ending points
            for (int j=i+1; j<n; j++)
            {
                // If current element is already in hash set, then
                // this subarray cannot contain contiguous elements
                if (set.contains(arr[j]))
                    break;
 
                // Else add current element to hash set and update
                // min, max if required.
                set.add(arr[j]);
                mn = Math.min(mn, arr[j]);
                mx = Math.max(mx, arr[j]);
 
                // We have already checked for duplicates, now check
                // for other property and update max_len if needed
                if (mx-mn == j-i)
                    max_len = Math.max(max_len, mx-mn+1);
            }
        }
        return max_len; // Return result
    }

    //-------------------------------15_OCT_2022------------------------------------------------------------------------------------
    ///////////Random Pick with Blacklist

    ///////////Insert Delete GetRandom O(1)

    ///////////Insert Delete GetRandom O(1) - Duplicates allowed

    ///////////Check if any anagram of a string is palindrome or not
    static int isPossible (String S){
        int[] map = new int[26];
        for(char ch: S.toCharArray()){
            map[ch - 'a']++;
        }
        
        int count = 0;
        for(int val: map){
            if(val % 2 == 1){
                count++;
            }
        }
        
        if(count == 0 || count == 1){  //count <= 1
            return 1;
        } else {
            return 0;
        }
    }

    ///////////Group Anagrams
    public static List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        for(String str: strs){
            int[] fmap = new int[26];
            for(char ch: str.toCharArray()){
                fmap[ch - 'a']++;
            }
            
            StringBuilder sb = new StringBuilder();
            for(int val: fmap){
                sb.append(val);
                sb.append('-');
            }
            
            String key = sb.toString();
            if(map.containsKey(key) == false){
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(str);
        }
        
        List<List<String>> res = new ArrayList<>();
        for(ArrayList<String> list: map.values()){
            res.add(list);
        }
        return res;
    }

    //-------------------------------18_OCT_2022------------------------------------------------------------------------------------
    ///////////Minimum Window Substring
    
    ///////////Find All Anagrams in a String
    public static List<Integer> findAnagrams(String s, String p) {
        if(s.length() < p.length()){
            return new ArrayList<>();
        }
                
        HashMap<Character, Integer> pmap = new HashMap<>();
        for(char ch: p.toCharArray()){
            pmap.put(ch, pmap.getOrDefault(ch, 0) + 1);
        }
        
        List<Integer> res = new ArrayList<>();
        HashMap<Character, Integer> smap = new HashMap<>();
        int count = 0;
        for(int i = 0; i < s.length(); i++){
            char cha = s.charAt(i);
            smap.put(cha, smap.getOrDefault(cha, 0) + 1);
            if(smap.getOrDefault(cha, 0) <= pmap.getOrDefault(cha, 0)){
                count++;
            }
            
            if(i >= p.length()){
                char chr = s.charAt(i - p.length());
                smap.put(chr, smap.get(chr) - 1);
                if(smap.getOrDefault(chr, 0) < pmap.getOrDefault(chr, 0)){
                    count--;
                }
            }
            
            if(count == p.length()){
                res.add(i - p.length() + 1);
            }
        }
        
        return res;
    }

    ///////////Longest Substring Without Repeating Characters - using HashSet
    public static int lengthOfLongestSubstring(String s) {
        int res = 0;
        
        HashSet<Character> set = new HashSet<>();
        int j = -1;
        for(int i = 0; i < s.length(); i++){
            char cha = s.charAt(i);
            if(set.contains(cha) == true){
                while(j < i){
                    j++;
                    char chr = s.charAt(j);
                    set.remove(chr);
                    if(chr == cha){
                        break;
                    }
                }
            }
            
            set.add(cha);
            res = Math.max(res, set.size());
        }
        
        return res;
    }

    ///////////Longest Substring Without Repeating Characters - using Array
    public static int lengthOfLongestSubstring2(String s) {
        int res = 0;
        
        boolean[] dupli = new boolean[256]; //s consists of English letters, digits, symbols and spaces. (store on ascii)
        int j = -1;
        for(int i = 0; i < s.length(); i++){
            char chi = s.charAt(i);
            if(dupli[chi] == true){
                while(j < i){   //why j < i, 
                    j++;
                    char chj = s.charAt(j);
                    dupli[chj] = false;
                    
                    if(chj == chi){
                        break;
                    }
                }
            }
            
            dupli[chi] = true;
            int len = i - j;
            res = Math.max(res, len);
        }
        
        return res;
    }

    ///////////Check if two strings are k-anagrams or not
    static boolean areKAnagrams(String s1, String s2, int k) {
        // code here
        if(s1.length() != s2.length()){
            return false;
        }
        
        int[] map = new int[26];
        for(int i = 0; i < s1.length(); i++){
            char ch1 = s1.charAt(i);
            char ch2 = s2.charAt(i);
            map[ch1 - 'a']++;
            map[ch2 - 'a']--;
        }
        
        int count = 0;
        for(int val: map){
            if(val >= 0){
                count += val;
            }
        }
        
        return count <= k;
    }

    ///////////Smallest subarray with all occurrences of a most frequent element
    static ArrayList<Integer> smallestSubsegment(int a[], int n){
        int si = -1;
        int li = -1;
        
        int len = 0;
        int mfreq = 0;
        
        HashMap<Integer, Integer> map = new HashMap<>();
        HashMap<Integer, Integer> fi = new HashMap<>();
        
        for(int i = 0; i < a.length; i++){
            if(map.containsKey(a[i]) == false){
                map.put(a[i], 1);
                fi.put(a[i], i);
            } else {
                map.put(a[i], map.get(a[i]) + 1);
            }
            
            if(map.get(a[i]) > mfreq){
                mfreq = map.get(a[i]);
                len = i - fi.get(a[i]) + 1;
                si = fi.get(a[i]);
                li = i;
            } else if(map.get(a[i]) == mfreq && i - fi.get(a[i]) + 1 < len){
                len = i - fi.get(a[i]) + 1;
                si = fi.get(a[i]);
                li = i;
            }
        }
        
        ArrayList<Integer> res = new ArrayList<>();
        for(int i = si; i <= li; i++){
            res.add(a[i]);
        }
        
        return res;
    }

    //-------------------------------20_OCT_2022------------------------------------------------------------------------------------
    ///////////Brick Wall
    public static int leastBricks(List<List<Integer>> wall) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int mfreq = 0;
        
        for(List<Integer> row: wall){
            int sum = 0;
            for(int i = 0; i < row.size() - 1; i++){
                int brick = row.get(i);
                sum += brick;
                map.put(sum, map.getOrDefault(sum, 0) + 1);
                mfreq = Math.max(mfreq, map.get(sum));
            }
        }
        
        return wall.size() - mfreq;
    }

    ///////////Isomorphic Strings
    public static boolean isIsomorphic(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        
        HashMap<Character, Character> map = new HashMap<>();
        HashSet<Character> used = new HashSet<>();
        for(int i = 0; i < s.length(); i++){
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);
            
            if(map.containsKey(ch1) == false){
                if(used.contains(ch2) == false){
                    map.put(ch1, ch2);
                    used.add(ch2);
                } else {
                    return false;
                }
            } else {
                if(map.get(ch1) != ch2){
                    return false;
                }
            }
        }
        
        return true;
    }

    ///////////Count Number of Nice Subarrays
    public static int numberOfSubarrays(int[] nums, int k) {
        int res = 0;
        
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;
        map.put(0, 1);

        for(int num : nums){
            if(num % 2 == 1){
                count++;
            }
            
            map.put(count, map.getOrDefault(count, 0) + 1);
            res += map.getOrDefault(count - k, 0);
        }
        
        return res;
    }

    ///////////Subarrays with K Different Integers
    public static int subarraysWithKDistinct(int[] nums, int k) {
        return atMostK(nums, k) - atMostK(nums, k - 1);
    }
    
    static int atMostK(int[] nums, int k){
        int res = 0;
        
        HashMap<Integer, Integer> map = new HashMap<>();
        int j = -1;
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            
            // release
            while(j < i && map.size() > k){
                j++;
                if(map.get(nums[j]) == 1){
                    map.remove(nums[j]);
                }else{
                    map.put(nums[j], map.get(nums[j]) - 1);
                }
            }
            
            res += (i - j);
        }
        
        return res;
    }

    ///////////Find Median from Data Stream

    //-------------------------------22_OCT_2022------------------------------------------------------------------------------------
    ///////////Fruit Into Baskets
    public static int totalFruit(int[] fruits) {
        int res = 0;
        
        HashMap<Integer, Integer> map = new HashMap<>();
        int j = -1;
        for(int i = 0; i < fruits.length; i++){
            map.put(fruits[i], map.getOrDefault(fruits[i], 0) + 1);
            
            // release
            while(j < i && map.size() > 2){
                j++;
                map.put(fruits[j], map.get(fruits[j]) - 1);
                if(map.get(fruits[j]) == 0){
                    map.remove(fruits[j]);
                }
            }
            
            res = Math.max(res, i - j);
        }
        
        return res;
    }

    ///////////Replace the Substring for Balanced String
    public static int balancedString(String s) {
        int n = s.length();
        int r = n / 4;
        
        int[] map1 = new int[26];
        for(char ch: s.toCharArray()){
            map1[ch - 'A']++;
        }
        
        int reqd = 0;
        for(char ch: "QWER".toCharArray()){
            if(map1[ch - 'A'] > r){
                map1[ch - 'A'] -= r;
                reqd += map1[ch - 'A'];
            } else {
                map1[ch - 'A'] = 0;
            }
        }
        
        if(reqd == 0){
            return 0;
        }
        
        int res = 0;
        int count = 0;
        int[] map2 = new int[26];
        int j = -1;
        for(int i = 0; i < s.length(); i++){
            char cha = s.charAt(i);
            map2[cha - 'A']++;
            
            if(map2[cha - 'A'] <= map1[cha - 'A']){
                count++;
            }
            
            while(j < i && count == reqd){
                if(res == 0){
                    res = i - j;
                }else{
                    res = Math.min(res, i - j);
                }
                
                j++;
                char chr = s.charAt(j);
                map2[chr - 'A']--;
                if(map2[chr - 'A'] < map1[chr - 'A']){
                    count--;
                }
            }
        }
        
        return res;
    }

    ///////////Minimum Size Subarray Sum
    public static int minSubArrayLen(int target, int[] nums) {
        int res = 0;
        int sum = 0;
        int j = -1;
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];
            
            while(sum >= target){  //while(j < i && sum >= target){ 
                if(res == 0){
                    res = i - j;
                }else{
                    res = Math.min(res, i - j);
                }
                
                j++;
                sum -= nums[j];
            }
        }
        
        
        return res;
    }

    ///////////Island Perimeter
    public static int islandPerimeter(int[][] grid) {
        int islands = 0, neighbours = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 1) {
                    islands++; // count islands
                    if (i < grid.length - 1 && grid[i + 1][j] == 1) neighbours++; 
                    if (j < grid[i].length - 1 && grid[i][j + 1] == 1) neighbours++; 
                }
            }
        }

        return islands * 4 - neighbours * 2;
    }

    ///////////A Simple Fraction
    public static String  fractionToDecimal(int num, int den){
        int quo = num / den;
        int rem = num % den;

        if(rem == 0){
            return quo + "";
        }

        String ans = quo + ".";
        String frac = "";

        HashMap<Integer, Integer> map = new HashMap<>();
        while(rem != 0 && map.containsKey(rem) == false){
            map.put(rem, frac.length());

            num = rem * 10;
            quo = num / den;
            rem = num % den;

            frac += quo;
        }

        if(rem == 0){
            ans += frac;
        }else{
            int idx = map.get(rem);
            ans += frac.substring(0, idx) + "(" + frac.substring(idx) + ")";
        }
        return ans;
    }

    public static void main(String[] args){
        // System.out.println(hasGroupsSizeX(new int[]{1,2,3,4,4,3,2,1}));
        // System.out.println(checkIsAP(new int[]{0,12,4,8},4));
        // System.out.println(numRabbits(new int[]{1,1,2}));
        // System.out.println(minRefuelStops(100, 10, new int[][]{{10,60},{20,30},{30,30},{60,40}}));
        // System.out.println(sortingCost(8, new int[]{3,4,2,5,1,7,6,8}));
        // System.out.println(canReorderDoubled(new int[]{4,-2,2,-4}));+
        // System.out.println(longestConsecutive(new int[]{100,4,200,1,3,2})); 
        // System.out.println(subarraySum(new int[]{1,1,1},2));
        // System.out.println(subarraysDivByK(new int[]{4, 5, 0, -2, -3, 1},5));
        // System.out.println(countSubarrWithEqualZeroAndOne(new int[]{1, 0, 0, 1, 0, 1, 1},7));
        // System.out.println(getSubstringWithEqual012("0102010"));
        // System.out.println(countKdivPairs(new int[]{2, 2, 1, 7, 5, 3},6,4));
        // System.out.println(findMaxConsecutiveOnes(new int[]{1,1,0,1,1,1}));
        // System.out.println(rearrangeString("aaabc"));
        // System.out.println(numOfPairs(new int[]{1,2,1}, new int[]{2,3,3}, 3));
        // System.out.println("Length of the longest contiguous subarray is " + findLength(new int[]{1, 56, 58, 57, 90, 92, 94, 93, 91, 45}, 10));
        // System.out.println("Length of the longest contiguous subarray is " + findLength2(new int[]{10, 12, 12, 10, 10, 11, 10}));
        // System.out.println(isPossible("geeksogeeks"));
        // System.out.println(groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"}));
        // System.out.println(findAnagrams("cbaebabacd", "abc"));
        // System.out.println(lengthOfLongestSubstring("abcabcbb"));
        // System.out.println(lengthOfLongestSubstring2("abcabcbb"));
        // System.out.println(areKAnagrams("fodr", "gork", 2));
        // System.out.println(smallestSubsegment(new int[]{1, 2, 2, 3, 1}, 5));

        // List<List<Integer>> al = new ArrayList<>();
        // al.add(new ArrayList<Integer>(Arrays.asList(1)));
        // al.add(new ArrayList<Integer>(Arrays.asList(1)));
        // al.add(new ArrayList<Integer>(Arrays.asList(1)));
        // System.out.println(leastBricks(al));

        // System.out.println(isIsomorphic("egg", "add"));
        // System.out.println(numberOfSubarrays(new int[]{1,1,2,1,1}, 3));
        // System.out.println(subarraysWithKDistinct(new int[]{1,2,1,2,3}, 2));
        // System.out.println(totalFruit(new int[]{1,2,1}));
        // System.out.println(balancedString("QQQW"));
        // System.out.println(minSubArrayLen(7, new int[]{2,3,1,2,4,3}));
        // System.out.println(islandPerimeter(new int[][]{{1,0}}));
        System.out.println(fractionToDecimal(1, 3));

    }
}