import java.util.*;
import java.io.*;

public class BT {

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
    public static int size(Node node) {
        if(node == null){
            return 0;
        }
        
        int ls = size(node.left);
        int rs = size(node.right);
        int size = ls + rs + 1;
        return size;
    }

    /////////////
    public static int sum(Node node) {
        if(node == null){
            return 0;    
        }
        
        int lsum = sum(node.left);
        int rsum = sum(node.right);
        int tsum = lsum + rsum + node.data;
        return tsum;
    }

    /////////////
    public static int max(Node node) {
        if(node == null){
            return Integer.MIN_VALUE;
        }
        
        int lmax = max(node.left);
        int rmax = max(node.right);
        int max = Math.max(node.data, Math.max(lmax, rmax));
        return max;
    }

    /////////////
    public static int height(Node node) {
   
        if(node == null){
            return -1;
        }
        
        int lh = height(node.left);
        int rh = height(node.right);
        int th = Math.max(lh, rh) + 1;
        return th;
    }

    /////////////
    public static void levelOrder1(Node node) {
        ArrayDeque<Node> pq = new ArrayDeque<>();
        ArrayDeque<Node> cq = new ArrayDeque<>();
        
        pq.add(node);
        while(pq.size() > 0){
            Node temp = pq.remove();
            System.out.print(temp.data + " ");
            
            if(temp.left != null){
                cq.add(temp.left);
            }
            
            if(temp.right != null){
                cq.add(temp.right);
            }
            
            if(pq.size() ==  0){
                pq = cq;
                cq = new ArrayDeque<>();
                System.out.println();
            }
        }
    }
  
    /////////////
    public static void levelOrder2(Node node) {
        ArrayDeque<Node> pq = new ArrayDeque<>();
        pq.add(node);
        
        while(pq.size() > 0){
            int count = pq.size();
            
            for(int i = 0; i < count; i++){
                Node temp = pq.remove();
                System.out.print(temp.data + " ");
                
                if(temp.left != null){
                    pq.add(temp.left);
                }
                
                if(temp.right != null){
                    pq.add(temp.right);
                }
            }
            
            System.out.println();
        }
    }
  
    /////////////
    public static void levelOrder3(Node node) {
        ArrayDeque<Node> pq = new ArrayDeque<>();
        pq.add(node);
        
        Node delim = new Node(-1, null, null);
        pq.add(delim);
        
        while(pq.size() > 0){
            Node temp = pq.remove();
            
            if(temp.data == -1){
                System.out.println();
                if(pq.size() > 0){
                    pq.add(temp);
                }
                continue;
            }
            
            System.out.print(temp.data + " ");
            
            if(temp.left != null){
                pq.add(temp.left);
            }
            
            if(temp.right != null){
                pq.add(temp.right);
            }

        }
    }

    /////////////
    static class LPair {
        Node node;
        int level;
    }
  
    public static void levelOrder4(Node node){
        ArrayDeque<LPair> q = new ArrayDeque<>();
        LPair rp = new LPair();
        rp.node = node;
        rp.level = 1;
        q.add(rp);
        
        int level = 1;
        while(q.size() > 0){
            LPair temp = q.remove();
            
            if(temp.level > level){
                level = temp.level;
                System.out.println();
            }
            
            System.out.print(temp.node.data + " ");
            if(temp.node.left != null){
                LPair leftp = new LPair();
                leftp.node = temp.node.left;
                leftp.level = temp.level + 1;
                q.add(leftp);
            }
            
            if(temp.node.right != null){
                LPair rightp = new LPair();
                rightp.node = temp.node.right;
                rightp.level = temp.level + 1;
                q.add(rightp);
            }
        }
    }

    /////////////
    public static boolean find(Node node, int data){
        if(node == null){
            return false;
        }
        
        if(node.data == data){
            return true;
        }
        
        boolean fil = find(node.left, data);
        if(fil == true){
            return true;
        }
        
        boolean ril = find(node.right, data);
        if(ril == true){
            return true;
        }
        
        return false;
    }

    /////////////
    public static ArrayList<Integer> nodeToRootPath(Node node, int data){
        if(node == null){
            return new ArrayList<>();
        }
        
        if(node.data == data){
            ArrayList<Integer> list = new ArrayList<>();
            list.add(node.data);
            return list;
        }
        
        ArrayList<Integer> llist = nodeToRootPath(node.left, data);
        if(llist.size() > 0){
            llist.add(node.data);
            return llist;
        }
        
        ArrayList<Integer> rlist = nodeToRootPath(node.right, data);
        if(rlist.size() > 0){
            rlist.add(node.data);
            return rlist;
        }
        
        return new ArrayList<>();
    }

    /////////////(AL IS OF TYPE NODE - USED BY printKNodesFar)
    public static ArrayList<Node> nodeToRootPath2(Node node, int data){
        if(node == null){
            return new ArrayList<>();
        }
        
        if(node.data == data){
            ArrayList<Node> list = new ArrayList<>();
            list.add(node);
            return list;
        }
        
        ArrayList<Node> llist = nodeToRootPath2(node.left, data);
        if(llist.size() > 0){
            llist.add(node);
            return llist;
        }
        
        ArrayList<Node> rlist = nodeToRootPath2(node.right, data);
        if(rlist.size() > 0){
            rlist.add(node);
            return rlist;
        }
        
        return new ArrayList<>();
    }

