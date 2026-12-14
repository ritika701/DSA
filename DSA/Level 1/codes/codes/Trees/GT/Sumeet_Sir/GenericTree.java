import java.util.*;

public class GenericTree {
    
    ///////////
    public static class Node {
        int data;
        ArrayList<Node> children = new ArrayList<>(); 

        Node(int data){
            this.data = data;
        }
    }

    ///////////
    public static void display(Node node) {
        String str = node.data + " -> ";
        for (Node child : node.children) {
            str += child.data + ", ";
        }
        str += ".";
        System.out.println(str);

        for (Node child : node.children) {
            display(child);
        }
    }

    ///////////
    public static void levelOrder(Node root){
        Queue<Node> queue = new ArrayDeque<Node>();
        queue.add(root);

        while(queue.size() > 0){
            // r,p,a
            Node temp = queue.remove();
            System.out.print(temp.data + " ");
            for(Node child: temp.children){
                queue.add(child);
            }
        }

        System.out.println(".");
    }

    ///////////
    public static void levelOrderLinewise(Node root){
        Queue<Node> queue = new ArrayDeque<Node>();
        Queue<Node> cqueue = new ArrayDeque<Node>();
        
        queue.add(root);
        while(queue.size() > 0){
            Node temp = queue.remove();
            System.out.print(temp.data + " ");
            for(Node child: temp.children){
                cqueue.add(child);
            }

            if(queue.size() == 0){
                queue = cqueue;
                cqueue = new ArrayDeque<>();
                System.out.println(".");
            }
        }
    }

    ///////////
    public static void levelOrderLinewiseZZ(Node root){
        Stack<Node> ms = new Stack<>();
        Stack<Node> cs = new Stack<>();

        ms.add(root);
        int level = 1;
        //rpa
        while(ms.size() > 0) {
            Node temp = ms.pop();
            System.out.print(temp.data + " ");

            if(level % 2 == 1){
                for(int i = 0; i < temp.children.size(); i++){
                    Node child = temp.children.get(i);
                    cs.push(child);
                }
            } else {
                for(int i = temp.children.size() - 1; i >= 0; i--){
                    Node child = temp.children.get(i);
                    cs.push(child);
                }
            }

            if(ms.size() == 0) {
                ms = cs;
                cs = new Stack<>();
                level++;
                System.out.println(".");
            }
        }
    }

    ///////////
    public static Node construct(int[] arr){
        // using the array, create the tree and return  root
        Node root = null;
        Stack<Node> stack = new Stack<>();

        for(int val: arr){
            if(val != -1){
                Node node = new Node(val);
                stack.push(node);
            } else {
                Node node = stack.pop();

                if(stack.size() > 0){
                    Node parent = stack.peek();
                    parent.children.add(node);
                } else {
                    root = node;
                }
            }
        }
        return root;
    }

    ///////////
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

    ///////////
    public static void serialize(Node node, ArrayList<Integer> list){
    // fill data like the array below
        list.add(node.data); //node pre
        for(Node child : node.children){
            serialize(child,list);
        }
        list.add(-1); //node post
    }

    ///////////
    public static void mirror(Node node){
        for(Node child : node.children){
            mirror(child);
        }
        Collections.reverse(node.children);
    }

    ///////////remove leaves
    public static void removeLeaves(Node node){ 
        //remove your own leaves
        for(int i=node.children.size()-1;i>=0;i--){
            Node child = node.children.get(i);

            if(child.children.size() == 0){
                node.children.remove(i);
            }
        }

        //request the children
        for(Node child : node.children){
            removeLeaves(child);
        }
    }

    ///////////remove leaves by using forward loop 
    public static void removeLeaves2(Node node){ 
        for(int i=0;i<node.children.size();i++){
            Node child = node.children.get(i);
            if(child.children.size() == 0){
                node.children.remove(i); 
                i--;
            }else{
                removeLeaves2(child); 
            }
        }
    }

