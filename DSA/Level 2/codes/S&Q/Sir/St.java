import java.util.*;

class St{

    //---------------------------------------02_Sept_2022-----------------------------------------------------------------------------
    
    /////////////////Daily Temperatures
    public static int[] dailyTemperatures_ngerFromFront(int[] temp) {
        int[] ans = new int[temp.length];
        Stack<Integer> st = new Stack<>();
        st.push(0);
        
        for(int i = 1; i < temp.length; i++){
            while(st.size() > 0 && temp[st.peek()] < temp[i]){
                ans[st.peek()] = i - st.peek();
                st.pop();
            }
            
            st.push(i);
        }
        
        return ans;
    }

    public static int[] dailyTemperatures_ngerFromBack(int[] temp) {
        int[] ans = new int[temp.length];
        Stack<Integer> st = new Stack<>();
        st.push(temp.length - 1);
        
        for(int i = temp.length - 2; i >= 0; i--){
            while(st.size() > 0 && temp[st.peek()] <= temp[i]){
                st.pop();
            }
            
            if(st.size() > 0){
                ans[i] = st.peek() - i;
            }
            
            st.push(i);
        }
        
        return ans;
    }

    /////////////////Maximum Difference
    static int findMaxDiff(int a[], int n){	
    	int[] left = nextSmallerToLeft(a);
    	int[] right = nextSmallerToRight(a);
    	
    	int max = 0;
    	for(int i = 0; i < a.length; i++){
    	    max = Math.max(max, Math.abs(left[i] - right[i]));
    	}
    	return max;
    }
    
    static int[] nextSmallerToRight(int[] arr){
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        st.push(0);
        
        for(int i = 1; i < arr.length; i++){
            while(st.size() > 0 &&  arr[st.peek()] > arr[i]){
                ans[st.peek()] = arr[i];
                st.pop();
            }
            
            st.push(i);
        }
        
        return ans;
    }
    
    static int[] nextSmallerToLeft(int[] arr){
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        st.push(arr.length - 1);
        
        for(int i = arr.length - 2; i >= 0; i--){
            while(st.size() > 0 && arr[st.peek()] > arr[i]){
                ans[st.peek()] = arr[i];
                st.pop();
            }
            
            st.push(i);
        }
        
        return ans;
    }

    /////////////////Largest Rectangle in Histogram
    public static int largestRectangleArea(int[] arr) {
        int[] left = nextSmallerToLeft2(arr);
    	int[] right = nextSmallerToRight2(arr);
    	
    	int max = 0;
    	for(int i = 0; i < arr.length; i++){
    	    max = Math.max(max, arr[i] * (right[i] - left[i] - 1));
    	}
    	return max;
    }

    static int[] nextSmallerToRight2(int[] arr){
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        st.push(0);
        
        Arrays.fill(ans, arr.length);
        for(int i = 1; i < arr.length; i++){
            while(st.size() > 0 &&  arr[st.peek()] > arr[i]){
                ans[st.peek()] = i;
                st.pop();
            }
            
            st.push(i);
        }
        
        return ans;
    }
    
    static int[] nextSmallerToLeft2(int[] arr){
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        st.push(arr.length - 1);
        
        Arrays.fill(ans, -1);
        for(int i = arr.length - 2; i >= 0; i--){
            while(st.size() > 0 && arr[st.peek()] > arr[i]){
                ans[st.peek()] = i;
                st.pop();
            }
            
            st.push(i);
        }
        
        return ans;
    }

