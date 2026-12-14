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

    //////////////Level Order LineWise Using Pair Approach
    static class LOPair {
        Node node;
        int vl;

        LOPair(Node node, int vl){
            this.node = node;
            this.vl = vl;
        }
    }

    public static void levelOrderLW(Node node) {
        Queue<LOPair> queue = new LinkedList<>();
        queue.add(new LOPair(node, 1));
        int cl = 1;

        while(queue.size() > 0){
            LOPair pair = queue.remove();

            if(pair.vl > cl){
                System.out.println();
                cl = pair.vl;
            }

            System.out.print(pair.node.data + " ");

            if(pair.node.left != null){
                LOPair leftPair = new LOPair(pair.node.left, pair.vl + 1);
                queue.add(leftPair);
            }

            if(pair.node.right != null){
                LOPair rightPair = new LOPair(pair.node.right, pair.vl + 1);
                queue.add(rightPair);
            }
        }
    }

    //////////////verticalTraversal
    static class VPair implements Comparable<VPair> {
        Node node;
        int w;
        int d;

        VPair(Node node, int w, int d){
            this.node = node;
            this.w = w;
            this.d = d;
        }

        // this - other means increasing
        // other - this means decreasing
        public int compareTo(VPair other){
            if(this.d == other.d){
                return this.node.data - other.node.data;   // if depth is same then comparison on the base of data
            } else {
                return this.d - other.d;  // if depth is not same then comparison on the base of depth
            }
        }
    }

    public static List<List<Integer>> verticalTraversal(Node root) {
        Queue<VPair> queue = new LinkedList<>();
        queue.add(new VPair(root, 0, 1));

        int lmw = 0;
        int rmw = 0;
        
        HashMap<Integer, ArrayList<VPair>> map = new HashMap<>();
        while(queue.size() > 0){
            VPair temp = queue.remove();

            if(temp.w < lmw){
                lmw = temp.w;
            }

            if(temp.w > rmw){
                rmw = temp.w;
            }

            if(map.containsKey(temp.w) == false){
                map.put(temp.w, new ArrayList<>());
                map.get(temp.w).add(temp);
            } else {
                map.get(temp.w).add(temp); 
            }

            if(temp.node.left != null){
                queue.add(new VPair(temp.node.left, temp.w - 1, temp.d + 1));
            }

            if(temp.node.right != null){
                queue.add(new VPair(temp.node.right, temp.w + 1, temp.d + 1));
            }
        }

        List<List<Integer>> res = new ArrayList<>();
        for(int w = lmw; w <= rmw; w++){
            ArrayList<Integer> list = new ArrayList<>();
            ArrayList<VPair> unsortedList = map.get(w);
            Collections.sort(unsortedList);

            for(VPair temp: unsortedList){
                list.add(temp.node.data);
            }


            res.add(list);
        }
        return res;
    }

    //////////////Diagonal Traversal
    static int md = 0;
    static void traversal(Node root, int diag, HashMap<Integer, ArrayList<Integer>> map){
        if(root == null){
            return;
        }

        if(diag > md){
            md = diag;
        }

        if(map.containsKey(diag) == false){
            map.put(diag, new ArrayList<>());
            map.get(diag).add(root.data);
        } else {
            map.get(diag).add(root.data);
        }

        traversal(root.left, diag + 1, map);
        traversal(root.right, diag, map);
    }
     
    static ArrayList<Integer> diagonal(Node root)
    {
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        traversal(root, 0, map);

        ArrayList<Integer> total = new ArrayList<>();
        for(int d = 0; d <= md; d++){
            ArrayList<Integer> list = map.get(d);
            if(list == null){
                continue;
            }
            for(int item: list){
                total.add(item);
            }
        }

        return total;
    }


    //////////////Boundary Traversal
    static void leftWall(Node node, ArrayList<Integer> list){
        if(node == null){
            return;
        }
        
        if(node.left != null || node.right != null){
            list.add(node.data);
        }
        
        if(node.left != null){
            leftWall(node.left, list);
        } else if(node.right != null){
            leftWall(node.right, list);
        }
    }
    
    static void leaves(Node node, ArrayList<Integer> list){
        if(node == null){
            return;
        }      
        
        leaves(node.left, list);
        
        if(node.left == null && node.right == null){
            list.add(node.data);
        }
        
        leaves(node.right, list);
    }
    
    static void rightWall(Node node, ArrayList<Integer> list){
        if(node == null){
            return;
        }
        
        if(node.right != null){
            rightWall(node.right, list);
        } else if(node.left != null){
            rightWall(node.left, list);
        }
        
        if(node.left != null || node.right != null){
            list.add(node.data);
        }
    }
    
	static ArrayList <Integer> boundary(Node node)
	{
	    ArrayList<Integer> list = new ArrayList<>();
	    
	    if(node.left == null && node.right == null){
	        list.add(node.data);
	    } else {
	        list.add(node.data);
    	    leftWall(node.left, list);
    	    leaves(node, list);
    	    rightWall(node.right, list);
	    }
	    
	    return list;
	}

    public static void main(String[] args){
        Integer arr[] = {50,25,12,null,null,37,30,null,null,null,75,62,null,70,null,null,87,null,null};
        Node root = construct(arr);

        levelOrderLW(root);
        // System.out.println(verticalTraversal(root));
        // System.out.println(diagonal(root));
        // System.out.println(boundary(root));
        
    }
}