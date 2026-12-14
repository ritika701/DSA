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
    public static void isDuplicate(String str){
        Stack<Character> st = new Stack<>();

        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);

            if(ch == ')'){
                if(st.peek() == '('){
                    System.out.println(true);
                    return;
                } else {
                    while(st.size() > 0 && st.peek() != '('){
                        st.pop();
                    }
                    st.pop(); //for opening bracket
                }
            } else {
                st.push(ch); // opening bracket or some char(alphabets, operators)
            }
        }

        System.out.println(false);
    }

    //////////////
    public static void balancedBrackets(String str){
         Stack<Character> st = new Stack<>();

        for(char ch: str.toCharArray()){
            if(ch == '(' || ch == '{' || ch == '['){  
                st.push(ch);
            } else if(ch == ')'){
                if(st.size() == 0){
                    System.out.println(false);     //closing brackets is more
                    return;
                } else if(st.peek() != '('){      //brackets mismatch
                    System.out.println(false);
                    return;
                } else {
                    st.pop();
                }
            } else if(ch == '}'){
                if(st.size() == 0){
                    System.out.println(false);
                    return;
                } else if(st.peek() != '{'){
                    System.out.println(false);
                    return;
                } else {
                    st.pop();
                }
            } else if(ch == ']'){
                if(st.size() == 0){
                    System.out.println(false);
                    return;
                } else if(st.peek() != '['){
                    System.out.println(false);
                    return;
                } else {
                    st.pop();
                }
            }
        }

        if(st.size() > 0){
            System.out.println(false);  //more opening brackets
        } else {
            System.out.println(true);  //brackets are balanced
        }
    }

    //////////////////////////////////////////NGE AND NSE (MULTIPLE APPROACHES)

    ////////////////////////////NGE
    public static int[] ngeR_From_Front(int[] arr){  //USING INDEX
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        st.push(0);

        for(int i=1;i<arr.length;i++){
            while(st.size() > 0 && arr[i] >= arr[st.peek()]){
                //the element which will pop , will be the nge
                int pidx = st.pop();
                ans[pidx] = arr[i];
            }

            st.push(i);
        }

        while(st.size() > 0){
            int pidx = st.pop();
            ans[pidx] = -1;
        }

        return ans;
    }

    //////////////
    public static int[] ngeR_From_Back(int[] arr){ //USING VALUES
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        ans[arr.length - 1] = -1;
        st.push(arr[arr.length - 1]);

        for(int i = arr.length - 2; i >= 0; i--){   
            int val = arr[i];

            while(st.size() > 0 && st.peek() < val){
                // pop smaller elements    
                st.pop();
            }

            if(st.size() == 0){
                ans[i] = -1;
            } else {
                ans[i] = st.peek();
            }

            st.push(val);
        }

        return ans;
    }

    //////////////
    public static int[] ngeL_From_Front(int[] arr){  //USING VALUE
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        ans[0] = -1;
        st.push(arr[0]);

        for(int i = 1; i < arr.length; i++){
            while(st.size() > 0 && st.peek() < arr[i]){
                st.pop();
            }

            if(st.size() == 0){
                ans[i] = -1;
            }else{
                ans[i] = st.peek();
            }

            st.push(arr[i]);
        }
        
        return ans;
    }

    //////////////
    public static int[] ngeL_From_Back(int[] arr){  //USING INDEX
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        for(int i = arr.length-1; i >= 0; i--){
            while(st.size() > 0 && arr[st.peek()] < arr[i]){
                ans[st.peek()] = arr[i];
                st.pop(); 
            }
            st.push(i);
        }

        while(st.size() > 0){
            ans[st.peek()] = -1;
            st.pop();
        }
        return ans;
    }

    ////////////////////////////NSE
    public static int[] nseR_From_Front(int[] arr){  //USING INDEX
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        
        for(int i = 0; i < arr.length; i++){
            while(st.size() > 0 && arr[st.peek()] > arr[i]){
                ans[st.peek()] = arr[i];
                st.pop();
            }

            st.push(i);
        }

        while(st.size() > 0){
            ans[st.peek()] = -1;
            st.pop();
        }

        return ans;
    }

    //////////////
    public static int[] nseR_From_Back(int[] arr){ //USING VALUES
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        ans[arr.length-1] = -1;
        st.push(arr[arr.length-1]);

        for(int i = arr.length-2; i >= 0; i--){
            while(st.size() > 0 && st.peek() > arr[i]){
                st.pop();
            }

            if(st.size() == 0){
                ans[i] = -1;
            }else{
                ans[i] = st.peek();
            }

            st.push(arr[i]);
        }

        return ans;
    }

    

    //////////////
    public static int[] nseL_From_Front(int[] arr){  //USING VALUE
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        ans[0] = -1;
        st.push(arr[0]);

        for(int i = 1; i < arr.length; i++){
            while(st.size() > 0 && st.peek() > arr[i]){
                st.pop();
            }

            if(st.size() == 0){
                ans[i] = -1;
            }else{
                ans[i] = st.peek();
            }

            st.push(arr[i]);
        }
        
        return ans;
    }

    //////////////
    public static int[] nseL_From_Back(int[] arr){  //USING INDEX
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        for(int i = arr.length-1; i >= 0; i--){
            while(st.size() > 0 && arr[st.peek()] > arr[i]){
                ans[st.peek()] = arr[i];
                st.pop();
            }
            st.push(i);
        }

        while(st.size() > 0){
            ans[st.peek()] = -1;
            st.pop();
        }
        
        return ans;
    }

    //////////////
    public static int[] stockSpan_ngeL_Front(int[] arr){  
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        ans[0] = 1;
        st.push(0); // pushing the index in stack

        for(int i = 1; i < arr.length; i++){
            while(st.size() > 0 && arr[st.peek()] < arr[i]){
                st.pop();
            }

            if(st.size() == 0){
                ans[i] = i + 1;
            } else {
                ans[i] = i - st.peek();
            }

            st.push(i);
        } 

        return ans;
    }

    //////////////
    public static int[] stockSpan_ngeL_Back(int[] arr){
        int[] ans = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        st.push(arr.length - 1);
        for(int i = arr.length - 2; i >= 0; i--){
            while(st.size() > 0 && arr[i] >= arr[st.peek()]){
            int pidx = st.pop();
            ans[pidx] = pidx - i;
            }

            st.push(i);
        }

        while(st.size() > 0){
            int pidx = st.pop();
            ans[pidx] = pidx + 1;
        }


        return ans;
    }

    //////////////
    public static void lah(int[] a){
        int[] lb = new int[a.length];
        Stack<Integer> ls = new Stack<>();
        ls.push(0);
        lb[0] = -1;

        for(int i = 1; i < a.length; i++){
            while(ls.size() > 0 && a[i] <= a[ls.peek()]){
                ls.pop();
            }

            if(ls.size() == 0){
                lb[i] = -1;
            } else {
                lb[i] = ls.peek();
            }

            ls.push(i);
        }

        int[] rb = new int[a.length];
        Stack<Integer> rs = new Stack<>();
        rs.push(a.length - 1);
        rb[a.length - 1] = a.length;

        for(int i = a.length - 2; i >= 0; i--){
            while(rs.size() > 0 && a[i] <= a[rs.peek()]){
                rs.pop();
            }

            if(rs.size() == 0){
                rb[i] = a.length;
            } else {
                rb[i] = rs.peek();
            }

            rs.push(i);
        }

        int max = Integer.MIN_VALUE;
        for(int i = 0; i < a.length; i++){
            int ht = a[i];
            int width = rb[i] - lb[i] - 1;
            int area = ht * width;
            if(area > max){
                max = area;
            }
        }

        System.out.println(max);
    }

    //////////////
    public static int[] swm(int[] arr, int k){

        //nger
        int[] nge = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        st.push(arr.length - 1);
        nge[arr.length - 1] = arr.length;
        for(int i = arr.length - 2; i >= 0; i--){
            while(st.size() > 0 && arr[i] >= arr[st.peek()]){
                st.pop();
            }

            if(st.size() == 0){
                nge[i] = arr.length;
            } else {
                nge[i] = st.peek();
            }

            st.push(i);
        }


        //swm algo
        int[] ans = new int[arr.length - k + 1];
        int j = 0; // to travel in nge
        for(int i = 0; i <= arr.length - k; i++){
            if(j < i){
                j = i;
            }

            while(nge[j] < i + k){
                j = nge[j];
            }

            ans[i] = arr[j];
        }

        return ans;
    }

    //////////////infixEvaluation
    static int precedence(char op){
        if(op == '+'){
            return 1;
        } else if(op == '-'){
            return 1;
        } else if(op == '*'){
            return 2;
        } else {
            //divide
            return 2;
        }
    }

    static int operation(int v1, int v2, char op){
        if(op == '+'){
            return v1 + v2;
        } else if(op == '-'){
            return v1 - v2;
        } else if(op == '*'){
            return v1 * v2;
        } else {
            return v1 / v2;
        }
    }

     
    static void doInfixEvaluation(Stack<Character> ostack, Stack<Integer> vstack){
        char op = ostack.pop();
        int v2 = vstack.pop();
        int v1 = vstack.pop();
        int res = operation(v1, v2, op);
        vstack.push(res);
    }

    public static void infixEvaluation(String exp){
        Stack<Integer> vstack = new Stack<>();
        Stack<Character> ostack = new Stack<>();

        for(int i = 0; i < exp.length(); i++){
            char ch = exp.charAt(i);

            if(ch == '('){
                ostack.push(ch);
            }else if(ch >= '0' && ch <= '9'){
                vstack.push(ch - '0');
            }else if(ch == '+' || ch == '-' || ch == '*' || ch == '/'){
                while(ostack.size() > 0 && ostack.peek() != '(' && precedence(ostack.peek()) >= precedence(ch)){
                    doInfixEvaluation(ostack,vstack);
                }
                ostack.push(ch);
            }else if(ch == ')'){
                while(ostack.size() > 0 && ostack.peek() != '('){
                    doInfixEvaluation(ostack,vstack);
                }
                ostack.pop();  // for '('
            }
        }

        while(ostack.size() > 0){
            doInfixEvaluation(ostack,vstack);
        }

        System.out.println(vstack.peek()); 
            
    }

    //////////////infixConversion
    public static void infixConversion(String exp){
        Stack<Character> ostack = new Stack<>();
        Stack<String> pre = new Stack<>();
        Stack<String> post = new Stack<>();

        for(int i = 0; i < exp.length(); i++){
            char ch = exp.charAt(i);

            if(ch == '('){
                ostack.push(ch);
            } else if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9')){
                pre.push(ch + "");  // to make string  
                post.push(ch + "");
            } else if(ch == '+' || ch == '-' || ch == '*' || ch == '/'){
                while(ostack.size() > 0 && ostack.peek() != '(' &&
                    precedence(ch) <= precedence(ostack.peek())){
                    conversion(ostack, pre, post);
                }

                ostack.push(ch);
            } else if(ch == ')'){
                while(ostack.size() > 0 && ostack.peek() != '('){
                    conversion(ostack, pre, post);
                }

                ostack.pop();
            }
        }

        while(ostack.size() > 0){
            conversion(ostack, pre, post);
        }

        System.out.println(post.peek());
        System.out.println(pre.peek());
    }

    static void conversion(Stack<Character> ostack, Stack<String> pre, Stack<String> post){
        char op = ostack.pop();
        
        String preval2 = pre.pop();
        String preval1 = pre.pop();
        pre.push(op + preval1 + preval2);

        String postval2 = post.pop();
        String postval1 = post.pop();
        post.push(postval1 + postval2 + op);
    }

    //////////////postfix evaluation and conversion
    public static void postfixEvaluationAndConversion(String exp){
        Stack<Integer> vs = new Stack<>();
        Stack<String> is = new Stack<>();
        Stack<String> ps = new Stack<>();

        for(int i = 0; i < exp.length(); i++){
            char ch = exp.charAt(i);
            
            if(ch >= '0' && ch <= '9'){
                vs.push(ch - '0');
                is.push(ch + "");
                ps.push(ch + "");
            } else{
                // operator like +-*/
                int v2 = vs.pop();
                int v1 = vs.pop();
                int res = operation(v1, v2, ch);
                vs.push(res);

                String iv2 = is.pop();
                String iv1 = is.pop();
                is.push("(" + iv1 + ch + iv2 + ")");

                String pv2 = ps.pop();
                String pv1 = ps.pop();
                ps.push(ch + pv1 + pv2);
            }
        }

        System.out.println(vs.peek());
        System.out.println(is.peek());
        System.out.println(ps.peek());
    }

    //////////////prefix evaluation and conversion
    public static void prefixEvaluationAndConversion(String exp){
        Stack<Integer> vs = new Stack<>();
        Stack<String> is = new Stack<>();
        Stack<String> ps = new Stack<>();

        for(int i = exp.length()-1; i >= 0; i--){
            char ch = exp.charAt(i);
            
            if(ch >= '0' && ch <= '9'){
                vs.push(ch - '0');
                is.push(ch + "");
                ps.push(ch + "");
            } else{
                // operator like +-*/
                int v1 = vs.pop();
                int v2 = vs.pop();
                int res = operation(v1, v2, ch);
                vs.push(res);

                String iv1 = is.pop();
                String iv2 = is.pop();
                is.push("(" + iv1 + ch + iv2 + ")");

                String pv1 = ps.pop();
                String pv2 = ps.pop();
                ps.push(pv1 + pv2 + ch);
            }
        }

        System.out.println(vs.peek());
        System.out.println(is.peek());
        System.out.println(ps.peek());
    }

    //////////////
    public static void smallestNumFollowingPattern(String str){
        int val = 1;
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(ch == 'd'){
                st.push(val);
                val++;
            } else {
                st.push(val);
                val++;

                while(st.size() > 0){
                    int res = st.pop();
                    System.out.print(res);
                }
            }
        }

        st.push(val);
        while(st.size() > 0){
            int res = st.pop();
            System.out.print(res);
        }
    }

    //////////////mergeOverlappingIntervals 
    public static class Pair implements Comparable<Pair>{
        int start;
        int end;

        public int compareTo(Pair o){
            if(this.start != o.start){
                return this.start - o.start;
            }else{
                return this.end - o.end; //dont need this (In my sol I have not added this line, then also submitted on LC)?
            }
        }
    }

    public static void mergeOverlappingIntervals(int[][] arr){

        //Taking input and sorting array
        Pair[] pairs = new Pair[arr.length];
        for(int i=0;i<pairs.length;i++){
            pairs[i] = new  Pair();
            pairs[i].start = arr[i][0];
            pairs[i].end = arr[i][1];
        }
        Arrays.sort(pairs);

        //merging 
        Stack<Pair> st = new Stack<>();
        for(int i=0;i<pairs.length;i++){
            if(i==0){
                st.push(pairs[0]);
            }else{
                Pair top = st.peek();
                Pair curr = pairs[i];

                if(curr.start > top.end){
                    st.push(curr);
                }else{
                    top.end = Math.max(curr.end,top.end);
                }
            }
        }

        // to print in sorted order
        Stack<Pair> rs = new Stack<>();  // rs - result stack
        while(st.size() > 0){
            rs.push(st.pop());
        }

        while(rs.size() > 0){
            Pair p = rs.pop();
            System.out.println(p.start + " " + p.end); 
        }
        
    }

    //////////////Celebrity Problem,  Tc = n
    public static void findCelebrity(int[][] arr) {
        // if a celebrity is there print it's index (not position), if there is not then print "none"

        //finding potential celebrity
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < arr.length; i++){  //n
            st.push(i);
        }

        while(st.size() != 1){  //elimination appproach  //n-1   
            int i = st.pop();
            int j = st.pop();

            if(arr[i][j] == 1){ // i knows j, so i can't be celebrity
                st.push(j);
            } else {
                // i doesn't know j, j can't be celebrity
                st.push(i);
            }
        }

        //confirming potential celebrity is celebrity or not
        int pot = st.pop();
        boolean flag = true;
        for(int i = 0; i < arr.length; i++){  //n
            if(i != pot){
                if(arr[i][pot] == 0 || arr[pot][i] == 1){
                    flag = false;
                    break;
                } 
            }
        }

        if(flag == true){
            System.out.println(pot);
        } else {
            System.out.println("none");
        }
    }
 
    public static void main(String[] args){

        // demo();
        // isDuplicate("((a+(b+C)))");
        // balancedBrackets("(a+b)");

        //////////NGE R & L
        // System.out.println(Arrays.toString(new int[]{10,2,5,9,3,1,12,6,8,7}));
        // System.out.println(Arrays.toString(ngeR_From_Front(new int[]{10,2,5,9,3,1,12,6,8,7})));
        // System.out.println(Arrays.toString(ngeR_From_Back(new int[]{10,2,5,9,3,1,12,6,8,7})));
        // System.out.println(Arrays.toString(ngeL_From_Front(new int[]{10,2,5,9,3,1,12,6,8,7})));
        // System.out.println(Arrays.toString(ngeL_From_Back(new int[]{10,2,5,9,3,1,12,6,8,7})));

        //////////NSE R & L
        // System.out.println(Arrays.toString(new int[]{10,2,5,9,3,1,12,6,8,7}));
        // System.out.println(Arrays.toString(nseR_From_Front(new int[]{10,2,5,9,3,1,12,6,8,7})));
        // System.out.println(Arrays.toString(nseR_From_Back(new int[]{10,2,5,9,3,1,12,6,8,7})));
        // System.out.println(Arrays.toString(nseL_From_Front(new int[]{10,2,5,9,3,1,12,6,8,7})));
        // System.out.println(Arrays.toString(nseL_From_Back(new int[]{10,2,5,9,3,1,12,6,8,7})));

        // System.out.println(Arrays.toString(stockSpan_ngeL_Front(new int[]{2,5,9,3,1,12,6,8,7})));
        // System.out.println(Arrays.toString(stockSpan_ngeL_Back(new int[]{2,5,9,3,1,12,6,8,7})));
        // lah(new int[]{2,4,5,4,6,3}); 
        // System.out.println(Arrays.toString(swm(new int[]{2,4,5,4,6,3},3)));

        // infixEvaluation("2+(8-2)/3*(6+2)");
        // infixConversion("a*(b-c+d)/e");
        // postfixEvaluationAndConversion("264*8/+3-");
        // prefixEvaluationAndConversion("-+2/*6483");


        // smallestNumFollowingPattern("iii");

        // mergeOverlappingIntervals(new int[][]{
        //                                 {22,28},
        //                                 {1,8},
        //                                 {25,27},
        //                                 {14,19},
        //                                 {27,30},
        //                                 {5,12}
        //                         });

        // findCelebrity(new int[][]{{0,1,0,1,0},
        //                           {1,0,1,1,0},
        //                           {1,1,0,1,1},
        //                           {0,0,0,0,0},
        //                           {1,1,1,1,0}});
    }
}