    ///////////remove leaves by reverse euler -- by me
    public static void removeLeaves3(Node node){ 
        for(int i=node.children.size()-1;i>=0;i--){
            if(node.children.get(i).children.size() == 0){
                node.children.remove(i); 
            }else{
                removeLeaves3(node.children.get(i)); 
            }
        }
    }

    ///////////
    public static void linearize(Node node){
        for(Node child : node.children){
            linearize(child);
        }

        while(node.children.size() > 1){
            Node last = node.children.remove(node.children.size()-1);
            Node slast = node.children.get(node.children.size()-1);
            Node sLastKiTail = getTail(slast);
            sLastKiTail.children.add(last);
        }
    }

    public static Node getTail(Node node){
        while(node.children.size()>0){
            node = node.children.get(0);
        }
        return node;
    }

    ///////////
    public static Node linearizeEfficient(Node node){
        // linearizes and returns the tail
        if(node.children.size() == 0){
            return node;
        }

        Node lastChild = node.children.get(node.children.size() - 1);
        Node lastKiTail = linearizeEfficient(lastChild);
        
        while(node.children.size() > 1){
            Node slastChild = node.children.get(node.children.size() - 2);
            Node slastKiTail = linearizeEfficient(slastChild);
            slastKiTail.children.add(lastChild);

            node.children.remove(node.children.size() - 1);
            lastChild = slastChild;
        }

        return lastKiTail;
    }

    ///////////
    public static boolean find(Node node, int data){
        if(node.data == data){
            return true;
        }

        for(Node child: node.children){
            boolean fic = find(child, data);
            if(fic == true){
                return true;
            }
        }

        return false;
    }

    ///////////
    public static ArrayList<Integer> nodeToRootPath(Node node, int data){
        if(node.data == data){
            ArrayList<Integer> bres = new ArrayList<>();
            bres.add(node.data);
            return bres;
        }

        for(Node child: node.children){
            ArrayList<Integer> nodeToChildPath = nodeToRootPath(child, data);
            if(nodeToChildPath.size() > 0){
                nodeToChildPath.add(node.data);
                return nodeToChildPath;
            }
        }

        return new ArrayList<>();
    }

    ///////////
    public static int lca(Node node, int d1, int d2) {
        ArrayList<Integer> path1 = nodeToRootPath(node, d1);
        ArrayList<Integer> path2 = nodeToRootPath(node, d2);
        int i = path1.size() - 1;
        int j = path2.size() - 1;

        while(i >= 0 && j >= 0){
            if(path1.get(i) == path2.get(j)){
                i--;
                j--;
            } else {
                break;
            }
        }

        int lca = path1.get(i + 1);
        return lca;
    }

    ///////////
    public static int distanceBetweenNodes(Node node, int d1, int d2){
        ArrayList<Integer> path1 = nodeToRootPath(node, d1);
        ArrayList<Integer> path2 = nodeToRootPath(node, d2);
        int i = path1.size() - 1;
        int j = path2.size() - 1;

        while(i >= 0 && j >= 0){
            if(path1.get(i) == path2.get(j)){
                i--;
                j--;
            } else {
                break;
            }
        }
        i++;
        j++;
        return i+j;
    }

    ///////////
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

    ///////////
    public static boolean areMirror(Node n1, Node n2) {
        if(n1.children.size() != n2.children.size()){
            return false;
        }
        
        for(int i = 0; i < n1.children.size(); i++){
            Node c1 = n1.children.get(i);
            Node c2 = n2.children.get(n2.children.size() - 1 - i);
            
            if(areMirror(c1, c2) == false){
                return false;
            }
        }
        
        return true;
    }

    ///////////
    public static boolean IsSymmetric(Node node) {
        return areMirror(node, node);
    }

    ///////////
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
    
    ///////////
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

