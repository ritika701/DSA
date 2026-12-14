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
    public static void levelOrder(Node node) {
        ArrayDeque<Node> queue = new ArrayDeque<>();
        queue.add(node);

        while(queue.size() > 0){
            Node temp = queue.remove();
            System.out.print(temp.data + " ");

            if(temp.left != null){
                queue.add(temp.left);
            }

            if(temp.right != null){
                queue.add(temp.right);
            }
        }
    }

    /////////////
    public static void levelOrderLW(Node node) {
        Queue<Node> queue = new LinkedList<>();
        queue.add(node);
        queue.add(null);

        while(queue.size() > 0){
            Node temp = queue.remove();

            if(temp != null){
                System.out.print(temp.data + " ");

                if(temp.left != null){
                    queue.add(temp.left);
                }

                if(temp.right != null){
                    queue.add(temp.right);
                }
            } else {
                System.out.println();

                if(queue.size() > 0){
                    queue.add(null);
                }
            }
        }
    }

    /////////////
    public static void reverseLevelOrderSir(Node node){
        Queue<Node> queue = new LinkedList<>();
        queue.add(node);
        queue.add(null);
        
        Stack<String> st = new Stack<>();
        String res = "";

        while(queue.size() > 0){
            Node temp = queue.remove();
            
            if(temp != null){
                res += temp.data + " ";

                if(temp.left != null){
                    queue.add(temp.left);
                }

                if(temp.right != null){
                    queue.add(temp.right);
                }
            }else{
                st.push(res + "\n");
                res = "";
                if(queue.size() > 0){
                    queue.add(temp);
                }
            }
        }

        while(st.size() > 0){
            res = st.pop();
            System.out.println(res);  //print with 2 \n
        }
    }

    /////////////
    public static ArrayList<Integer> reverseLevelOrderGfgM1(Node node){
        ArrayList<Integer> ret = new ArrayList<>();

        Queue<Node> queue = new LinkedList<>();
        queue.add(node);
        
        Stack<Integer> st = new Stack<>();
       
        while(queue.size() > 0){
            Node temp = queue.remove();
            st.push(temp.data);
            
            if(temp.right != null){
                queue.add(temp.right);
            }
              
            if(temp.left != null){
                queue.add(temp.left);
            }
        }

        while(st.size() > 0){
           int val = st.pop();
            ret.add(val);
        }

        return ret;
    }

    /////////////
    public static ArrayList<Integer> reverseLevelOrderGfgM2(Node node){
        ArrayList<Integer> ret = new ArrayList<>();

        Queue<Node> queue = new LinkedList<>();
        queue.add(node);
       
        while(queue.size() > 0){
            Node temp = queue.remove();
            ret.add(temp.data);
            
            if(temp.right != null){
                queue.add(temp.right);
            }
              
            if(temp.left != null){
                queue.add(temp.left);
            }
        }

        Collections.reverse(ret);

        return ret;
    }

    /////////////(hw)
    public static List<List<Integer>> reverseLevelOrderLc(Node node){
        if(node == null) return new ArrayList<>();
        List<List<Integer>> li = new ArrayList<>();
        Stack<ArrayList<Integer>> st = new Stack<>();
        Queue<Node> que = new LinkedList<>();
        que.add(node);
        que.add(null);
        
        ArrayList<Integer> al = new ArrayList<>();
        while(que.size() > 0){
            Node rem = que.remove();
            
            if(rem != null){
                al.add(rem.data);
                
                if(rem.left != null){
                    que.add(rem.left);
                }
                
                if(rem.right != null){
                    que.add(rem.right);
                }
                
                
            }else{
                st.push(al);
                al = new ArrayList<>();
                if(que.size() > 0) que.add(rem);
            }
        }
        
        while(st.size() > 0){
            li.add(st.pop());
        }
        
        return li;
    }

    /////////////
    public static ArrayList<Integer> leftView(Node node){
        ArrayList<Integer> retVal = new ArrayList<>();
        
        if(node == null){
            return retVal;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(node);

        while(queue.size() > 0){
            int lsize = queue.size();

            for(int i = 0; i < lsize; i++){
                Node temp = queue.remove();

                if(i == 0){
                    retVal.add(temp.data);
                }

                if(temp.left != null){
                    queue.add(temp.left);
                }

                if(temp.right != null){
                    queue.add(temp.right);
                }
            }
        }
        return retVal;
    }

    /////////////
    public static ArrayList<Integer> rightView(Node node) {
        ArrayList<Integer> retVal = new ArrayList<>();
      
        if(node == null){
            return retVal;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(node);

        while(queue.size() > 0){
            int lsize = queue.size();

            for(int i = 0; i < lsize; i++){
                Node temp = queue.remove();

                if(i == lsize-1){
                    retVal.add(temp.data);
                }

                if(temp.left != null){
                    queue.add(temp.left);
                }

                if(temp.right != null){
                    queue.add(temp.right);
                }
            }
        }
        return retVal;
    }

    /////////////
    public static int findBottomLeftValue(Node root) {
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        int ans = -1;

        while(queue.size() > 0){
            int lsize = queue.size();

            for(int i = 0; i < lsize; i++){
                Node temp = queue.remove();

                if(i == 0){
                    ans = temp.data;
                }

                if(temp.left != null){
                    queue.add(temp.left);
                }

                if(temp.right != null){
                    queue.add(temp.right);
                }
            }
        }
        return ans;
    }

    /////////////
    static class Pair2 {
        Node node;
        int horiz = 0;  //i think it should be vertical
    }
    
    static ArrayList<Integer> topView(Node root){
        ArrayList<Integer> retVal = new ArrayList<>();
        
        HashMap<Integer, Node> map = new HashMap<>();
        
        int lv = 0;
        int rv = 0;
        
        Queue<Pair2> queue = new LinkedList<>();
        Pair2 p = new Pair2();
        p.node = root;
        p.horiz = 0;
        
        queue.add(p);
        
        while(queue.size() > 0){
            Pair2 temp = queue.remove();
            
            if(temp.horiz < lv){
                lv = temp.horiz;
            }
            
            if(temp.horiz > rv){
                rv = temp.horiz;
            }
            
            if(map.containsKey(temp.horiz) == false){
                map.put(temp.horiz, temp.node);
            }
            
            if(temp.node.left != null){
                Pair2 lp = new Pair2();
                lp.node = temp.node.left;
                lp.horiz = temp.horiz - 1;
                
                queue.add(lp);
            }
            
            if(temp.node.right != null){
                Pair2 rp = new Pair2();
                rp.node = temp.node.right;
                rp.horiz = temp.horiz + 1;
                
                queue.add(rp);                
            }
        }
        
        for(int i = lv; i <= rv; i++){
            retVal.add(map.get(i).data);
        }
        
        return retVal;
    }

    /////////////
    static ArrayList<Integer> bottomView(Node root){
        ArrayList<Integer> retVal = new ArrayList<>();
        
        HashMap<Integer, Node> map = new HashMap<>();
        
        int lv = 0;
        int rv = 0;
        
        Queue<Pair2> queue = new LinkedList<>();
        Pair2 p = new Pair2();
        p.node = root;
        p.horiz = 0;
        
        queue.add(p);
        
        while(queue.size() > 0){
            Pair2 temp = queue.remove();
            
            if(temp.horiz < lv){
                lv = temp.horiz;
            }
            
            if(temp.horiz > rv){
                rv = temp.horiz;
            }
            
            map.put(temp.horiz, temp.node);
            
            
            if(temp.node.left != null){
                Pair2 lp = new Pair2();
                lp.node = temp.node.left;
                lp.horiz = temp.horiz - 1;
                
                queue.add(lp);
            }
            
            if(temp.node.right != null){
                Pair2 rp = new Pair2();
                rp.node = temp.node.right;
                rp.horiz = temp.horiz + 1;
                
                queue.add(rp);                
            }
        }
        
        for(int i = lv; i <= rv; i++){
            retVal.add(map.get(i).data);
        }
        
        return retVal;
    }


    public static void main(String[] args){
        Integer arr[] = {50,25,12,null,null,37,30,null,null,null,75,62,null,70,null,null,87,null,null};

        Node root = construct(arr);
        // display(root);

        // levelOrder(root);
        // levelOrderLW(root);
        // reverseLevelOrderSir(root);
        // System.out.println(reverseLevelOrderGfgM1(root));
        // System.out.println(reverseLevelOrderGfgM2(root));
        // System.out.println(reverseLevelOrderLc(root));
        // System.out.println(leftView(root));
        // System.out.println(rightView(root));
        // System.out.println(findBottomLeftValue(root));
        // System.out.println(topView(root)); 
        // System.out.println(bottomView(root));

    }
}