import java.util.*;

public class Hm_Heap{
    
    ///////////Check Arithmetic Progression - Method 1 
    static boolean checkIsAP(int arr[] ,int n){
        Arrays.sort(arr);
        int diff = arr[1] - arr[0];
        for(int i = 0; i < arr.length-1; i++){
            if(arr[i+1] - arr[i] != diff){
                return false;
            }
        }
        
        return true;
    }

    ///////////Check Arithmetic Progression - Method 2 -> Using HM
    static boolean checkIsAP2(int arr[] ,int n){
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int val: arr){
            map.put(val, map.getOrDefault(val, 0) + 1);
        }
        
        for(int val: map.keySet()){
            if(val < min1){
                min2 = min1;
                min1 = val;
            }else if(val < min2){
                min2 = val;
            }
        }
        
        int diff = min2 - min1;
        int ans = min1;
        for(int i = 0; i < map.size(); i++){
            if(map.containsKey(ans)){
                
            }else{
                return false;
            }
            ans = ans + diff;
        }
        
        return true;    
    }


    ///////////Rabbits in Forest
    public static int numRabbits(int[] answers) {
        HashMap<Integer,Integer> hmap = new HashMap<>();
        for(int val : answers){
            hmap.put(val,hmap.getOrDefault(val,0)+1);
        }

        int Ototal = 0;
        for(int key : hmap.keySet()){
            double groupSize = key + 1;
            double count = hmap.get(key);
            double numOfGrpInDouble = count / groupSize;   //If either numerator or denominator is in double then also answer will be in double
            // System.out.println(numOfGrpInDouble);
            int numOfGrp = (int)Math.ceil(numOfGrpInDouble);
           
            int totalInGrp = numOfGrp * (int)groupSize;
            Ototal += totalInGrp;
        }
        return Ototal;
    }

    ///////////Rabbits in Forest
    public static int numRabbits2(int[] answers) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int val: answers){
            map.put(val, map.getOrDefault(val, 0) + 1);
        }

        int totalRabbits = 0;
        for(int key: map.keySet()){
            int gs = key + 1;
            int count = map.get(key);
            int numOfGrp = (int) Math.ceil((count * 1.0) / gs);
            int numOfRabbits = numOfGrp * gs;
            totalRabbits += numOfRabbits;
        }

        return totalRabbits;
    }

    ///////////Tricky Sorting Cost
    static int sortingCost(int N, int arr[]){
        HashMap<Integer,Integer> hmap = new HashMap<>();
        
        int maxSeqLen = 0;
        for(int val : arr){
            if(hmap.containsKey(val-1)){
                hmap.put(val,hmap.get(val-1) + 1);
            }else{
                hmap.put(val,1);
            }
            
            maxSeqLen = Math.max(maxSeqLen,hmap.get(val));
        }
        
        return arr.length - maxSeqLen;
    }

    ///////////Array of Doubled Pairs
    public static boolean canReorderDoubled(int[] arr) {
        TreeMap<Integer, Integer> map = new TreeMap<>();

        for(int val : arr){
            map.put(val, map.getOrDefault(val, 0) + 1);
        }

        for(int key : map.keySet()){
            if(map.get(key) == 0){
                continue;
            }

            int reqd = 0;
            if(key < 0){
                if(key % 2 != 0){
                    return false;
                }else{
                    reqd = key / 2;
                }
            }else{
                reqd = 2 * key;
            }
        

            if(map.getOrDefault(reqd, 0) < map.get(key)){
                return false;
            }else{
                map.put(reqd, map.get(reqd) - map.get(key));
            }
        }

        return true;
    }


    ///////////Longest Consecutive Sequence
    public static int longestConsecutive(int[] nums) {
        HashMap<Integer,Boolean> fmap = new HashMap<>();

        for(int val : nums){
            fmap.put(val,true);
        }

        for(int val : nums){
            if(fmap.containsKey(val-1))
                fmap.put(val,false);
        }

        int olen = 0;
        for(int val : nums){
            int len = 0;
            if(fmap.get(val) == true){
                while(fmap.containsKey(val + len)){
                    len++;
                }
            }

            olen = Math.max(olen,len);
        }

        return olen;
    }

    ///////////Subarray Sum Equals K
    public static int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> hmap = new HashMap<>();
        hmap.put(0,1);

        int sum = 0;
        int noOfSa = 0;
        for(int val : nums){
            sum += val;
            if(hmap.containsKey(sum - k)){
                noOfSa += hmap.get(sum - k);
            }
            hmap.put(sum,hmap.getOrDefault(sum,0) + 1);
        }
        return noOfSa;
    }

    ///////////Sub-Array sum divisible by K
    public static int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        
        int sum = 0;
        int res = 0;
        for(int val : nums){
            sum += val;
            int rem = sum % k;
            if(rem < 0) rem += k;
            
            if(map.containsKey(rem)){
                res += map.get(rem);
            }
            
            map.put(rem,map.getOrDefault(rem,0)+1);
        }
        return res;
    }

    ///////////Count subarrays with equal number of 1’s and 0’s
    static int countSubarrWithEqualZeroAndOne(int arr[], int n){
      
        HashMap<Integer,Integer> hmap = new HashMap<>();
        int sum = 0;
        hmap.put(sum,1);
        int res = 0;
        
        for(int val : arr){
            
            if(val == 0){
                val = -1;
            }
            
            sum += val;  
            
            if(hmap.containsKey(sum)){
                res += hmap.get(sum);
            } 
            
            hmap.put(sum,hmap.getOrDefault(sum,0)+1);
        }
        
        return res;
    }

    ///////////Equal 0, 1 and 2
    static int getSubstringWithEqual012(String str) { 
        int c0 = 0;
        int c1 = 0;
        int c2 = 0;
        String key = (c1-c0) + "#" + (c2-c1);
        
        int res = 0;
        
        HashMap<String,Integer> hmap = new HashMap<>();
        hmap.put(key,1);
        
        for(char ch : str.toCharArray()){
            if(ch == '0'){
                c0++;
            }else if(ch == '1'){
                c1++;
            }else{
               c2++; 
            }
            
            key = (c1-c0) + "#" + (c2-c1);
            res += hmap.getOrDefault(key,0);
            hmap.put(key,hmap.getOrDefault(key,0)+1);
        }
        
        return res;
    }

    ///////////Count pairs in array whose sum is divisible by K
    public static long countKdivPairs(int arr[], int n, int k){
        HashMap<Integer, Integer> map = new HashMap<>();
        long ans = 0;
        
        for(int val : arr){
            int rem = val % k;
            
            if(rem < 0){
                rem = rem + k;
            }
            
            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }
        
        int left = 1;
        int right = k - 1;
        while(left < right){
            ans += map.getOrDefault(left, 0) * map.getOrDefault(right, 0);
            left++;
            right--;
        }
        
        int f = map.getOrDefault(0,0);
        ans += f * (f -1) / 2; //for 0
        
        if(k % 2 == 0){
            f = map.getOrDefault(k/2, 0);
            ans += f * (f -1) / 2; //for n/2
        }
        
        return ans;
    }


    ///////////Max Consecutive Ones
    public static int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int len = 0;
        for(int val : nums){
            if(val == 1){
                len++;
                max = Math.max(len,max);
            }else{
                len = 0;
            }
        }

        return max;
    }

    ///////////String Modification
    static class Arrange implements Comparable<Arrange>{
        char ch;
        int freq;
        
        Arrange(char ch, int freq){
            this.ch = ch;
            this.freq = freq;
        }
        
        public int compareTo(Arrange other){
            return other.freq - this.freq;
        }
    }
   
    public static String rearrangeString(String str){
        StringBuilder sb = new StringBuilder();
        HashMap<Character,Integer> hmap = new HashMap<>();
        
        for(char ch : str.toCharArray()){
            hmap.put(ch,hmap.getOrDefault(ch,0)+1);
        }
        
        PriorityQueue<Arrange> pq = new PriorityQueue<>();
        
        for(char ch : hmap.keySet()){
            pq.add(new Arrange(ch,hmap.get(ch)));
        }
        
        Arrange rem = pq.remove();
        sb.append(rem.ch);
        rem.freq--;
        while(pq.size() > 0){
            Arrange prev = pq.remove();
            sb.append(prev.ch);
            prev.freq--;
            
            if(rem.freq == 0){
                
            }else{
                pq.add(rem);
            }
            
            rem = prev;
        }
        
        return sb.toString();
    }

    ///////////Grid Illumination


    ///////////Pairs of Non Coinciding Points
    static int numOfPairs(int[] X, int[] Y, int N) {
        // code here
        HashMap<Integer, Integer> xmap = new HashMap<>();
        HashMap<Integer, Integer> ymap = new HashMap<>();
        HashMap<String, Integer> xymap = new HashMap<>();
        int res = 0;
        int xres = 0;
        int yres = 0;
        int xyres = 0;
        
        for(int i = 0; i < N; i++){
            int x = X[i];
            int y = Y[i];
            String key = x + "#" + y;
            
            xmap.put(x, xmap.getOrDefault(x,0) + 1);
            ymap.put(y, ymap.getOrDefault(y,0) + 1);
            xymap.put(key, xymap.getOrDefault(key ,0) + 1);
        }
        
        
        for(int key : xmap.keySet()){
            int freq = xmap.get(key);
            xres += (freq * ( freq - 1)) / 2;
        }
        
        for(int key : ymap.keySet()){
            int freq = ymap.get(key);
            yres += (freq * ( freq - 1)) / 2;
        }
        
        for(String key : xymap.keySet()){
            int freq = xymap.get(key);
            xyres += (freq * ( freq - 1)) / 2;
        }
        
        res = xres + yres - (2 * xyres);
        return res;   
    }

    ///////////Random Pick with Blacklist

    ///////////Insert Delete GetRandom O(1)

    ///////////Insert Delete GetRandom O(1) - Duplicates allowed

    ///////////Check if any anagram of a string is palindrome or not - using HM (TLE)
    static int isPossible (String S){
        HashMap<Character, Integer> map = new HashMap<>();
        int count = 0;
        for(char ch : S.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        
        for(char ch : map.keySet()){
            if(map.get(ch) % 2 != 0){
                count++;
                if(count > 1){
                    return 0;
                }
            }
        }
        
        return 1;
    }

    ///////////Check if any anagram of a string is palindrome or not - using Array 
    static int isPossible2 (String S){
        int[] arr = new int[26];
        int count = 0;
        
        for(char ch : S.toCharArray()){
            arr[ch-'a'] = arr[ch-'a'] + 1;
        }
        
        for(int val : arr){
            if(val % 2 != 0){
                count++;
            }
        }
        
        if(count > 1){
            return 0;
        }else{
            return 1;
        }
    }

    ///////////Group Anagrams
    public static List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for(String str : strs){
            int[] fmap = new int[26];
            StringBuilder key = new StringBuilder();

            for(char ch : str.toCharArray()){
                fmap[ch - 'a']++;
            }

            for(int val : fmap){
                key.append(val);
                key.append('-');
            }

            String skey = key.toString();

            if(map.containsKey(skey) == false){
                map.put(skey, new ArrayList<>());
            }

            map.get(skey).add(str);
        }

        List<List<String>> ans = new ArrayList<>();

        for(ArrayList<String> al : map.values()){
            ans.add(al);
        }

        return ans;

    }



    public static void main(String[] args){
        // System.out.println(checkIsAP(new int[]{0,12,4,8},4));
        // System.out.println(checkIsAP2(new int[]{0,12,4,8},4));
        // System.out.println(numRabbits(new int[]{1,1,2}));
        // System.out.println(numRabbits2(new int[]{1,1,2}));
        // System.out.println(sortingCost(8, new int[]{3,4,2,5,1,7,6,8}));
        // System.out.println(canReorderDoubled(new int[]{4,-2,2,-4}));
        // System.out.println(longestConsecutive(new int[]{100,4,200,1,3,2}));
        // System.out.println(subarraySum(new int[]{1,1,1},2));
        // System.out.println(subarraysDivByK(new int[]{4, 5, 0, -2, -3, 1},5));
        // System.out.println(countSubarrWithEqualZeroAndOne(new int[]{1, 0, 0, 1, 0, 1, 1},7));
        // System.out.println(getSubstringWithEqual012("0102010"));
        // System.out.println(countKdivPairs(new int[]{2, 2, 1, 7, 5, 3}, 6, 4));
        // System.out.println(findMaxConsecutiveOnes(new int[]{1,1,0,1,1,1}));
        // System.out.println(rearrangeString("aaabc"));
        // System.out.println(numOfPairs(new int[]{1,2,1}, new int[]{2,3,3}, 3));
        // System.out.println(isPossible("geeksogeeks"));
        // System.out.println(isPossible2("geeksogeeks"));
        // System.out.println(groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"}));

    }
}