    ///////////
    static int largest = Integer.MIN_VALUE;
    static int slargest = Integer.MIN_VALUE;
    public static void secondLargest(Node node){
        if(node.data >= largest){
            slargest = largest;
            largest = node.data;
        } else if(node.data > slargest){
            slargest = node.data;
        }

        for(Node child: node.children){
            secondLargest(child);
        }
    }

    ///////////
    static class MoverForSlargest {
        int largest = Integer.MIN_VALUE;
        int slargest = Integer.MIN_VALUE;
    }

    public static void slargest2(Node node, MoverForSlargest mover){
        if(node.data >= mover.largest){
            mover.slargest = mover.largest;
            mover.largest = node.data;
        } else if(node.data > mover.slargest){
            mover.slargest = node.data;
        }

        for(Node child: node.children){
            slargest2(child, mover);
        }
    }

    ///////////
    static int ceil = Integer.MAX_VALUE; // because it is a min (of the larger elements)
    static int floor = Integer.MIN_VALUE; // because it is a max (of the smaller elements)
    public static void ceilAndFloor1(Node node, int data){
        if(node.data > data){
            // valid for ceil
            if(node.data < ceil){
                ceil = node.data;
            }
        }

        if(node.data < data){
            // relevant for floor

            if(node.data > floor){
                floor = node.data;
            }
        }

        for(Node child: node.children){
            ceilAndFloor1(child, data);
        }
    }

    ///////////
    static class CFMover {
        int ceil = Integer.MAX_VALUE;
        int floor = Integer.MIN_VALUE;
    }
    
    public static void ceilAndFloor2(Node node, int data, CFMover cfmover){
        if(node.data > data){
            // valid for ceil
            if(node.data < cfmover.ceil){
                cfmover.ceil = node.data;
            }
        }

        if(node.data < data){
            // relevant for floor

            if(node.data > cfmover.floor){
                cfmover.floor = node.data;
            }
        }

        for(Node child: node.children){
            ceilAndFloor2(child, data, cfmover);
        }
    }

    ///////////
    public static void preorder(Node node){
        System.out.print(node.data + " ");
        for(Node child: node.children){
            preorder(child);
        }
    }

    ///////////
    static class Pair {
        int state;
        Node node;
    }

    public static void iterativeTraversals(Node root){
        String preorder = "";
        String postorder = "";
        Stack<Pair> stack = new Stack<>();
        
        Pair rootp = new Pair();
        rootp.state = -1;
        rootp.node = root;
        
        stack.push(rootp);

        while(stack.size() > 0){
            Pair peekp = stack.peek();
            
            if(peekp.state == -1){
                // pre
                preorder += peekp.node.data + " ";
                peekp.state++;
            } else if(peekp.state >= 0 && peekp.state < peekp.node.children.size()){
                // child
                Pair childp = new Pair();
                childp.state = -1;
                childp.node = peekp.node.children.get(peekp.state);
                stack.push(childp);
                
                peekp.state++;
            } else if(peekp.state == peekp.node.children.size()){
                // post
                postorder += peekp.node.data + " ";
                peekp.state++;
            } else {
                // pop
                stack.pop();
            }
        }
        System.out.println(preorder + ".");
        System.out.println(postorder + ".");
    }
    
    ///////////
    static int state = 0;
    static Node predecessor = null;
    static Node successor = null;
    public static void predecessorAndSuccessor(Node node, int data) {
        if(state == 0){
            if(node.data == data){
                state++;
            }else{
                predecessor = node;
            }
        }else if(state == 1){
            successor = node;
            state++;
        }
        
        for(Node child : node.children){
            predecessorAndSuccessor(child,data);
        }
    }

    ///////////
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

        ///////////1ST WAY TO CONSTRUCT TREE
        // Node root = new Node(10);

        // Node twenty = new Node(20);
        // root.children.add(twenty);

        // Node thirty = new Node(30);
        // root.children.add(thirty);

        // Node forty = new Node(40);
        // root.children.add(forty);

        // Node fifty = new Node(50);
        // twenty.children.add(fifty);

