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

    /////////////recursive - pre, in, post
    public static void pre(Node node){
        if(node == null) return;

        System.out.print(node.data + " ");
        pre(node.left);
        pre(node.right);
    }

    public static void in(Node node){
        if(node == null) return;

        in(node.left);
        System.out.print(node.data + " ");
        in(node.right);
    }

    public static void post(Node node){
        if(node == null) return;

        post(node.left);
        post(node.right);
        System.out.print(node.data + " ");
    }


    /////////////
    public static List<Integer> inorderTraversal_Morris(Node root) {
        List<Integer> retVal = new ArrayList<>();
        
        Node curr = root;
        
        while(curr != null){
            if(curr.left == null){
                retVal.add(curr.data);
                curr = curr.right;
            } else {
                Node iop = curr.left;
                while(iop.right != null && iop.right != curr){
                    iop = iop.right;
                }
                
                if(iop.right == null){
                    iop.right = curr; // making the thread
                    curr = curr.left;
                } else {
                    iop.right = null;  //breaking the thread   
                    retVal.add(curr.data);
                    curr = curr.right;
                }
            }
        }
        
        return retVal;
    }

    /////////////
    public static List<Integer> preorderTraversal_Morris(Node root) {
        List<Integer> retVal = new ArrayList<>();
        
        Node curr = root;
        
        while(curr != null){
            if(curr.left == null){
                retVal.add(curr.data);
                curr = curr.right;
            } else {
                Node iop = curr.left;
                while(iop.right != null && iop.right != curr){
                    iop = iop.right;
                }
                
                if(iop.right == null){
                    retVal.add(curr.data);   // In pre order we are printing when node is visited first time

                    iop.right = curr; // making the thread
                    curr = curr.left;
                } else {
                    iop.right = null;
                    curr = curr.right;
                }
            }
        }
        
        return retVal;
    }

    /////////////
    public static void recoverTree(Node root) {
        Node prev = null;
        Node curr = root;
        Node n1 = null;
        Node n2 = null;
        
        while(curr != null){
            if(curr.left == null){
                if(prev != null){
                    if(curr.data < prev.data){
                        if(n1 == null){   // inplace of print
                            n1 = prev;
                            n2 = curr;
                        }else{
                            n2 = curr;
                        }
                    }    
                }
                
                prev = curr;
                curr = curr.right;
            } else {
                Node iop = curr.left;
                while(iop.right != null && iop.right != curr){
                    iop = iop.right;
                }
                
                if(iop.right == null){
                    iop.right = curr; // making the thread
                    curr = curr.left;
                } else {
                    if(prev != null){
                        if(curr.data < prev.data){   // inplace of print
                            if(n1 == null){
                                n1 = prev;
                                n2 = curr;
                            }else{
                                n2 = curr;
                            }
                            
                        }    
                    }
                    
                    prev = curr;
                    iop.right = null;
                    curr = curr.right;
                }
            }
        }
        
        int temp = n1.data;
        n1.data = n2.data;
        n2.data = temp;
    }

    /////////////
    public static Node inorderSuccessor_method1_byMorrisTraversal(Node root,Node x) {
        ///actual address of node x is passed (work in gfg)
        // Node curr = root;
        // Node prev = null;
        // Node succ = null;
            
        // while(curr != null){
        //     if(curr.left == null){
        //         if(prev == x){
        //             return curr;
        //         }
        //         prev = curr;

        //         curr = curr.right;
        //     } else {
        //         Node iop = curr.left;
        //         while(iop.right != null && iop.right != curr){
        //             iop = iop.right;
        //         }
                
        //         if(iop.right == null){
        //             iop.right = curr; // making the thread
        //             curr = curr.left;
        //         } else {
        //             // print

        //             if(prev == x){
        //                 return curr;
        //             }
        //             prev = curr;
        //             iop.right = null;
        //             curr = curr.right;
        //         }
        //     }   
        // }
        // return succ;

        ///actual address of node x  is not passed so compared data instead of address , x.data == prev.data instead of x == prev
        Node curr = root;
        Node prev = null;
        Node succ = null;
            
        while(curr != null){
            if(curr.left == null){
                if(prev != null && prev.data == x.data){   // to avoid null pointer exception we writr prev != null (which didn't need when address is passed)
                    return curr;
                }
                prev = curr;

                curr = curr.right;
            } else {
                Node iop = curr.left;
                while(iop.right != null && iop.right != curr){
                    iop = iop.right;
                }
                
                if(iop.right == null){
                    iop.right = curr; // making the thread
                    curr = curr.left;
                } else {
                    // print

                    if(prev != null && prev.data == x.data){
                        return curr;
                    }
                    prev = curr;
                    iop.right = null;
                    curr = curr.right;
                }
            }
        }
        return succ;
    }


    /////////////
    public static Node inorderSuccessor_method2(Node root,Node x){
        //actual address of node x is not passed so code wont give correct result
        Node succ = null;

        if(x.right != null){
            succ = x.right;
            while(succ.left != null){
                succ = succ.left;
            }
            return succ;
        }

        while(root != null){
            if(x.data > root.data){
                root = root.right;
            }else if(x.data < root.data){
                succ = root;
                root = root.left;
            }else{
                break;
            }
        }

        return succ;
    }


    public static void main(String[] args){
        Integer arr[] = {50,25,12,null,null,37,30,null,null,null,75,62,null,70,null,null,87,null,null}; 
        Node root = construct(arr);
        // display(root); 

        // pre(root);
        // System.out.println();
        // in(root);
        // System.out.println();
        // post(root);
        
        // System.out.println(inorderTraversal_Morris(root));
        // System.out.println(preorderTraversal_Morris(root));

        // display(root); 
        // recoverTree(root); //tc - Integer arr[] = {50,70,12,null,null,37,30,null,null,null,75,62,null,25,null,null,87,null,null}; 70 and 25 is swapped
        // System.out.println("--------------");
        // display(root); 

        
        
        // Node res = inorderSuccessor_method1_byMorrisTraversal(root,new Node(62,null,null)); ///actual address of node x is not passed so compared data instead of address , x.data == prev.data instead of x == prev 
        // System.out.println(res.data);

        //actual address of node x is not passed so code wont give correct result
        // Node res = inorderSuccessor_method2(root,new Node(62,null,null)); 
        // System.out.println(res.data);


        

    }
}