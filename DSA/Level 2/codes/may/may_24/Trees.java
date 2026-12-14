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
    public static int maxPathSum_RtoL1(Node root) {
        if(root == null) return Integer.MIN_VALUE;
        if(root.left == null && root.right == null) return root.data;

        int left = maxPathSum_RtoL1(root.left);
        int right = maxPathSum_RtoL1(root.right);

        return Math.max(left,right) + root.data;
    }

    public static int maxPathSum_RtoL2(Node root) {
        if(root.left != null && root.right != null){
            int left = maxPathSum_RtoL2(root.left);
            int right = maxPathSum_RtoL2(root.right);
            return Math.max(left, right) + root.data;
        } else if(root.left != null){
            int left = maxPathSum_RtoL2(root.left);
            return left + root.data;
        } else if(root.right != null){
            int right = maxPathSum_RtoL2(root.right);
            return right + root.data;            
        } else {
            // leaf
            return root.data;
        }
    }

    static int max = Integer.MIN_VALUE;
    public static int maxPathSum_RtoL3(Node root)
    {
        max = Integer.MIN_VALUE;
        travel(root, 0);
        return max;
    }
    
    public static void travel(Node node, int sum){
        if(node == null){
            return;
        }
        
        if(node.left == null && node.right == null){
            sum = sum + node.data;
            if(sum > max){
                max = sum;
            }
            return;
        }
        
        travel(node.left, sum + node.data);
        travel(node.right, sum + node.data);
    }


    /////////////
    public static int maxPathSum_RtoN1(Node root) {
        if(root == null){
            return 0;
        }
        
        int left = maxPathSum_RtoN1(root.left);
        int right = maxPathSum_RtoN1(root.right);

        int left_dash = Math.max(0, left);
        int right_dash = Math.max(0, right);

        return Math.max(left_dash, right_dash) + root.data;
    }

    public static int maxPathSum_RtoN2(Node root) {
        if(root.left != null && root.right != null){
            int left = maxPathSum_RtoN2(root.left);
            int right = maxPathSum_RtoN2(root.right);

            int left_dash = Math.max(0, left);
            int right_dash = Math.max(0, right);

            return Math.max(left_dash, right_dash) + root.data;
        } else if(root.left != null){
            int left = maxPathSum_RtoN2(root.left);
            int left_dash = Math.max(0, left);

            return left_dash + root.data;
        } else if(root.right != null){
            int right = maxPathSum_RtoN2(root.right);
            int right_dash = Math.max(0, right);

            return right_dash + root.data;            
        } else {
            // leaf
            return root.data;
        }
    }

    // static int max = Integer.MIN_VALUE;
    public static int maxPathSum_RtoN3(Node root) {
        max = Integer.MIN_VALUE;
        travel2(root, 0);
        return max;
    }
    
    public static void travel2(Node node, int sum){
        if(node == null){
            return;
        }
        
        if(sum + node.data > max){
            max = sum + node.data;
        }
        
        travel2(node.left, sum + node.data);
        travel2(node.right, sum + node.data);
    }

    /////////////
    // static int max = Integer.MIN_VALUE;
    public static int maxPathSum_NtoN(Node root) {
        max = Integer.MIN_VALUE;
        maxPathSum_RTN(root);
        return max;
    }

    // it returns maximum root to node, but also calculates maximum node to node
    public static int maxPathSum_RTN(Node node){
        if(node == null){
            return 0;
        }

        int left = maxPathSum_RTN(node.left);
        int right = maxPathSum_RTN(node.right);

        int left_dash = Math.max(0, left);
        int right_dash = Math.max(0, right);

        int sumFromLeftToRight = left_dash + node.data + right_dash;
        if(sumFromLeftToRight > max){
            max = sumFromLeftToRight;
        }

        return Math.max(left_dash, right_dash) + node.data;
    }

    /////////////
    static int count = 0;
    public static int pathSum3(Node root, int targetSum) {
        ArrayList<Node> list = new ArrayList<>();
        travel3(root, list);
        
        for(Node node: list){
            travel4(node, 0, targetSum);    
        }
        
        return count;
    }
    
    public static void travel3(Node node, ArrayList<Node> list){
        if(node == null){
            return;
        }
        
        list.add(node);
        travel3(node.left, list);
        travel3(node.right, list);
    }
    
    public static void travel4(Node node, int csum, int targetSum){
        if(node == null){
            return;
        }
        if(csum + node.data == targetSum){
            count++;
        }
        
        travel4(node.left, csum + node.data, targetSum);
        travel4(node.right, csum + node.data, targetSum);
    }
    

    public static void main(String[] args){
        Integer arr[] = {50,25,12,null,null,37,30,null,null,null,75,62,null,70,null,null,87,null,null}; 
        Node root = construct(arr);
        // display(root); 

        // System.out.println(maxPathSum_RtoL1(root));
        // System.out.println(maxPathSum_RtoL2(root));
        // System.out.println(maxPathSum_RtoL3(root));

        // System.out.println(maxPathSum_RtoN1(root));
        // System.out.println(maxPathSum_RtoN2(root));
        // System.out.println(maxPathSum_RtoN3(root));

        // System.out.println(maxPathSum_NtoN(root));

        // System.out.println(pathSum3(root,25));
       
    }
}