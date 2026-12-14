import java.util.*;

public class GenericTree_Ritika {
    public static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();

        Node(int data){
            this.data = data;
        }
    }

    // public static void display(Node node){
    //     for(Node child : node.children){
    //         System.out.println(child.data);
    //         display(child);
    //     }
    // }

    ///////////
    public static Node construct(int[] arr){
        Stack<Node> st = new Stack<>();
        Node node = new Node(arr[0]);
        st.push(node);
        Node root = node;

        for(int i=1;i<arr.length;i++){
            if(arr[i]==-1){
                Node temp = st.pop();
                if(st.size()>0){
                    st.peek().children.add(temp);
                }else{
                    //root
                }
            }else{
                st.push(new Node(arr[i]));
            }
        }
        return root;
    }

    ///////////
    public static void levelOrder(Node root){
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);

        while(queue.size()>0){
            //rpa
            Node temp = queue.remove();
            System.out.print(temp.data+ " ");

            for(Node child : temp.children){
                queue.add(child);
            }
        }

        System.out.println(".");
    }

    ///////////
    public static void levelOrderLinewise(Node root){
        Queue<Node> mq = new ArrayDeque<>();
        Queue<Node> cq = new ArrayDeque<>();

        mq.add(root);

        while(mq.size()>0){
            //rpa
            Node temp = mq.remove();
            System.out.print(temp.data+ " ");

            for(Node child : temp.children){
                cq.add(child);
            }

            if(mq.size()==0){
                mq = cq;
                cq = new ArrayDeque<>();
                System.out.println(".");
            }
        }  
    }

    ///////////
    public static void levelOrderZigZag(Node root){
        Stack<Node> ms = new Stack<>();
        Stack<Node> cs = new Stack<>();
        int level = 1;
        ms.add(root);

        while(ms.size()>0){
            Node temp = ms.pop();
            System.out.print(temp.data + " ");
            if(level%2 == 0){
                //level is even
                for(int i=temp.children.size()-1;i>=0;i--){
                    cs.push(temp.children.get(i));
                }
            }else{
                //level is odd
                for(Node child : temp.children){
                    cs.push(child);
                }
            }

            if(ms.size()==0){
                ms = cs;
                cs = new Stack<>();
                System.out.println();
            }
        }

        System.out.println(".");
    }

    public static int size(Node node){
        int s = 0;
        for(Node child : node.children){
            s +=  size(child);
        }
        return s+1;
    }

    public static int sum(Node node){
        int s = 0;
        for(Node child : node.children){
            s += sum(child);
        }
        return s + node.data;
    }

    public static int max(Node node){
        int omax = Integer.MIN_VALUE;
        for(Node child : node.children){
            int m = max(child);
            omax = Math.max(omax,m);
        }
        return Math.max(omax,node.data);
    }

    public static int height(Node node){
        int oht = -1;
        for(Node child : node.children){
            int ht = height(child);
            oht = Math.max(ht,oht);
        }
        return oht+1;
    }

    public static void traversals(Node node){

        //node pre
        System.out.println("Node Pre " + node.data );

        for(Node child : node.children){
            //edge pre
            System.out.println("Edge Pre " + node.data + "--" + child.data);

            traversals(child);

            //edge post
            System.out.println("Edge Post " + node.data + "--" + child.data);
        }

        //node post
        System.out.println("Node Post " + node.data );

    } 

    public static void serialize(Node node,ArrayList<Integer> list){

        list.add(node.data); //node pre
        for(Node child : node.children){
            serialize(child,list);
        }
        list.add(-1); //node post
    }

    public static void mirror(Node node){
 
        for(Node child : node.children){
            mirror(child);
        }
        reverse(node);
        
    }

    public static void reverse(Node node){
        int i = 0;
        int j = node.children.size()-1;
        while(i<j){
              Node temp1 = node.children.get(i);
              Node temp2 = node.children.get(j);

              node.children.set(i,temp2);
              node.children.set(j,temp1);

              j--;
              i++;
        }
    }

    public static void removeLeaves(Node node){ 
        for(int i=node.children.size()-1;i>=0;i--){
            if(node.children.get(i).children.size() == 0){
                node.children.remove(i); 
            }else{
                removeLeaves(node.children.get(i)); 
            }
        }
    }



    public static void linearize(Node root){  //linearize and linearize efficient is left
        ArrayList<Integer> list = new ArrayList<>();
      
        serialize(root, list);

        //System.out.println(list);
        Stack<Node> st = new Stack<>();
       
        root = null;
        //levelOrderLinewise(root);

        for(int i=0;i<list.size();i++){
            
            if(list.get(i) != -1){
                Node node = new Node(list.get(i));

                if(st.size()==0){
                    root = node;
                }else{
                    //System.out.println(st.peek().data);
                    st.peek().children.add(node);
                }
                st.push(node);
            }
        }

        levelOrderLinewise(root); //changed here but not in main - reason ? doubt support
    }

    public static boolean find(Node node,int val){
        if(node.data == val){
            return true;
        }

        for(Node child : node.children){
            boolean isFind = find(child,val);
            if(isFind == true){
                return true;
            }
        }

        return false;
    }

     public static ArrayList<Integer> nodeToRootPath(Node node, int data){
        // write your code here
        if(node.data == data){
            ArrayList<Integer> bal = new ArrayList<>();
            bal.add(node.data);
            return bal;
        }

        for(Node child : node.children){
            ArrayList<Integer> al =  nodeToRootPath(child,data);
            if(al.size() > 0){
                al.add(node.data);
                return al;
            }
        }

        return new ArrayList<>();
    }

    public static int lca(Node node, int d1, int d2) {
        ArrayList<Integer> al1 = nodeToRootPath(node,d1);
        ArrayList<Integer> al2 = nodeToRootPath(node,d2);
        System.out.println(al1);
        System.out.println(al2);
      
        int i = al1.size()-1;
        int j = al2.size()-1;

        while(i>=0 && j>=0){  // do || will be right ?
            if(i == 0 || j == 0){
                if(al1.get(i) == al2.get(j)){
                    return al1.get(i);
                }else{
                    return al1.get(i+1);
                }
            }else if(al1.get(i) == al2.get(j)){
                i--;
                j--;
            }else{
                return al1.get(i+1); 
            }
        }
        
        return -1;
    }

    public static int distanceBetweenNodes(Node node, int d1, int d2){
        ArrayList<Integer> al1 = nodeToRootPath(node,d1);
        ArrayList<Integer> al2 = nodeToRootPath(node,d2);
        System.out.println(al1);
        System.out.println(al2);
      
        int i = al1.size()-1;
        int j = al2.size()-1;

        while(i>=0 && j>=0){
            if(al1.get(i) == al2.get(j)){
                System.out.println(i + " " + j);
                i--;
                j--;
            }else{
                break;
            }
        }
        i++;
        j++;
        return i+j;
    } 

    public static boolean areSimilar(Node n1, Node n2) {
        if(n1.children.size() != n2.children.size()){
            return false;
        }
        
        for(int i = 0; i < n1.children.size(); i++){
            Node c1 = n1.children.get(i);
            Node c2 = n2.children.get(i);
            
            if(areSimilar(c1, c2) == false){
                return false;
            }
        }
        
        return true;
    }

    public static boolean areMirror(Node n1, Node n2) {
        mirror(n2);
        return areSimilar(n1,n2);    
    }

    public static boolean IsSymmetric(Node node) {
        return areMirror(node, node);
    }
    
    static int sum = 0;
    static int max = Integer.MIN_VALUE;
    static int min = Integer.MAX_VALUE;
    static int height = -1;
  
    public static void multiSolver(Node node, int depth){
        // every node will come here
        sum += node.data;
        if(node.data > max){
            max = node.data;
        }
        if(node.data < min){
            min = node.data;
        } 
        if(depth > height){
            height = depth;
        }
        
        for(Node child: node.children){
            multiSolver(child, depth + 1);
        }
    }
  
    public static class HeapMover {
        int sum = 0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int height = -1;
    }
  
    public static void multiSolver2(Node node, int depth, HeapMover mover){
        // every node will come here
        mover.sum += node.data;
        if(node.data > mover.max){
            mover.max = node.data;
        }
        if(node.data < mover.min){
            mover.min = node.data;
        }
        if(depth > mover.height){
            mover.height = depth;
        }
        
        for(Node child: node.children){
            multiSolver2(child, depth + 1, mover);
        }
    }

    static int largest = Integer.MIN_VALUE;
    static int slargest = Integer.MIN_VALUE;
    public static void secondLargest(Node node){
        if(node.data >= largest){
            slargest = largest;
            largest = node.data;
        }else if(node.data > slargest){
            slargest = node.data;
        }

        for(Node child : node.children){
            secondLargest(child);
        }
    }

    static class MoverForSlargest {
        int largest = Integer.MIN_VALUE;
        int slargest = Integer.MIN_VALUE;
    }

    public static void slargest2(Node node, MoverForSlargest moverforslargest){
        if(node.data >= moverforslargest.largest){
            moverforslargest.slargest = moverforslargest.largest;
            moverforslargest.largest = node.data;
        }else if(node.data > moverforslargest.slargest){
            moverforslargest.slargest = node.data;
        }
        
        for(Node child : node.children){
            slargest2(child,moverforslargest);
        }
    }

    static int ceil = Integer.MAX_VALUE; // because it is a min (of the larger elements)
    static int floor = Integer.MIN_VALUE; // because it is a max (of the smaller elements)
    public static void ceilAndFloor1(Node node, int data){
        if(node.data > data && node.data < ceil){
            ceil = node.data;
        }

        if(node.data < data && node.data > floor){
            floor = node.data;
        }
        
        for(Node child : node.children){
            ceilAndFloor1(child,data);
        }
    }

    static class CFMover {
        int ceil = Integer.MAX_VALUE;
        int floor = Integer.MIN_VALUE;
    }
  
    public static void ceilAndFloor2(Node node, int data, CFMover cfmover){
        if(node.data > data && node.data < cfmover.ceil){
            cfmover.ceil = node.data;
        }

        if(node.data < data && node.data > cfmover.floor){
            cfmover.floor = node.data;
        }
        
        for(Node child : node.children){
            ceilAndFloor2(child,data,cfmover);
        }
    }

    public static int kthLargest1(Node node, int k){
        int kthLargest = Integer.MAX_VALUE;

        for(int i=1;i<=k;i++){
            ceilAndFloor1(node,kthLargest); 
            kthLargest = floor;
            floor = Integer.MIN_VALUE;
        }

        return kthLargest;
    }

    public static int kthLargest2(Node node, int k, CFMover cfmover2){
        int kthLargest = Integer.MAX_VALUE;

        for(int i=1;i<=k;i++){
            ceilAndFloor2(node,kthLargest,cfmover2); 
            kthLargest = cfmover2.floor;
            //cfmover2.floor = Integer.MIN_VALUE;            
        }

        return kthLargest;
    }

    static class Pair{
        int state;
        Node node;

        Pair(Node node, int state){
            this.node = node;
            this.state = state;
        }
    }

    public static void pre_Post_Itr(Node node){
        Stack<Pair> st = new Stack<>();
        String pre = "";
        String post = "";

        Pair pair = new Pair(node,-1);
        st.push(pair);


        while(st.size() > 0){
            Pair top = st.peek();
            if(top.state == -1){
                pre = pre + " " + top.node.data;
               top.state ++;
            }else if(top.state > -1 && top.state < top.node.children.size()){
                st.push(new Pair(top.node.children.get(top.state),-1));
                top.state ++;
            }else if(top.state == top.node.children.size()){
                post = post + " " + top.node.data;
                top.state ++;
            }else{
                st.pop();
            }
        }

        System.out.println("preorder  -> " + pre);
        System.out.println("postorder  -> " + post);
    }

    ///////////predecessorAndSuccessor using preorder traversal - no by sumeet sir
    static Node predecessor;
    static Node successor;
    static ArrayList<Node> al = new ArrayList<>();
    public static void predecessorAndSuccessor(Node node, int data) { 
        pre(node);
        for(int i=0;i<al.size();i++){
            if(al.get(i).data == data){
                if(i == 0){
                    predecessor = null;
                    successor = al.get(i+1);
                    break;
                }else if(i == al.size()-1){
                    predecessor = al.get(i-1);
                    successor = null;
                    break;
                }else{
                    predecessor = al.get(i-1);
                    successor = al.get(i+1);
                    break;
                }
            }
        }
    }

    public static void pre(Node node){
        al.add(node);
        for(Node child : node.children){
            pre(child);
        }
    }

    ///////////predecessorAndSuccessor by static variable(recursive)
    static int state = 0;
    static Node pre = null;
    static Node succ = null;
    public static void predecessorAndSuccessor_Rec(Node node, int data) {
        if(state == 0){
            if(node.data == data){
                state = 1;
            }else{
                pre = node;
            }
        }else if(state == 1){
            succ = node;
            state = 2;
        }
        
        for(Node child : node.children){
            predecessorAndSuccessor_Rec(child,data);
        }
    }

    ///////////predecessorAndSuccessor (iterative)
    public static void predecessorAndSuccessor_Itr(Node node, int data) {
        ///left
    }

    static Node msn = null;
    static int msum = Integer.MIN_VALUE;
    public static int nodeWithMaxSubtreeSum(Node node){
        int sum = node.data;

        for(Node child : node.children){
            int csum = nodeWithMaxSubtreeSum(child);
            sum += csum;
        }

        if(sum > msum){
            msum = sum;
            msn = node;
        }

        return sum;
    }

    public static void main(String[] args) {

        ///////////ANOTHER WAY TO CONSTRUCT TREE
        /*
        Node root = new Node(10);

        Node twenty = new Node(20);
        root.children.add(twenty);

        Node thirty = new Node(30);
        root.children.add(thirty);

        Node forty = new Node(40);
        root.children.add(forty);

        Node fifty = new Node(50);
        twenty.children.add(fifty);

        Node sixty = new Node(60);
        twenty.children.add(sixty);

        Node seventy = new Node(70);
        thirty.children.add(seventy);

        Node eighty = new Node(80);
        thirty.children.add(eighty);

        Node ninty = new Node(90);
        thirty.children.add(ninty);

        Node hundred = new Node(100);
        forty.children.add(hundred);

        Node hundredten = new Node(110);
        eighty.children.add(hundredten);

        Node hundredtwenty = new Node(120);
        eighty.children.add(hundredtwenty);
        */

        int[] arr = {10, 20, 50, -1, 60, -1, -1, 30, 70, -1, 80, 110, -1, 120, -1, -1, 90, -1, -1, 40, 100, -1, -1, -1};
        Node root = construct(arr);

        // ArrayList<Integer> list = new ArrayList<>();
        // serialize(root, list);
        // System.out.println(list);

        //levelOrder(root);
        //levelOrderLinewise(root);
        //levelOrderZigZag(root);

        // System.out.println("size -> "+size(root));
        // System.out.println("sum -> "+sum(root));
        // System.out.println("max -> "+max(root));
        // System.out.println("height -> "+height(root));

        //mirror(root);

        //removeLeaves(root);
        //levelOrderLinewise(root);

        //linearize(root);
        //levelOrderLinewise(root);

        //System.out.println(find(root,120));
        // System.out.println(nodeToRootPath(root,120));
        //System.out.println(lca(root,120,80));
        //System.out.println(distanceBetweenNodes(root,20,120));

        // multiSolver(root,0);
        // System.out.println(sum + " " + max + " " + min + " " + height);
        // HeapMover mover = new HeapMover();
        // multiSolver2(root,0,mover);
        // System.out.println(mover.sum + " " + mover.max + " " + mover.min + " " + mover.height);

        // secondLargest(root);
        // System.out.println(largest + " " + slargest);
        // MoverForSlargest moverforslargest = new MoverForSlargest();
        // slargest2(root, moverforslargest);
        // System.out.println(moverforslargest.largest + " " + moverforslargest.slargest);

        // ceilAndFloor1(root, 75);
        // System.out.println("Ceil = " + ceil);
        // System.out.println("Floor = " + floor);
        // CFMover cfmover = new CFMover();
        // ceilAndFloor2(root,75,cfmover);
        // System.out.println("Ceil = " + cfmover.ceil);
        // System.out.println("Floor = " + cfmover.floor);

        // System.out.println(kthLargest1(root,3));
        // CFMover cfmover2 = new CFMover();
        // System.out.println(kthLargest2(root,5,cfmover2));

        // pre_Post_Itr(root);

        // predecessor = null;
        // successor = null;
        // predecessorAndSuccessor(root, 90);
        // if(predecessor == null){
        //     System.out.println("Predecessor = Not found");
        // } else {
        //     System.out.println("Predecessor = " + predecessor.data);
        // }

        // if(successor == null){
        //     System.out.println("Successor = Not found");
        // } else {
        //     System.out.println("Successor = " + successor.data);
        // }

        // predecessorAndSuccessor_Rec(root,10);
        // if(pre == null){
        //     System.out.println("Predecessor = Not found");
        // } else {
        //     System.out.println("Predecessor = " + pre.data);
        // }

        // if(succ == null){
        //     System.out.println("Successor = Not found");
        // } else {
        //     System.out.println("Successor = " + succ.data);
        // }
        
        nodeWithMaxSubtreeSum(root);
        System.out.println(msn.data + "@" + msum);

    }
}
