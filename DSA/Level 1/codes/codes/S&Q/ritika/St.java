import java.util.*;

public class St{

    //////////////
    public static void demo(){
        Stack<Integer> st = new Stack<>();

        st.push(10);
        System.out.println(st.peek());

        st.push(20);
        System.out.println(st.peek());

        st.push(30);
        System.out.println(st.peek());

        while(st.size() > 0){
            System.out.println(st.peek());
            st.pop();
        }
    }


    //////////////  
    public static boolean isDuplicate(String s){
        Stack<Character> st = new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(ch == '('){
                st.push(ch);
            }else if(ch == ')'){
                if(st.peek() == '('){
                    return true;
                }else{
                    while(st.size() > 0 && st.peek() != '('){
                        st.pop();
                    }
                    st.pop();
                }
            }else{
                st.push(ch); //numbers and operators
            }
        }
        return false;
    }

    //////////////
    public static boolean balancedBrackets(String str){
        Stack<Character> st = new Stack<>();

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);

            if(ch == '(' || ch == '[' || ch == '{'){
                st.push(ch);
            }else if(ch == ')'){
                if(st.size() > 0 && st.peek() == '('){
                    st.pop();
                }else{
                    return false;         // either closing brackets more(stack is empty) or brackets mismatch(st.peek() != '(')
                }
            }else if(ch == ']'){
                if(st.size() > 0 && st.peek() == '['){
                    st.pop();
                }else{
                    return false;
                }
            }else if(ch == '}'){
                if(st.size() > 0 && st.peek() == '{'){
                    st.pop();
                }else{
                    return false;   
                }
            }
        }

        if(st.size() > 0){
            return false; //opening brackets more
        }else{
            return true;
        }
    }

    //////////////NEXT GREATER ELEMENT ON LEFT AND RIGHT (FROM FRONT AND BACK). ALL 4 APPROACHES

    public static int[] ngeR_From_Back(int[] arr){ //putting values in stack
        Stack<Integer> st = new Stack<>();

        int[] nge = new int[arr.length];
        nge[arr.length-1] = -1;
        st.push(arr[arr.length-1]);

        for(int i = arr.length-2;i>=0;i--){
            while(st.size() > 0 && st.peek() <= arr[i]){
                st.pop();
            }

            if(st.size() == 0){
                nge[i] = -1;
            }else{
                nge[i] = st.peek();
            }

            st.push(arr[i]);
        }
        return nge;
    }

    public static int[] ngeR_From_Front(int[] arr){ //putting indexes in stack
        Stack<Integer> st = new Stack<>();
        int[] nge = new int[arr.length];
        st.push(0);

        for(int i=1;i<arr.length;i++){
            while(st.size() > 0 && arr[st.peek()] <= arr[i]){
                nge[st.peek()] = arr[i];
                st.pop();
            }
            st.push(i);
        }

        while(st.size() > 0){
            nge[st.peek()] = -1;
            st.pop();
        }

        return nge;
    }

    public static int[] ngeL_From_Back(int[] arr){ //putting indexes in stack
        Stack<Integer> st = new Stack<>();
        int[] nge = new int[arr.length];
        
        st.push(arr.length-1);

        for(int i=arr.length-2;i>=0;i--){
            while(st.size() > 0 && arr[st.peek()] < arr[i]){
                nge[st.peek()] = arr[i];
                st.pop();
            }
            st.push(i);
        }

        while(st.size() > 0){
            nge[st.peek()] = -1;
            st.pop();
        }

        return nge;
    }

    public static int[] ngeL_From_Front(int[] arr){  //putting values in stack
        Stack<Integer> st = new Stack<>();
        int[] nge = new int[arr.length];
        nge[0] = -1;
        st.push(arr[0]);

        for(int i=1;i<arr.length;i++){
            
            while(st.size() > 0 && st.peek() < arr[i]){
                st.pop();
            }

            if(st.size() == 0){ 
                nge[i] = -1;
            }else{
                nge[i] = st.peek();
            }

            st.push(arr[i]);
        }

        return nge;
    }

    //////////////
    public static int[] stockSpan_ngeL_Back(int[] arr){
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        st.push(arr.length-1);

        for(int i = arr.length-2 ; i >= 0 ; i--){
            while(st.size() > 0 && arr[st.peek()] < arr[i]){
            ans[st.peek()] = st.peek() - i;
            st.pop();
            }

            st.push(i);
        }

        while(st.size() > 0){
            ans[st.peek()] = st.peek() + 1;
            st.pop();
        }

        return ans;
    }

    //////////////
    public static void lah(int[] arr){
        int[] lb = new int[arr.length]; //nsel
        int[] rb = new int[arr.length]; //nser
        Stack<Integer> st = new Stack<>();

        //nsel_from back
        st.push(arr.length-1);

        for(int i=arr.length-2;i>=0;i--){
            while(st.size() > 0 && arr[st.peek()] > arr[i]){  // >= condition is right in nsel_from front but here it will give wrong result
                lb[st.peek()] = i;
                st.pop();
            }
            st.push(i);
        }

        while(st.size() > 0){
            lb[st.peek()] = -1;
            st.pop();
        }

        //nser_from front
        st.push(0);

        for(int i=1;i<arr.length;i++){
            while(st.size() > 0 && arr[st.peek()] > arr[i]){ // >= condition is right in nser_from back but here it will give wrong result
                rb[st.peek()] = i;
                st.pop();
            }
            st.push(i);
        }
        
        while(st.size() > 0){
            rb[st.peek()] = arr.length;
            st.pop();
    }

        //calculating width and max area
        int maxArea = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int width = rb[i] - lb[i] - 1;
            int area = width * arr[i];
            maxArea = Math.max(maxArea,area);
        }

        System.out.println(maxArea);
    }

    //////////////
    static class Pair implements Comparable<Pair>{
        int st;
        int et;

        Pair(int st, int et) {
            this.st = st;
            this.et = et;
        }

        public int compareTo(Pair o) {
            return this.st - o.st;
        }
    }

    public static void mergeOverlappingIntervals(int[][] arr) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        Stack<Pair> st = new Stack<>();

        for (int i = 0; i < arr.length; i++) {
            int[] a = arr[i];
            pq.add(new Pair(a[0], a[1]));
        }

        while(pq.size() > 0) {
            Pair rp = pq.remove();

            if(st.size() == 0) {
                st.push(rp);
            } else {
                Pair pp = st.peek();
                if(pp.et >= rp.st ) {
                    int et = pp.et > rp.et ? pp.et : rp.et;
                    Pair np = new Pair(pp.st, et);
                    st.pop();
                    st.push(np);
                } else {
                    st.push(rp);
                }
            }
        }

        Stack<Pair> rs = new Stack<>();  
        while(st.size() > 0){
            rs.push(st.pop());
        }

        while(rs.size() > 0){
            Pair p = rs.pop();
            System.out.println(p.st + " " + p.et); 
        }
    }

    public static void main(String[] args){
        // demo();

        // System.out.println(isDuplicate("((a+(b+C)))"));
        // System.out.println(balancedBrackets("(a+b)"));

        // System.out.println(Arrays.toString(new int[]{10,2,5,9,3,1,12,6,8,7}));
        // System.out.println(Arrays.toString(ngeR_From_Back(new int[]{10,2,5,9,3,1,12,6,8,7})));
        // System.out.println(Arrays.toString(ngeR_From_Front(new int[]{10,2,5,9,3,1,12,6,8,7})));
        // System.out.println(Arrays.toString(ngeL_From_Back(new int[]{10,2,5,9,3,1,12,6,8,7})));
        // System.out.println(Arrays.toString(ngeL_From_Front(new int[]{10,2,5,9,3,1,12,6,8,7})));

        // System.out.println(Arrays.toString(stockSpan_ngeL_Back(new int[]{10,2,5,9,3,1,12,6,8,7})));

        // lah(new int[]{2,4,5,4,6,3});

        mergeOverlappingIntervals(new int[][]{
                                        {22,28},
                                        {1,8},
                                        {25,27},
                                        {14,19},
                                        {27,30},
                                        {5,12}
                                });

    }
     
}