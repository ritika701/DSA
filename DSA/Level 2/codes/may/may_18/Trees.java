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
    static int xkaleft;
    static int xkaright;

    public static int size(Node node, int x){
        if(node == null){
            return 0;
        }

        int ls = size(node.left, x);
        int rs = size(node.right, x);

        if(node.data == x){
            xkaleft = ls;
            xkaright = rs;
        }

        int ts = ls + rs + 1;
        return ts;
    }

    public static boolean btreeGameWinningMove(Node root, int n, int x) {
        size(root, x);

        int theOtherSide = n - (xkaleft + xkaright + 1);
        int maxOfThree = Math.max(theOtherSide, Math.max(xkaleft, xkaright));

        int rest = n - maxOfThree;
        if(maxOfThree > rest){
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args){
        Integer arr[] = {50,25,12,null,null,37,30,null,null,null,75,62,null,70,null,null,87,null,null};
        Node root = construct(arr);
        // display(root);

        System.out.println(btreeGameWinningMove(root,9,75));
    }
}