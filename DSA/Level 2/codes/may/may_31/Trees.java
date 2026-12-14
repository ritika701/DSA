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


    ///////////// Populating Next Right Pointers in Each Node II -> didn't run this code because need to write construct and display function for tree of PNode type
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

    // public Node connect(Node root) {
    //     Node curr = root;
    //     Node head = null;
    //     Node tail = null;

    //     while(curr != null){
    //         // code for curr on level x, and head-tail on level x + 1
    //         while(curr != null){
    //             if(curr.left != null){
    //                 if(head == null){
    //                     head = curr.left;
    //                     tail = curr.left;
    //                 } else {
    //                     tail.next = curr.left;
    //                     tail = curr.left;
    //                 }
    //             }

    //             if(curr.right != null){
    //                 if(head == null){
    //                     head = curr.right;
    //                     tail = curr.right;
    //                 } else {
    //                     tail.next = curr.right;
    //                     tail = curr.right;
    //                 }
    //             }

    //             curr = curr.next;
    //         }

    //         curr = head;
    //         head = null;
    //         tail = null;
    //     }

    //     return root;
    // }

    /////////////
    static int count = 0;
    static final int CAMERA = 1;
    static final int MONITORED = 2;
    static final int NOT_MONITORED = 3;

    public static int minCameraCover(Node root) {
     int val = helper(root);

     if(val == NOT_MONITORED){
         count++;
     }
     
     return count;   
    }

    public static int helper(Node node){
        if(node == null){
            return MONITORED;
        }

        int left = helper(node.left);
        int right = helper(node.right);

        if(left == NOT_MONITORED || right == NOT_MONITORED){
            count++;
            return CAMERA;
        } else if(left == CAMERA || right == CAMERA){
            return MONITORED;
        } else {
            return NOT_MONITORED;
        }
    }

    /////////////cloneTree -> didn't run this code because need to write construct and display function for tree of Tree type
    // class Tree{
    //     int data;
    //     Tree left,right,random;
    //     Tree(int d){
    //         data=d;
    //         left=null;
    //         right=null;
    //         random=null;
    //     }
    // }

    // public Tree cloneTree(Tree tree){
    //     createDuplicates(tree);
    //     setRandoms(tree);
    //     Tree dup = removeDuplicates(tree);
    //     return dup;
    // }
    
    // public void createDuplicates(Tree node){
    //     if(node == null){
    //         return;
    //     }
        
    //     createDuplicates(node.left);
    //     createDuplicates(node.right);
        
    //     Tree duplicate = new Tree(node.data);
    //     duplicate.left = node.left;
    //     duplicate.right = null;
    //     node.left = duplicate;
    // }
    
    // public void setRandoms(Tree orig){
    //     if(orig == null){
    //         return;
    //     }
        
    //     setRandoms(orig.left.left);
    //     setRandoms(orig.right);
        
    //     if(orig.random != null){
    //     orig.left.random = orig.random.left;
    //     }
    // }
    
    // public Tree removeDuplicates(Tree node){
    //     if(node == null){
    //         return null;
    //     }
        
    //     Tree leftDup = removeDuplicates(node.left.left);
    //     Tree rightDup = removeDuplicates(node.right);
        
    //     Tree dup = node.left;
    //     node.left = node.left.left;
    //     dup.left = leftDup;
    //     dup.right = rightDup;
        
        
    //     return dup;
    // }

    // Node cloneTree2(Node node){
    //     if(temp == null){
    //         return null;
    //     }
        
    //     Node temp = new Node(node.data);
    //     temp.left = cloneTree2(node.left);
    //     temp.right = cloneTree2(node.right);

    //     return temp;
    // }

    /////////////
    public static Node deleteNode(Node root, int key) {
        if(root == null){
            return null;
        }

        if(key > root.data){
            root.right = deleteNode(root.right, key);
            return root;
        } else if(key < root.data){
            root.left = deleteNode(root.left, key);
            return root;
        } else {
            if(root.left == null && root.right == null){
                return null;
            } else if(root.left == null){
                return root.right;
            } else if(root.right == null){
                return root.left;
            } else {
                int lmax = max(root.left);
                root.data = lmax;
                root.left = deleteNode(root.left, lmax);
                return root;
            }
        }
    }

    public static int max(Node node){
        while(node.right != null){
            node = node.right;
        }

        return node.data;
    }


    public static void main(String[] args){
        Integer arr[] = {50,25,12,null,null,37,null,null,75,62,null,null,87,null,null}; 
        Node root = construct(arr);
       
        // System.out.println(minCameraCover(root));

        // display(deleteNode(root,87));
    }
}