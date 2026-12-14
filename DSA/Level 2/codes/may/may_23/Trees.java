import java.util.*;
public class Trees{
    
    /////////////CONSTRUCT A BT(USING PAIR AND NODE CLASS)
    public static class Node {
        int data;
        Node left;
        Node right;

        Node(int data, Node left, Node right) {
            this.data = data;
            this.left = left;
            this.right = right;
        }
    
        Node(){
        
        }
    }

    public static class Pair {
        Node node;
        int state;

        //////added constructors for iterative pre, in, post using stack
        Pair(){}

        Pair(Node node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    public static Node construct(Integer[] arr){
        Stack<Pair> stack = new Stack<>();

        Node root = new Node();
        root.data = arr[0];
        
        Pair rootp = new Pair();
        rootp.node = root;
        rootp.state = 1;

        stack.push(rootp);
        int idx = 1;

        while(stack.size() > 0){
            Pair peekp = stack.peek();

            if(peekp.state == 1){
                // left
                if(arr[idx] != null){
                    Node lc = new Node();
                    lc.data = arr[idx];
                    peekp.node.left = lc;
                    
                    Pair lp = new Pair();
                    lp.node = lc;
                    lp.state = 1;

                    stack.push(lp);
                }
                peekp.state++;
                idx++;
            } else if(peekp.state == 2){
                // right
                if(arr[idx] != null){
                    Node rc = new Node();
                    rc.data = arr[idx];
                    peekp.node.right = rc;
                    
                    Pair rp = new Pair();
                    rp.node = rc;
                    rp.state = 1;

                    stack.push(rp);
                }
                peekp.state++;
                idx++;
            } else if(peekp.state == 3){
                // pop
                stack.pop();
            } 
        }

        return root;
    }

    /////////////
    public static void display(Node node){
        if(node == null){
            return;
        }

        String str = " <- " + node.data + " -> ";
        String lcstr = node.left == null? ".": node.left.data + "";
        String rcstr = node.right == null? ".": node.right.data + "";
        System.out.println(lcstr + str + rcstr);

        display(node.left); // will print the entire left tree
        display(node.right); // will print the entire right tree
    }

    /////////////iterative Pre Post In Traversal using stack
    public static void iterativePrePostInTraversal(Node node) {
        Pair p = new Pair(node, 0);
        Stack<Pair> st = new Stack<>();

        st.push(p);
        
        String pre = "";
        String ino = "";
        String post = "";
        
        while(st.size() > 0){
            Pair top = st.peek();
            
            if(top.state == 0){
                pre += top.node.data + " ";
                top.state++;
                
                if(top.node.left != null){
                    Pair lp = new Pair(top.node.left, 0);
                    st.push(lp);
                }
            } else if(top.state == 1){
                ino += top.node.data + " ";
                top.state++;
                
                if(top.node.right != null){
                    Pair rp = new Pair(top.node.right, 0);
                    st.push(rp);
                }
            } else {
                post += top.node.data + " ";
                st.pop();
            }
            
            
        }
        
        System.out.println(pre);
        System.out.println(ino);
        System.out.println(post);
    }

    /////////////ConstructFromPreAndIn
    public static Node buildTree(int[] preorder, int[] inorder) {
        
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < inorder.length; i++){
            int val = inorder[i];
            map.put(val, i);
        }
        
        Node root = construct(0, preorder.length - 1, 0, inorder.length - 1, preorder, map);
        return root;
    }

    public static Node construct(int pre_lo, int pre_hi, int in_lo, int in_hi, int[] pre, HashMap<Integer, Integer> map){
        if(pre_lo > pre_hi || in_lo > in_hi){
            return null;
        }
        
        Node node = new Node();
        
        node.data = pre[pre_lo];
        
        int index = map.getOrDefault(pre[pre_lo], 0);
        int lhs = index - in_lo;
        
        node.left = construct(pre_lo + 1, pre_lo + lhs, in_lo, index - 1, pre, map);
        node.right = construct(pre_lo + lhs + 1, pre_hi, index + 1, in_hi, pre, map);
        
        return node;
    }

    /////////////ConstructFromPostAndIn
    public static Node buildTree2(int[] inorder, int[] postorder) {
        Node retVal = buildTreeRec(inorder, postorder, 0, postorder.length - 1, 0, inorder.length - 1);
        return retVal;
    }
    
    public static Node buildTreeRec(int[] inorder, int[] postorder, int postlo, int posthi, int inlo, int inhi){
        //using rhs
        // if(postlo > posthi || inlo > inhi){
        //     return null;
        // }
        
        // Node node = new Node();
        
        // int idx = inlo;
        // while(idx <= inhi){
        //     if(inorder[idx] == postorder[posthi]){
        //         break;
        //     }
        //     idx++;
        // }
        
        // int rhs = inhi - idx;
        
        // node.data = postorder[posthi];
        // node.left = buildTreeRec(inorder, postorder, postlo, posthi - rhs - 1, inlo, idx - 1);
        // node.right = buildTreeRec(inorder, postorder, posthi - rhs, posthi - 1, idx + 1, inhi);
        
        // return node;

        //using lhs
        if(postlo > posthi || inlo > inhi){
            return null;
        }
        
        Node node = new Node();
        
        int idx = inlo;
        while(idx <= inhi){
            if(inorder[idx] == postorder[posthi]){
                break;
            }
            idx++;
        }
        
        int lhs = idx - inlo;
        
        node.data = postorder[posthi];
        node.left = buildTreeRec(inorder, postorder, postlo, postlo + lhs - 1, inlo, idx - 1);
        node.right = buildTreeRec(inorder, postorder, postlo + lhs, posthi - 1, idx + 1, inhi);
        
        return node;
    }

    /////////////count complete tree nodes
    public static int countNodes(Node node){
        if(node == null) return 0;

        int lh = 0;
        Node temp = node.left;
        while(temp != null){  //count left height, tc = log n
            temp = temp.left;
            lh++;
        }

        int rh = 0;
        temp = node.right;
        while(temp != null){  //count left height, tc = log n
            temp = temp.right;
            rh++;
        }

        if(lh == rh){  //if tree is full tree then only if block is executed then tc = logn
            int ht = lh + 1;
            return (1 << ht) - 1; //2^ht - 1
        }else{
            return countNodes(node.left) + countNodes(node.right) + 1;  //tc = log n^2
        }
    }

    public static void main(String[] args){
        Integer arr[] = {50,25,12,null,null,37,30,null,null,null,75,62,null,70,null,null,87,null,null}; 
        Node root = construct(arr);

        // display(root); 
        // iterativePrePostInTraversal(root);

        int[] preorder = {50, 25, 12, 37, 30, 75, 62, 70, 87};
        int[] inorder = {12, 25, 30, 37, 50, 62, 70, 75, 87};
        int[] postorder = {12, 30, 37, 25, 70, 62, 87, 75, 50};
        // display(buildTree(preorder,inorder));
        display(buildTree2(inorder,postorder));

        // System.out.println(countNodes(root)); //test case for complete BT Integer arr[] = {1,2,4,null,null,null,3,null,null};
    }
}