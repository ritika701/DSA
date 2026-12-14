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
    static ArrayList <Integer> levelOrder(Node node){
        ArrayList<Integer> al = new ArrayList<>();
        ArrayDeque<Node> que = new ArrayDeque<>();
        que.add(node);
        
        while(que.size() > 0){
            // r p a
            Node rem = que.remove();
            
            al.add(rem.data);
            
            if(rem.left != null) que.add(rem.left);
            if(rem.right != null) que.add(rem.right);
        }
        
        return al;
    }

    /////////////
    static ArrayList<ArrayList<Integer>> levelOrderLW(Node node){
        ArrayList<ArrayList<Integer>> li = new ArrayList<>();
        Queue<Node> queue = new LinkedList<>();
        queue.add(node);
        queue.add(null);
        
        ArrayList<Integer> al = new ArrayList<>();

        while(queue.size() > 0){
            Node temp = queue.remove();

            if(temp != null){
                al.add(temp.data);

                if(temp.left != null){
                    queue.add(temp.left);
                }

                if(temp.right != null){
                    queue.add(temp.right);
                }
            } else {
                
                li.add(al);
                al = new ArrayList<>();
                
                if(queue.size() > 0){
                    queue.add(null);
                }
            }
        }
        return li;
    }

    public static void main(String[] args){
        Integer arr[] = {50,25,12,null,null,37,30,null,null,null,75,62,null,70,null,null,87,null,null};

        Node root = construct(arr);
        // display(root);

        // System.out.println(levelOrder(root));
        // System.out.println(levelOrderLW(root));



    }
}