    /////////////////Valid Parentheses
    public static boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == '(' || ch == '{' || ch == '['){
                st.push(ch);
            } else if (ch == ')') {
                if(st.size() == 0){
                    return false;
                } else if(st.peek() != '('){
                    return false;
                } else {
                    st.pop();
                }
            } else if (ch == '}'){
                if(st.size() == 0){
                    return false;
                } else if(st.peek() != '{'){
                    return false;
                } else {
                    st.pop();
                }
            } else if (ch == ']'){
                if(st.size() == 0){
                    return false;
                } else if(st.peek() != '['){
                    return false;
                } else {
                    st.pop();
                }
            }
        }

        return st.size() == 0;
    }

    ///////////////// Maximal Rectangle
    public static int maximalRectangle(char[][] matrix) {
        int[] ht = new int[matrix[0].length];
        
        for(int j = 0; j < matrix[0].length; j++){
            ht[j] = matrix[0][j] == '0'? 0: 1;
        }
        
        int res = largestRectangleArea(ht);
        for(int i = 1; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                ht[j] = matrix[i][j] == '0'? 0: ht[j] + 1;
            }
            
            int res2 = largestRectangleArea(ht);
            res = Math.max(res, res2);
        }
        
        return res;
    }
    
    //---------------------------------------03_Sept_2022-----------------------------------------------------------------------------
    ///////////////// Minimum Add to Make Parentheses Valid
    public static int minAddToMakeValid(String s) {
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == '('){
                st.push(ch);
            } else if(st.size() == 0){
                st.push(ch);
            } else if(st.peek() == ')'){
                st.push(ch);
            } else {
                st.pop();
            }
        }
        
        return st.size();
    }

    ///////////////// Count the Reversals
    static int countRev (String s){
        if(s.length() % 2 == 1){
            return -1;
        }
        
        // Minimum Add to Make Parentheses Valid code      
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == '{'){
                st.push(ch);
            } else if(st.size() > 0){
                if(st.peek() == '{'){
                    st.pop();
                } else {
                    st.push(ch);
                }
            } else {
                st.push(ch);
            }
        }
        
        int open = 0;
        int close = 0;
        while(st.size() > 0){
            if(st.peek() == '{'){
                open++;
            } else {
                close++;
            }
            st.pop();
        }
        
        return (open + 1) / 2 + (close + 1) / 2;
    }

    ///////////////// Redundant Braces
    public static int braces(String s) {
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if("(+-*/".indexOf(ch) != -1){  //if ch is any one of (+-*/ then push ch in stack
                st.push(ch);
            } else if(ch == ')') {
               if(st.peek() == '('){
                   return 1;
               } else {
                   while(st.peek() != '('){
                       st.pop();
                   }
                   st.pop();
               }
            }
        }
        
        return 0;
    }

    ///////////////// Asteroid Collision
    public static int[] asteroidCollision(int[] arr) {
        Stack<Integer> st = new Stack<>();
        
        for(int i = 0; i < arr.length; i++){
            if(st.size() == 0 || arr[i] > 0 || st.peek() < 0){
                st.push(arr[i]);
            } else {  //arr[i] = -ve  && st.peek() = +ve (collison case)
                while(st.size() > 0 && st.peek() > 0 && Math.abs(arr[i]) > st.peek()){
                    st.pop();
                }
                
                if(st.size() == 0 || st.peek() < 0){
                    st.push(arr[i]);
                } else if(Math.abs(arr[i]) == st.peek()){
                    st.pop();
                } else { //Math.abs(arr[i]) < st.peek()
                    // do nothing
                }
            }
        }
        
        int[] ans = new int[st.size()];
        int idx = ans.length - 1;
        while(st.size() > 0){
            ans[idx] = st.pop();
            idx--;
        }
        
        return ans;
    }
    
    ///////////////// IPL 2021 - Final
    static int findMaxLen(String s) {
        int res = 0;
        
        Stack<Integer> st = new Stack<>();
        st.push(-1);
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == '('){
                st.push(i);
            } else {
                st.pop();
                
                if(st.size() > 0){
                    int len = i - st.peek();
                    res = Math.max(res, len);
                } else {
                    st.push(i);
                }
            }
        }
        
        return res;
    }

    //---------------------------------------05_Sept_2022-----------------------------------------------------------------------------
    /////////////////Backspace String Compare
    public static boolean backspaceCompare(String s, String t) {
        String res1 = process(s);
        String res2 = process(t);
        return res1.equals(res2);
    }
    
    public static String process(String s){
        Stack<Character> st = new Stack<>();
        for(char ch: s.toCharArray()){
            if(ch != '#'){
                st.push(ch);
            } else if(st.size() > 0){
                st.pop();
            } else {
                // nothing
            }
        }
        
        StringBuilder sb = new StringBuilder();
        while(st.size() > 0){
            char ch = st.pop();
            sb.append(ch);
        }
        
        return sb.toString();
    }

    /////////////////Reverse First K elements of Queue
    public static Queue<Integer> modifyQueue(Queue<Integer> q, int k) {
        int sz = q.size();
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < k; i++){
            st.push(q.remove());
        }
        
        while(st.size() > 0){
            q.add(st.pop());
        }
        
        for(int i = 0; i  < sz - k; i++){
            q.add(q.remove());
        }
        
        return q;
    }

    /////////////////Min Stack1 (sc = 0(n)) 

    /////////////////Min Stack2 (sc = 0(1)) 

    //---------------------------------------06_Sept_2022-----------------------------------------------------------------------------
    ///////////////// Remove Duplicate Letters
    public static String removeDuplicateLetters(String s) {
        char[] arr = s.toCharArray();
        int[] rem = new int[26];
        for(char ch: arr){
            rem[ch - 'a']++;
        }
        
        boolean[] ais = new boolean[26];
        Stack<Character> st = new Stack<>();
        for(char ch: arr){
            rem[ch - 'a']--;
            
            if(ais[ch - 'a'] == false){
                while(st.size() > 0 && rem[st.peek() - 'a'] > 0 && ch < st.peek()){
                    ais[st.peek() - 'a'] = false;
                    st.pop();
                }
                
                st.push(ch);
                ais[ch - 'a'] = true;
            }
        }
        
        StringBuilder sb = new StringBuilder();
        while(st.size() > 0){
            sb.append(st.peek());
            st.pop();
        }
        
        return sb.reverse().toString();
    }

    ///////////////// Remove K Digits
    public static String removeKdigits(String num, int k) {
        if(k == num.length()){ //not needed, code will work without this
            return "0";
        }
        
        Stack<Character> st = new Stack<>();
        st.push(num.charAt(0));
        for(int i = 1; i < num.length(); i++){
            char ch = num.charAt(i);
            while(st.size() > 0 && k > 0 && ch < st.peek()){
                st.pop();
                k--;
            }
            
            st.push(ch);
        }
        
        while(k > 0){
            st.pop();
            k--;
        }
        
        StringBuilder sb = new StringBuilder();
        while(st.size() > 0){
            sb.append(st.peek());
            st.pop();
        }
        
        for(int i = sb.length() - 1; i >= 0; i--){
            if(sb.charAt(i) == '0'){
                sb.deleteCharAt(i);
            } else {
                break;
            }
        }
        
        String res = sb.reverse().toString();
        return res.length() == 0? "0": res;
    }

    //---------------------------------------07_Sept_2022-----------------------------------------------------------------------------
    /////////////////Validate Stack Sequences
    public static boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer> st = new Stack<>();
        int i = 0;
        int j = 0;
        
        while(i < pushed.length){
            st.push(pushed[i]);
            i++;
            
            while(st.size() > 0 && j < popped.length && st.peek() == popped[j]){
                st.pop();
                j++;
            }
        }
        
        return j == popped.length;
    }

    /////////////////Maximum Frequency Stack

    /////////////////Generate Binary Numbers
    static ArrayList<String> generate(int N){
        ArrayList<String> res = new ArrayList<>();
        LinkedList<String> queue = new LinkedList<>();
        queue.add("1");
        int i = 1;

        while(i <= N){
            String rem = queue.removeFirst();
            res.add(rem);

            queue.add(rem + "0");
            queue.add(rem + "1");

            i++;
        }

        return res;
    }

    //---------------------------------------20_Sept_2022-----------------------------------------------------------------------------
    /////////////////K Stacks or N Stacks



    public static void main(String[] args){
        // System.out.println(Arrays.toString(dailyTemperatures_ngerFromFront(new int[]{73,74,75,71,69,72,76,73})));
        // System.out.println(Arrays.toString(dailyTemperatures_ngerFromBack(new int[]{73,74,75,71,69,72,76,73})));
        // System.out.println(findMaxDiff(new int[]{2, 1, 8},3));
        // System.out.println(largestRectangleArea(new int[]{2,1,5,6,2,3}));
        // System.out.println(isValid("()[]{}"));
        // System.out.println(maximalRectangle(new char[][]{{'0'}}));
        // System.out.println(minAddToMakeValid("((("));
        // System.out.println(countRev("}{{}}{{{"));
        // System.out.println(braces("((a+b))"));
        // System.out.println(Arrays.toString(asteroidCollision(new int[]{5,10,-5})));
        // System.out.println(findMaxLen( "()(())("));
        // System.out.println(backspaceCompare("ab#c","ad#c"));

        // Queue<Integer> qu = new LinkedList<>();
        // qu.add(1);
        // qu.add(2);
        // qu.add(3);
        // qu.add(4);
        // qu.add(5);
        // System.out.println(modifyQueue(qu,3));

        // System.out.println(removeDuplicateLetters("cbacdcbc"));
        // System.out.println(removeKdigits("1432219",3));
        // System.out.println(validateStackSequences(new int[]{1,2,3,4,5}, new int[]{4,5,3,2,1}));        
        // System.out.println(generate(3));        

    }
}