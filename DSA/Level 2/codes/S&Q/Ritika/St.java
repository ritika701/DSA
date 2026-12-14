import java.util.*;

class St{
    public static int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[temperatures.length];

        for(int i = 0; i < temperatures.length; i++){
            while(st.size() > 0 && temperatures[st.peek()] < temperatures[i]){
                ans[st.peek()] = i - st.peek();
                st.pop();
            }
            st.push(i);
        }

        return ans;
    }

    static int findMaxDiff(int a[], int n){
    	Stack<Integer> st = new Stack<>();
    	int[] nsel = new int[a.length];
    	int[] nser = new int[a.length];
    	
    	//nsel
        for(int i = a.length-1; i >= 0; i--){
            while(st.size() > 0 && a[i] < a[st.peek()]){
                nsel[st.pop()] = a[i];
            }
            st.push(i);
        }
    	    
    	//nser
    	st = new Stack<>();
    	for(int i = 0; i < a.length; i++){
    	    while(st.size() > 0 && a[i] < a[st.peek()]){
    	        nser[st.pop()] = a[i];
    	    }
    	    st.push(i);
    	}
    	
    	
    	//find diff
    	int omax = 0;
    	
    	for(int i = 0; i < a.length; i++){
    	    int diff = Math.abs(nsel[i] - nser[i]);
    	    omax = Math.max(omax,diff);
    	}
    	
    	return omax;
	
    }

    public static int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
    	int[] nsel = new int[heights.length];
    	int[] nser = new int[heights.length];

        //nsel
        for(int i = heights.length-1; i >= 0; i--){
            while(st.size() > 0 && heights[i] < heights[st.peek()]){
                nsel[st.pop()] = i;
            }
            st.push(i);
        }

        while(st.size() > 0){
            nsel[st.pop()] = -1;
        }

        //nser
        for(int i = 0; i < heights.length; i++){
            while(st.size() > 0 && heights[i] < heights[st.peek()]){
                nser[st.pop()] = i;
            }
            st.push(i);
        }

        while(st.size() > 0){
            nser[st.pop()] = heights.length;
        }

        //find height, width , area , max area
        int max_area = 0;
        for(int i = 0; i < heights.length; i++){
            int width = nser[i] - nsel[i] - 1;
            int height = heights[i];
            int area = width * height;
            max_area = Math.max(area,max_area);
        }

        return max_area;
    }

    public static boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if(ch == '(' || ch == '[' || ch == '{'){
                st.push(ch);
            }else if(ch == ')'){
                if(st.size() == 0 || st.peek() != '('){
                    return false;
                }else{
                    st.pop();
                }
            }else if(ch == '}'){
                if(st.size() == 0 || st.peek() != '{'){
                    return false;
                }else{
                    st.pop();
                }
            }else{ //']'
                if(st.size() == 0 || st.peek() != '['){
                    return false;
                }else{
                    st.pop();
                }
            }
        }

        if(st.size() > 0){
            return false;
        }else{
            return true;
        }
    }

    public static int minAddToMakeValid(String s) {
        Stack<Character> st = new Stack<>();
        for(int i  = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if(ch == '('){
                st.push(ch);
            }else{
                if(st.size() > 0 && st.peek() == '('){
                    st.pop();
                }else{
                    st.push(ch);
                }
            }
        }

        return st.size();
    }

    public static boolean backspaceCompare(String s, String t) {
        Stack<Character> st = new Stack<>();

         for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if(st.size() > 0 && ch == '#'){
                st.pop();
            }else if(st.size() == 0 && ch == '#'){
                //do nothing
            }else{
                st.push(ch);
            }
        }

        StringBuilder sb = new StringBuilder();

        while(st.size() > 0){
            sb.append(st.pop());
        }

        for(int i = 0; i < t.length(); i++){
            char ch = t.charAt(i);

            if(st.size() > 0 && ch == '#'){
                st.pop();
            }else if(st.size() == 0 && ch == '#'){
                //do nothing
            }else{
                st.push(ch);
            }
        }

        StringBuilder sb2 = new StringBuilder();

        while(st.size() > 0){
            sb2.append(st.pop());
        }

        String s1 = sb.toString();
        String s2 = sb2.toString();

        // System.out.println(s1);
        // System.out.println(s2);
        

        return s1.equals(s2);
    }

    public static void main(String[] args){
        // System.out.println(Arrays.toString(dailyTemperatures(new int[]{73,74,75,71,69,72,76,73})));
        // System.out.println(findMaxDiff(new int[]{2, 1, 8},3));
        // System.out.println(largestRectangleArea(new int[]{2,1,5,6,2,3}));
        // System.out.println(isValid("()[]{}"));
        // System.out.println(minAddToMakeValid("((("));
        // System.out.println(backspaceCompare("ab#c","ad#c"));

    }
}