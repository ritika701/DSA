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

    /////////////
    public static int pathSum3(Node root, int sum) {
        if(root == null){
            return 0;
        }
        
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        return helper(root, root.data, sum, map);
    }
    
    public static int helper(Node node, int psum, int tar, HashMap<Integer, Integer> map){
        int ans = 0;
        
        if(map.containsKey(psum - tar) == true){
            ans += map.get(psum - tar);
        }
        
        if(map.containsKey(psum) == false){
            map.put(psum, 1);
        } else {
            map.put(psum, map.get(psum) + 1);
        }
        
        
        if(node.left != null){
            int left = helper(node.left, psum + node.left.data, tar, map);
            ans += left;
        }
        
        if(node.right != null){
            int right = helper(node.right, psum + node.right.data, tar, map);
            ans += right;
        }
        
        
        if(map.get(psum) == 1){
            map.remove(psum);
        } else {
            map.put(psum, map.get(psum) - 1);
        }

         return ans;
    }
    
    /////////////
    static int max; //  maximum l 2 l
    static int maxPathSumBetween2Leaf(Node root)
    { 
        max = Integer.MIN_VALUE;
        helper(root);
        return max;
        
    } 
    
    // it returns maximum root to leaf
    static int helper(Node node){
        if(node.left != null && node.right != null){
            int left = helper(node.left);
            int right = helper(node.right);

            max = Math.max(max, left + node.data + right);

            return Math.max(left, right) + node.data;
        } else if(node.left != null){
            int left = helper(node.left);
            return node.data + left;
        } else if(node.right != null){
            int right = helper(node.right);
            return node.data + right;
        } else {
            return node.data;
        }
    }

    /////////////
    // static int max; //  maximum l 2 l
    static int maxPathSumBetween2LeafGFG(Node root)
    { 
        max = Integer.MIN_VALUE;


        if(root.left != null && root.right != null){
            helper2(root);
            return max;
        } else {
            // because this question on GFG considers root with one child as  a leaf
            int val = helper2(root);
            return Math.max(val, max);
        }
    } 
    
    // it returns maximum root to leaf
    static int helper2(Node node){
        if(node.left != null && node.right != null){
            int left = helper2(node.left);
            int right = helper2(node.right);

            max = Math.max(max, left + node.data + right);

            return Math.max(left, right) + node.data;
        } else if(node.left != null){
            int left = helper2(node.left);
            return node.data + left;
        } else if(node.right != null){
            int right = helper2(node.right);
            return node.data + right;
        } else {
            return node.data;
        }
    }


    /////////////
    static int index = 0;
    public static Node bstFromPreorder(int[] preorder) {
        return construct(preorder, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
    
    public static Node construct(int[] pre, int min, int max){
        if(index == pre.length){
            return null;
        } else if(pre[index] > min && pre[index] < max){
            Node node = new Node();
            
            node.data = pre[index];
            index++;
            
            node.left = construct(pre, min, node.data);
            node.right = construct(pre, node.data, max);
            
            return node;
        } else {
            return null;
        }
    }

    /////////////
    // static int index = 0;
    public static Node bstFromPostorder(int[] postorder) {
        index = postorder.length - 1;
        return construct2(postorder, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
    
    public static Node construct2(int[] post, int min, int max){
        if(index == -1){
            return null;
        } else if(post[index] > min && post[index] < max){
            Node node = new Node();
            
            node.data = post[index];
            index--;
            
            node.right = construct2(post, node.data, max);
            node.left = construct2(post, min, node.data);
            
            return node;
        } else {
            return null;
        }
    }

    public static void main(String[] args){
        Integer arr[] = {50,25,12,null,null,37,30,null,null,null,75,62,null,70,null,null,87,null,null}; 
        Node root = construct(arr);
        // display(root); 

        // System.out.println(pathSum3(root,25));

        // System.out.println(maxPathSumBetween2Leaf(root));

        // System.out.println(maxPathSumBetween2LeafGFG(root));

        // display(bstFromPreorder(new int[]{50,25,12,37,30,75,62,70,87}));

        display(bstFromPostorder(new int[]{12,37,25,62,87,75,50}));

    }
}