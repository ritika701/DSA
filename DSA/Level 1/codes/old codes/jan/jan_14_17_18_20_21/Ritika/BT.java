import java.util.*;
import java.io.*;

public class BT {
    public static class Node {
        int data;
        Node left;
        Node right;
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

    public static void display(Node node){
        if(node == null){
            return;
        }

        if(node.left != null && node.right != null){
            System.out.println(node.left.data + "<-" + node.data + "->" + node.right.data);
        }else if(node.left != null){
            System.out.println(node.left.data + "<-" + node.data + "->" + ".");
        }else if(node.right != null){
            System.out.println("." + "<-" + node.data + "->" + node.right.data);
        }else{
            System.out.println("." + "<-" + node.data + "->" + "."); //both null
        }

        display(node.left);
        display(node.right);
    }

    public static int size(Node node) {
        if(node == null){
            return 0;
        }

        int lsize = size(node.left);
        int rsize = size(node.right);
        return lsize + rsize + 1;
    }
  
    public static int sum(Node node) {  
        if(node == null){
            return 0;
        }  
        int lsum = sum(node.left);
        int rsum = sum(node.right);
        return lsum + rsum + node.data;
    }

    public static int max(Node node) {
        if(node == null){
            return Integer.MIN_VALUE;
        }
        int lmax = max(node.left);
        int rmax = max(node.right);
        return Math.max(node.data,Math.max(lmax,rmax));
    }

    public static int height(Node node) {
        if(node == null){
            return -1;
        }

        int lheight = height(node.left);
        int rheight = height(node.right);

        int maxHeight = Math.max(lheight,rheight) + 1;
        return maxHeight;
    }

    public static void levelOrder1(Node node){
        Queue<Node> mq = new ArrayDeque<>();
        Queue<Node> cq = new ArrayDeque<>();

        mq.add(node);

        while(mq.size() > 0){
            Node rem = mq.remove();
            System.out.print(rem.data + " ");

            if(rem.left != null) cq.add(rem.left);
             if(rem.right != null) cq.add(rem.right);

            if(mq.size() == 0){
                mq = cq;
                cq = new ArrayDeque<>();
                System.out.println(); 
            }
        }
    }

    // public static void levelOrder2(Node node){}
    // public static void levelOrder3(Node node){}
    // public static void levelOrder4(Node node){}

    public static boolean find(Node node,int data){

        if(node == null) return false;

        if(node.data == data) return true;

        boolean lf = find(node.left,data);
        if(lf == true) return true;

        boolean rf = find(node.right,data);
        if(rf == true) return true;

        return false;
    }

    public static ArrayList<Integer> nodeToRootPath(Node node, int data){
        if(node == null) return new ArrayList<>();

        if(node.data == data){
            ArrayList<Integer> bres = new ArrayList<>();
            bres.add(node.data);
            return bres;
        }

        ArrayList<Integer> lres = nodeToRootPath(node.left,data);
        if(lres.size() > 0){
            lres.add(node.data);
            return lres;
        } 

        ArrayList<Integer> rres = nodeToRootPath(node.right,data);
        if(rres.size() > 0){
            rres.add(node.data);
            return rres;
        }

        return new ArrayList<>();
    }

    //////////////
    public static void printKLevelsDown(Node node, int k){
        printKLevelsDownHelper(node,k,0);
    }

    public static void printKLevelsDownHelper(Node node, int k, int level){
        if(node == null) return;

        if(level == k){
        System.out.println(node.data);
        }

        // System.out.println(node.data + " " + level);

        printKLevelsDownHelper(node.left,k,level+1);
        printKLevelsDownHelper(node.right,k,level+1);   
    }


    //////////////
    static class IPair{
        Node node;
        int state;

        IPair(Node node,int state){
            this.node = node;
            this.state = state;
        }
    }

    public static void traversals_Itr(Node node){
        Stack<IPair> st = new Stack<>();
        IPair pair = new IPair(node,-1);
        st.push(pair);
        String pre = "";
        String in = "";
        String post = "";

        while(st.size() > 0){
            IPair top = st.peek();

            if(top.state == -1){
                pre = pre + top.node.data + " " ;
                top.state++;
            }else if(top.state == 0 ){
                if(top.node.left != null){
                    st.push(new IPair(top.node.left,-1));
                }
                top.state++;
            }else if(top.state == 1){
                in = in + top.node.data + " ";
                top.state++;
            }else if(top.state == 2){
                if(top.node.right != null){
                    st.push(new IPair(top.node.right,-1));
                }
                top.state++;
            }else if(top.state == 3){
                post = post + top.node.data + " " ;
                top.state++;
            }else if(top.state == 4){
                st.pop();
            }
        }

        System.out.println("pre -> " + pre);
        System.out.println("in -> " + in);
        System.out.println("post -> " + post);

    }

    public static Node removeLeaves(Node node){
        if(node == null) return null;
        if(node.left == null && node.right == null){
            return null;
        }

        node.left = removeLeaves(node.left);
        node.right = removeLeaves(node.right);

        return node;
    }

    public static void printSingleChildNodes(Node node, Node parent){
        if(node == null) return;

        if(parent != null && parent.left == null && parent.right != null){
            System.out.println(node.data);
        }

        if(parent != null && parent.left != null && parent.right == null){
            System.out.println(node.data);
        }
        
        printSingleChildNodes(node.left, node);
        printSingleChildNodes(node.right, node);
    }

    public static void printSingleChildNodes2(Node node, Node parent){ //without using parent
        // write your code here
        if(node == null) return;
        if(node.left != null && node.right == null){
        System.out.println(node.left.data);
        }

        if(node.left == null && node.right != null){
        System.out.println(node.right.data);
        }

        printSingleChildNodes2(node.left,parent);
        printSingleChildNodes2(node.right,parent);
    }

    static int tilt = 0;
    public static int tilt(Node node){
        if(node == null) return 0;

        int ls = tilt(node.left);
        int rs = tilt(node.right);
        tilt += Math.abs(ls - rs);

        return ls + rs + node.data;
    }

    static boolean isBalance = true;
    public static int isBal(Node node){
        if(node == null){
        return -1;
        }

        int lh = isBal(node.left);
        int rh = isBal(node.right);

        int hd = lh - rh;
        
        if(hd < -1 || hd > 1){
            isBalance = false;
        }


        return Math.max(lh,rh) + 1;
    }

    public static void main(String[] args){
        Integer arr[] = {50,25,12,null,null,37,30,null,null,null,75,62,null,70,null,null,87,null,null};

        Node root = construct(arr);
        // display(root);

        // System.out.println("size -> " + size(root));
        // System.out.println("sum -> " + sum(root));
        // System.out.println("max -> " + max(root));
        // System.out.println("height -> " + height(root));

        // levelOrder1(root);

        // System.out.println(find(root,70));
        // System.out.println(nodeToRootPath(root,70));

        // printKLevelsDown(root,3,0);

        // traversals_Itr(root);

        // root = removeLeaves(root);
        // display(root);

        // printSingleChildNodes(root,null);
        pathToLeafFromRoot(root,"",0,150,250);
    

    }
}