    /////////////
    public static void printKLevelsDown(Node node, int k){
        if(node == null || k < 0){
            return;    
        }
        
        if(k == 0){
            System.out.println(node.data);
            return;
        }
        
        printKLevelsDown(node.left, k - 1);
        printKLevelsDown(node.right, k - 1);
    }

    /////////////(USED BY printKNodesFar)
    public static void printKLevelsDown2(Node node, int k, Node blocker){
        if(node == null || k < 0 || node == blocker){
            return;    
        }
        
        if(k == 0){
            System.out.println(node.data);
            return;
        }
        
        printKLevelsDown2(node.left, k - 1, blocker);
        printKLevelsDown2(node.right, k - 1, blocker);
    }

    /////////////
    public static void printKNodesFar(Node node, int data, int k) {
        ArrayList<Node> n2rpath = nodeToRootPath2(node, data);
        for(int i = 0; i < n2rpath.size(); i++){
            printKLevelsDown2(n2rpath.get(i), k - i, i > 0? n2rpath.get(i - 1): null);
        }
    }

    /////////////
    public static void preOrder(Node node){
        if(node == null){
            return;
        }
        
        System.out.print(node.data + "->");
        preOrder(node.left);
        preOrder(node.right);
    }
  
    /////////////
    public static void inOrder(Node node){
        if(node == null){
            return;
        }
        
        inOrder(node.left);
        System.out.print(node.data + "->");
        inOrder(node.right);
    }
  
