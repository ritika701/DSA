import java.util.*;
public class Trees{
    
    /////////////CONSTRUCT A BT(USING PAIR AND NODE CLASS)
    public static class Node {
        int data;
        Node left;
        Node right;
    
        Node(){
        
        }

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

        Node(int data, Node left, Node right) {
            this.data = data;
            this.left = left;
            this.right = right;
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

    /////////////Sum of Distances in Tree
    public static int[] sumOfDistancesInTree(int n, int[][] edges) {
        ArrayList<Integer>[] graph = new ArrayList[n];
        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        for(int i = 0; i < edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];

            graph[u].add(v);
            graph[v].add(u);
        }

        int[] nodes = new int[n];
        int[] res = new int[n];
        helper1(graph, nodes, res, 0, -1);
        helper2(graph, nodes, res, 0, -1);

        return res;   
    }

    public static void helper1(ArrayList<Integer>[] graph, int[] nodes, int[] res, int src, int par){
        for(int nbr: graph[src]){
            if(nbr != par){
                helper1(graph, nodes, res, nbr, src);
                nodes[src] += nodes[nbr];
                res[src] += nodes[nbr] + res[nbr];
            }
        }

        nodes[src]++;
    }

    public static void helper2(ArrayList<Integer>[] graph, int[] nodes, int[] res, int src, int par){
        for(int nbr: graph[src]){
            if(nbr != par){
                res[nbr] = res[src] + (nodes.length - nodes[nbr]) - (nodes[nbr]);
                helper2(graph, nodes, res, nbr, src);
            }
        }
    }
    

    /////////////Construct Full Binary Tree from given preorder and postorder traversals
     public static Node constructFromPrePost(int[] preorder, int[] postorder) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < postorder.length; i++){
            map.put(postorder[i], i);
        }    

        Node root = helper(preorder, postorder, map, 0, preorder.length - 1, 0, postorder.length - 1);
        return root;
    }

    public static Node helper(int[] pre, int[] post, HashMap<Integer, Integer> map, int prelo, int prehi, int postlo, int posthi){
        if(prelo > prehi || postlo > posthi){
            return null;
        }

        Node node = new Node(pre[prelo]);

        if(prelo + 1 <= prehi){
            int sidx = map.get(pre[prelo + 1]);
            int lhs = sidx - postlo + 1;

            node.left = helper(pre, post, map, prelo + 1, prelo + lhs, postlo, sidx);
            node.right = helper(pre, post, map, prelo + lhs + 1, prehi, sidx + 1, posthi - 1);
        }

        return node;
    }

    /////////////How to convert ArrayList<ArrayList<Integer>> to ArrayList<Integer>  , Both method have same complexity
    // ArrayList<ArrayList<Integer> src = ..;

    // //Method 1
    // ArrayList<Integer> res = new ArrayList<>();
    // for(int i = 0; i < src.size(); i++){
    //     for(int j=0; j < res.get(i).size(); j++){
    //         res.add(res.get(i).get(j));
    //     }
    // }

    // //Method 2
    // ArrayList<Integer> res = new ArrayList<>();
    // for(int i = 0; i < src.size(); i++){
    //     res.addAll(src.get(i));
    // }

    public static void main(String[] args){
        Integer arr[] = {50,25,12,null,null,37,null,null,75,62,null,null,87,null,null}; 
        Node root = construct(arr);
       
        // System.out.println(Arrays.toString(sumOfDistancesInTree(6, new int[][] {{0,1},{0,2},{2,3},{2,4},{2,5}})));

        display(constructFromPrePost(new int[]{50,25,12,37,75,62,87}, new int[]{12,37,25,62,87,75,50}));
    }
}