        // Node sixty = new Node(60);
        // twenty.children.add(sixty);

        // Node seventy = new Node(70);
        // thirty.children.add(seventy);

        // Node eighty = new Node(80);
        // thirty.children.add(eighty);

        // Node ninety = new Node(90);
        // thirty.children.add(ninety);

        // Node hundred = new Node(100);
        // forty.children.add(hundred);

        // Node hundredten = new Node(110);
        // eighty.children.add(hundredten);

        // Node hundredtwenty = new Node(120);
        // eighty.children.add(hundredtwenty);

        // display(root);

        // levelOrder(root);
        // levelOrderLinewise(root);
        // levelOrderLinewiseZZ(root);
        
        ///////////2ND WAY TO CONSTRUCT TREE
        int[] arr = {10, 20, 50, -1, 60, -1, -1, 30, 70, -1, 80, 110, -1, 120, -1, -1, 90, -1, -1, 40, 100, -1, -1, -1};
        Node root = construct(arr);

        int[] arr2 = {10, 20, 50, -1, 60, -1, -1, 30, 70, -1, 80, 120, -1, -1, 90, -1, -1, 40, 100, -1, -1, -1};
        Node root2 = construct(arr2);
        
        // display(root);

        // traversals(root);

        // ArrayList<Integer> list = new ArrayList<>();
        // serialize(root, list);
        // System.out.println(list);

        // mirror(root);
        // removeLeaves(root);
        // removeLeaves2(root);
        // removeLeaves3(root);
        // linearize(root);
        // linearizeEfficient(root);    
        // display(root);+

        // System.out.println(find(root,110));
        // System.out.println(nodeToRootPath(root,110));
        // System.out.println(lca(root,30,70));
        // System.out.println(distanceBetweenNodes(root,110,90));

        // System.out.println(areSimilar(root,root2));
        // System.out.println(areMirror(root,root));
        // System.out.println(IsSymmetric(root));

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

        ////kth largest through static variable
        // int k = 3;
        // int kthLargest = Integer.MAX_VALUE;
        // for(int i = 0; i < k; i++){
        //     ceilAndFloor1(root, kthLargest);
        //     kthLargest = floor;
        //     floor = Integer.MIN_VALUE; // this line is important
        // } 
        // System.out.println(k + "th Largest = " + kthLargest);
        ////kth largest through heap mover(class and objects)
        // int k = 3;
        // int kthLargest = Integer.MAX_VALUE;
        // for(int i = 0; i < k; i++){
        //     CFMover cfmover = new CFMover();
        //     ceilAndFloor2(root, kthLargest, cfmover);
        //     kthLargest = cfmover.floor;
        // }
        // System.out.println(k + "th Largest = " + kthLargest);
        
        // preorder(root);
        // System.out.println(".");
        // iterativeTraversals(root);
        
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

        // nodeWithMaxSubtreeSum(root);
        // System.out.println(msn.data + "@" + msum);


        /////////////////////DOUBT
        //kth largest multiple times through static variable
        // int k1 = 3;
        // int k1thLargest = Integer.MAX_VALUE;
        // for(int i = 0; i < k1; i++){
        //     ceilAndFloor1(root, k1thLargest);
        //     k1thLargest = floor;
        //     floor = Integer.MIN_VALUE; // this line is important
        // } 
        // System.out.println(k1 + "th Largest = " + k1thLargest);
        // int k2 = 4;
        // int k2thLargest = Integer.MAX_VALUE;
        // //? acc to sumeet sir we forget to reintialize floor here(but it is working fine without initialising because floor reset to -infinity in previous code(need to ask doubt support))
        // for(int i = 0; i < k2; i++){
        //     ceilAndFloor1(root, k2thLargest);
        //     k2thLargest = floor;
        //     floor = Integer.MIN_VALUE; // this line is important
        // } 
        // System.out.println(k2 + "th Largest = " + k2thLargest);
    }
}