    /////////////
    public static void postOrder(Node node){
        if(node == null){
            return;
        }

        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.data + "->");
    }

    /////////////
    static class TPair {
        Node node;
        int state;
        
        TPair(Node node, int state){
            this.node = node;
            this.state = state;
        }
    }

    public static void iterativePrePostInTraversal(Node node) {
        // write your code here
        Stack<TPair> stack = new Stack<>();
        TPair rootp = new TPair(node, 1);
        stack.push(rootp);
        
        String pre = "";
        String in = "";
        String post = "";
        
        while(stack.size() > 0){
            TPair top = stack.peek();
            
            if(top.state == 1){
                // pre = pre, left
                pre += top.node.data + " ";
                if(top.node.left != null){
                    TPair leftp = new TPair(top.node.left, 1);
                    stack.push(leftp);
                }
            } else if(top.state == 2){
                // in = in, right
                in += top.node.data + " ";
                if(top.node.right != null){
                    TPair rightp = new TPair(top.node.right, 1);
                    stack.push(rightp);
                }
            } else {
                // post = post, pop
                post += top.node.data + " ";
                stack.pop();
            }
            
            top.state++;
        }
        
        System.out.println(pre);
        System.out.println(in);
        System.out.println(post);
    }

    /////////////
    public static Node createLeftCloneTree(Node node){
        if(node == null){
            return null;
        }
    
        Node left = createLeftCloneTree(node.left);
        Node right = createLeftCloneTree(node.right);
        
        Node newNode = new Node(node.data, left, null);
        node.left = newNode;

        return node;
    }

    /////////////
    public static Node transBackFromLeftClonedTree(Node node){
        if(node == null){
            return null;
        }
        
        Node left = transBackFromLeftClonedTree(node.left.left);
        Node right = transBackFromLeftClonedTree(node.right);
        node.left = left;
        
        return node;
    }

    /////////////
    public static Node removeLeaves(Node node){
        if(node == null) return null;
        if(node.left == null && node.right == null){
            return null;
        }

        node.left = removeLeaves(node.left);
        node .right = removeLeaves(node.right);

        return node;
    }

    /////////////
    public static void printSingleChildNodes(Node node, Node parent){
        if(node == null){
            return;    
        }
        
        if(parent != null && parent.right == node && parent.left == null){
            System.out.println(node.data);
        } else if(parent != null && parent.left == node && parent.right == null){
            System.out.println(node.data);
        }
        
        printSingleChildNodes(node.left, node);
        printSingleChildNodes(node.right, node);
    }

    /////////////
    public static void pathToLeafFromRoot(Node node, String path, int sum, int lo, int hi){
        if(node == null){
            return;
        }
        
        if(node.left == null && node.right == null){
            sum += node.data;
            
            if(sum >= lo && sum <= hi){
                System.out.println(path + node.data);
            }
            return;
        }
        
        pathToLeafFromRoot(node.left, path + node.data + " ", sum + node.data, lo, hi);
        pathToLeafFromRoot(node.right, path + node.data + " ", sum + node.data, lo, hi);
    }

    /////////////
    static int treetilt = 0;
    public static int tilt(Node node){
        if(node == null){
            return 0;
        }
        
        int ls = tilt(node.left);
        int rs = tilt(node.right);
        int ts = ls + rs + node.data;
        
        int nodetilt = Math.abs(ls - rs);
        treetilt += nodetilt;
        
        return ts;
    }
  
    static class TTPair {
        int sum = 0;
        int tiltsum = 0;
    }
    
    public static TTPair tilt2(Node node){
        if(node == null){
            TTPair bp = new TTPair();
            bp.sum = 0;
            bp.tiltsum = 0;
            return bp;
        }
        
        TTPair lp = tilt2(node.left);
        TTPair rp = tilt2(node.right);
        
        TTPair mp = new TTPair();
        mp.sum = lp.sum + rp.sum + node.data;
        
        int nodetilt = Math.abs(lp.sum - rp.sum);
        
        mp.tiltsum = lp.tiltsum + rp.tiltsum + nodetilt;
        
        return mp;
    }

    /////////////
    static boolean treeIsBal = true;
    public static int IsBalanced(Node node){
        if(node == null){
            return -1;
        }
        
        int lh = IsBalanced(node.left);
        int rh = IsBalanced(node.right);
        int ht = Math.max(lh, rh) + 1;
        
        boolean nodeIsBal = Math.abs(lh - rh) <= 1;
        if(nodeIsBal == false){
            treeIsBal = false;
        }
        
        return ht;
    }
    
    static class BalPair {
        int ht = -1;
        boolean isBal = true;
    }
    
    public static BalPair IsBalanced2(Node node){
        if(node == null){
            BalPair bp = new BalPair();
            return bp;
        }
        
        BalPair lp = IsBalanced2(node.left);
        BalPair rp = IsBalanced2(node.right);
        
        BalPair mp = new BalPair();
        mp.ht = Math.max(lp.ht, rp.ht) + 1;
        
        boolean nodeIsBal = Math.abs(lp.ht - rp.ht) <= 1;
        mp.isBal = (lp.isBal == true) && (rp.isBal == true) && (nodeIsBal == true);  //lp.isbal == true -> implies left k sare nodes bal h
        
        
        return mp;
    }

    /////////////
    static class BSTTriplet {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        boolean isBST = true;
    }
  
    static BSTTriplet isBST(Node node){
        if(node == null){
            return new BSTTriplet();
        }
        
        BSTTriplet lt = isBST(node.left);
        BSTTriplet rt = isBST(node.right);
        
        BSTTriplet mt = new BSTTriplet();
        mt.min = Math.min(node.data, Math.min(lt.min, rt.min));
        mt.max = Math.max(node.data, Math.max(lt.max, rt.max));
        
        boolean nibst = node.data > lt.max && node.data < rt.min;
        mt.isBST = (lt.isBST == true) && (rt.isBST == true) && (nibst == true);
        
        return mt;
    }

    /////////////
    static class LARGESTBST {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        boolean isBST = true;
        Node lbstnode = null;
        int lbstsize = 0;
    }
    
    static LARGESTBST largestBstSubtree(Node node){
        if(node == null){
            return new LARGESTBST();
        }
        
        LARGESTBST lt = largestBstSubtree(node.left);
        LARGESTBST rt = largestBstSubtree(node.right);
        
        LARGESTBST mt = new LARGESTBST();
        mt.min = Math.min(node.data, Math.min(lt.min, rt.min));
        mt.max = Math.max(node.data, Math.max(lt.max, rt.max));
        
        boolean nibst = node.data > lt.max && node.data < rt.min;
        mt.isBST = (lt.isBST == true) && (rt.isBST == true) && (nibst == true);
        
        if(mt.isBST == true){
            mt.lbstnode = node;
            mt.lbstsize = lt.lbstsize + rt.lbstsize + 1;
        } else if(lt.lbstsize > rt.lbstsize){
            mt.lbstnode = lt.lbstnode;
            mt.lbstsize = lt.lbstsize;
        } else {
            mt.lbstnode = rt.lbstnode;
            mt.lbstsize = rt.lbstsize;
        }
        
        return mt;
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
        // levelOrder2(root);
        // levelOrder3(root);
        // levelOrder4(root);

        // System.out.println(find(root, 30));
        // System.out.println(nodeToRootPath(root, 30));

        // printKLevelsDown(root, 2);
        // printKNodesFar(root, 37, 1);

        // preOrder(root);
        // System.out.println(".");
        // inOrder(root);
        // System.out.println(".");
        // postOrder(root);
        // System.out.println(".");
        // iterativePrePostInTraversal(root);

        // root = createLeftCloneTree(root);
        // display(root);
        // System.out.println();
        // root = transBackFromLeftClonedTree(root);
        // display(root);

        // root = removeLeaves(root);
        // display(root);

        // printSingleChildNodes(root, null);

        // pathToLeafFromRoot(root, "", 0, 150, 250);

        // tilt(root);
        // System.out.println(treetilt);
        
        // TTPair ap = tilt2(root);
        // System.out.println(ap.tiltsum);

        // IsBalanced(root);
        // System.out.println(treeIsBal);

        // BalPair bp = IsBalanced2(root);
        // System.out.println(bp.isBal);

        // BSTTriplet trip = isBST(root);
        // System.out.println(trip.isBST);

        LARGESTBST bt = largestBstSubtree(root);
        System.out.println(bt.lbstnode.data + "@" + bt.lbstsize);


    }
}