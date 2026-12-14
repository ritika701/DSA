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

    /////////////Populating Next Right Pointers in Each Node  - didn't run this code because need to write construct and display function for tree of PNode type
    // static class PNode {
    //     public int val;
    //     public PNode left;
    //     public PNode right;
    //     public PNode next;

    //     public PNode() {}
        
    //     public PNode(int _val) {
    //         val = _val;
    //     }

    //     public PNode(int _val, PNode _left, PNode _right, PNode _next) {
    //         val = _val;
    //         left = _left;
    //         right = _right;
    //         next = _next;
    //     }
    // };

    // public static PNode connect(PNode root) {
    //     PNode lmost = root;

    //     while(lmost != null){
    //         PNode curr = lmost;

    //         while(curr != null){
    //             if(curr.left != null) {
    //                 curr.left.next = curr.right;
    //             }

    //             if(curr.right != null && curr.next != null){
    //                 curr.right.next = curr.next.left;
    //             }

    //             curr = curr.next;
    //         }

    //         lmost = lmost.left;
    //     }

    //     return root;
    // }

    /////////////image-multiplication
    static long ans = 0L;
    static long MOD = 1000000007;
    public static long imgMultiply(Node root)
    {
        // code here
        
        ans = (root.data * root.data) % MOD;
        helper(root.left, root.right);
        return ans;
    }
    
    public static void helper(Node n1, Node n2){
        if(n1 == null || n2 == null){
            return;
        }
        
        ans = (ans + n1.data * n2.data) % MOD;
        
        helper(n1.left, n2.right);
        helper(n1.right, n2.left);
    }

    /////////////ValidateBST
    static class BPair {
        boolean isBST = true;
        long min = Long.MAX_VALUE;
        long max = Long.MIN_VALUE;
    }
    
    public static boolean isValidBST(Node root) {
        BPair rp = helper(root);
        return rp.isBST;
    }
    
    public static BPair helper(Node node){
        if(node == null){
            return new BPair();
        }
        
        BPair lp = helper(node.left);
        BPair rp = helper(node.right);
        
        BPair mp = new BPair();
        mp.min = Math.min(node.data, Math.min(lp.min, rp.min));
        mp.max = Math.max(node.data, Math.max(lp.max, rp.max));
        mp.isBST = lp.isBST & rp.isBST && node.data > lp.max && node.data < rp.min;
        
        return mp;
    }
    

    /////////////ClosestBST
    static int minD;
    //Function to find the least absolute difference between any node
    //value of the BST and the given integer.
    static int minDiff(Node  root, int K) 
    { 
       minD = Integer.MAX_VALUE;
       travel(root, K);
       
       return minD;
    } 
    
    static void travel(Node node, int k){
        if(node == null){
            return;
        }
        
        int diff = Math.abs(node.data - k);
        if(diff < minD){
            minD = diff;
        }
        
        
        if(k > node.data){
            travel(node.right, k);
        } else if (k < node.data){
            travel(node.left, k);
        } else {
            return;
        }
    }
    

    public static void main(String[] args){
        Integer arr[] = {50,25,12,null,null,37,null,null,75,62,null,null,87,null,null}; 
        Node root = construct(arr);
        // display(root); 

    //    System.out.println(imgMultiply(root));
    //    System.out.println(isValidBST(root));
    //    System.out.println(minDiff(root,70));

    }
}