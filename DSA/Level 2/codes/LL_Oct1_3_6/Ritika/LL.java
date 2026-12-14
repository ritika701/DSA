import java.util.*;

//---------------------------------------01_Oct_2022-----------------------------------------------------------------------------
public class LL{
 
    /////////////////Copy List with Random Pointer
    public static Node copyRandomList(Node head) {
        if(head == null) return head;
        Node prev = head;
        Node curr = head.next;

        while(prev != null){
            Node node = new Node(prev.val);
            prev.next = node;
            node.next = curr;

            prev = curr;
            if(curr != null){
                curr = curr.next;
            }
        }

        Node temp = head;
        while(temp != null){
            if(temp.random != null){
                temp.next.random = temp.random.next;
            }
            temp = temp.next.next;
        }

        Node nhead = head.next;
        temp = head;
        while(temp.next != null){
            Node next = temp.next;
            temp.next = temp.next.next;
            temp = next;
        }

        return nhead;
    }

    /////////////////Split a Circular Linked List into two halves (method 1)
    void splitList(circular_LinkedList list){
        //DO NOT REMOVE THESE 3 LINES
        Node head=list.head;
        Node head1=null;
        Node head2=null;
        
        if(head == null) return;
        else if(head.next == head){
            head1 = head;
            head2 = null;
            return;
        }
        
        //Modify these head1 and head2 here, head is the starting point of our original linked list.    
        Node temp = head;
        int size = 1;
        
        while(temp.next != head){
            temp = temp.next;
            size++;
        }
        
        double m = (double)size / 2;
        int mid = (int) Math.ceil(m);
        
        
        head1 = head;
        temp = head;
        for(int i = 0; i < mid - 1; i++){
                temp = temp.next;
        }
        
        head2 = temp.next;
        temp.next = head1;
        
        
        temp = head2;
        while(temp.next != head){
            temp = temp.next;
        }
        // or
        // for(int i = mid; i < size - 1; i++){
        //     temp = temp.next;
        // }
        
        temp.next = head2;
            
        //DO NOT REMOVE THESE 2 LINES
        list.head1=head1;
        list.head2=head2;
    }

    /////////////////Split a Circular Linked List into two halves (method 2)
    int traverse(Node head, Node temp){
        int size = 1;
        while(temp.next != head){
            size++;
            temp = temp.next;
        }
        // System.out.println(size);
        return size;
    }
    
    // Function  to split a circular LinkedList
    void splitList(circular_LinkedList list){
        //DO NOT REMOVE THESE 3 LINES
        Node head=list.head;
        Node head1=null;
        Node head2=null;
        
        //Modify these head1 and head2 here, head is the starting point of our original linked list. 
        if(head == null) return;
        if(head.next == head){
            list.head1 = head;
            list.head2 = null;
            return;
        }
        
        int size = traverse(head, head);
        
        Node temp = head;
        head1 = head;
        if(size % 2 == 0){
            for(int i = 0; i < size/2 - 1; i++){
                temp = temp.next; 
            }
        }else{
            for(int i = 0; i < size/2; i++){
                temp = temp.next; 
            }
        }
        
        head2 = temp.next;
        temp.next = head1;
        temp = head2;
        while(temp.next != head){
            temp = temp.next;
        }
        temp.next = head2;

        //DO NOT REMOVE THESE 2 LINES
        list.head1=head1;
        list.head2=head2;
    }

    /////////////////LRU Cache 
    // 18/22 test cases passed in Lc -> TLE
    // 332/342 test cases passed in Gfg -> TLE
    class LRUCache {
        class Node{
            int key;
            int value;
            Node next;

            Node(int key, int value, Node next){
                this.key = key;
                this.value = value;
                this.next = next;
            }
        }

        LinkedList<Node> list;
        int cap;

        public LRUCache(int capacity) {
            list = new LinkedList<>();
            cap = capacity;
        }
        
        public int get(int key) {
            boolean flag = false;
        
        //if not exist return -1
        //if exist -> 1. remove key 2. add key in the end of LL 3. return value coreesponding to key
        Node node = null;
            for(int i = 0; i < list.size(); i++){
                Node temp = list.get(i);
                if(temp.key == key){
                    flag = true;
                    node = temp;
                    list.remove(i);
                    break;
                }
            }
            

            if(flag == false){
                return -1;
            }else{
                int res = node.value;
                list.add(node);
                return res;
            }
        }
        
        public void put(int key, int value) {
            //if key exist then update
            for(int i = 0; i < list.size(); i++){
                Node temp = list.get(i);
                if(temp.key == key){
                    list.remove(i);
                    list.add(new Node(key,value,null));
                    return;
                }
            }

            //If list.size < cap then add key in the end of LL
            if(list.size() < cap){
                list.add(new Node(key, value, null));
            }else{
            //If cap is full then remove first(least frequent used and add key in the end of LL )
                list.removeFirst();
                list.add(new Node(key,value,null));
            }
        }
    }

//---------------------------------------03_Oct_2022-----------------------------------------------------------------------------
    /////////////////Odd Even Linked List
    public ListNode oddEvenList(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode odd = head;
        ListNode even = head.next;
        ListNode temp = head;

        while(temp.next != null){
            ListNode next = temp.next;
            temp.next = temp.next.next;
            temp = next;
        }

        temp = odd;
        while(temp.next != null){
            temp = temp.next;
        }

        temp.next = even;

        return odd;
    }

    /////////////////Reorder List (method 1 -> using size)
    int size = 0;
    ListNode left = null;
    
    public void reorderList(ListNode head) {
        if(head == null || head.next == null) return;
        left = head;
        ListNode right = head;

        helper(right,1);
    }

    
    void helper(ListNode right, int fold){
        if(right == null) return;
        size++;
        
        
        helper(right.next, fold + 1);
        
        int mid = size / 2;
        if(fold > mid){
            ListNode next = left.next;
            left.next = right;
            right.next = next;
            left = next;

            if(fold == mid + 1){
                right.next = null;
            }
        }
    }

    /////////////////Reorder List (method 2 -> using boolean var)
    ListNode left = null;
    boolean flag = true;
    public void reorderList(ListNode head) {
        if(head == null || head.next == null) return;
        left = head;
        reorderHelper(head);
    }

    public void reorderHelper(ListNode right){
        if(right == null) return;

        reorderHelper(right.next);

        if(flag == true){
            if(left.next == right || left == right){
                right.next = null;
                flag = false;
            } else {
                ListNode next = left.next;
                left.next = right;
                right.next = next;
                left = next;
            }
        }
    }

    /////////////////Reorder List (method 3)
     ListNode getMid(ListNode head){
        ListNode fast = head;
        ListNode slow = head;

        while(fast.next != null && fast.next.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }

        return slow;
    }

    ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;

        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev; 
            prev = curr;
            curr = next;
        }

        head = prev;
        return head;
    }

    public void reorderList(ListNode head) {
        ListNode mid = getMid(head);
        ListNode shead = mid.next;
        mid.next = null;

        shead = reverse(shead);

        ListNode temp1 = head;
        ListNode temp2 = shead;

        while(temp1 != null && temp2 != null){
            ListNode next1 = temp1.next;
            ListNode next2 = temp2.next;

            temp1.next = temp2;
            temp1 = next1;

            temp2.next = temp1;
            temp2 = next2;
        }
    }

    /////////////////Reverse Linked List (data recursive) (method 1 -> using size)
    ListNode left = null;
    int size = 0;
    public ListNode reverseList(ListNode head) {
        if(head == null || head.next == null) return head;
        
        left = head;
        helperFun(head,1);
        return head;
    }  

    void helperFun(ListNode right, int fold){
        if(right == null) return;
        size++;
        
        
        helperFun(right.next, fold + 1);
        
        int mid = size / 2;
        if(fold > mid){
            int val = left.val;
            left.val = right.val;
            right.val = val;
            left = left.next;
        }
    }

    /////////////////Reverse Linked List (data recursive) (method 2 -> using boolean var)
    ListNode left;
    boolean work = true;
    public ListNode reverseList(ListNode head) {
        if(head == null || head.next == null) return head;
        left = head;
        reverseHelper(head);
        return head;
    }

    public void reverseHelper(ListNode right){
        if(right == null) return;

        reverseHelper(right.next);

        if(work == true){
            // System.out.println(left.val + " " + right.val);
            if(left == right || left.next == right) {
                int temp = left.val;
                left.val = right.val;
                right.val = temp;
                left = left.next;
                work = false;
            } else {
                int temp = left.val;
                left.val = right.val;
                right.val = temp;
                left = left.next;
            }
        }
    }

    /////////////////Reverse Linked List (pointer recursive)
    ListNode nhead;
    public ListNode reverseList(ListNode head) {
        if(head == null || head.next == null) return head;

        reverseHelper(head);
        head.next = null;
        head = nhead;
        return head;
    }

    public void reverseHelper(ListNode node){
        if(node.next == null){
            nhead = node;
            return;
        }

        reverseHelper(node.next);

        node.next.next = node;
    }

    //---------------------------------------06_Oct_2022-----------------------------------------------------------------------------
    /////////////////Add Two Numbers
    ListNode head;
    ListNode temp;
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode node = new ListNode();
        int data = l1.val + l2.val;
        String sdata = data + "";
        int carry = 0;

        if(sdata.length() == 1) {
            node.val = data;
            carry = 0;
        }else{
            node.val = sdata.charAt(1) - '0';
            carry = sdata.charAt(0) - '0';
        }
        
        head = node;
        temp = node;

        addNum(l1.next, l2.next, carry);

        return head;
    }

    void addNum(ListNode l1, ListNode l2, int c){
        if(l1 == null && l2 == null && c == 0) return;
        
        int data = 0;
        if(l1 == null && l2 != null){
            data = l2.val + c;
            l2 = l2.next;
        }else if(l2 == null && l1 != null){
            data = l1.val + c;
            l1 = l1.next;
        }else if(l1 == null && l2 == null){
            data = c;
        }else {
            data = l1.val + l2.val + c;
            l1 = l1.next;
            l2 = l2.next;
        }

        ListNode node = new ListNode();
        String sdata = data + "";
        int carry = 0;

        if(sdata.length() == 1) {
            node.val = data;
            carry = 0;
        }else{
            node.val = sdata.charAt(1) - '0';
            carry = sdata.charAt(0) - '0';
        }

        temp.next = node;
        temp = node;

        addNum(l1, l2, carry);
    } 

    /////////////////Intersection of Two Linked Lists 
    int size(ListNode temp){
        int size = 0;

        while(temp != null){
            temp = temp.next;
            size++;
        }

        return size;
    }

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int sizeA = size(headA);
        int sizeB = size(headB);

        int diff = Math.abs(sizeA - sizeB);

        ListNode pA = headA;
        ListNode pB = headB;

        if(sizeA > sizeB){
            for(int i = 0; i < diff; i++){
                pA = pA.next;
            }
        }else{
            for(int i = 0; i < diff; i++){
                pB = pB.next;
            }
        }

        while(pA != pB){
            pA = pA.next;
            pB = pB.next;   
        }

        return pA;
    }

    /////////////////Intersection of Two Linked Lists (wrong solution with failed test case)
    // Failed Test Case
    // 1
    // [1]
    // [1]
    // 0
    // 0
    int size(ListNode temp){
        int size = 0;

        while(temp != null){
            temp = temp.next;
            size++;
        }

        return size;
    }

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int sizeA = size(headA);
        int sizeB = size(headB);

        int diff = Math.abs(sizeA - sizeB);

        ListNode pA = headA;
        ListNode pB = headB;

        if(sizeA > sizeB){
            for(int i = 0; i < diff; i++){
                pA = pA.next;
            }
        }else{
            for(int i = 0; i < diff; i++){
                pB = pB.next;
            }
        }

        while(pA != pB){
            pA = pA.next;
            pB = pB.next;   
        }

        return pA;
    }

    /////////////////Linked List Cycle
    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;

        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;

            if(fast == slow){
                return true;
            }
        }

        return false;
    }

    /////////////////Linked List Cycle II
    public ListNode detectCycle(ListNode head) {
        if(head == null) return head;
        ListNode fast = head;
        ListNode slow = head;
        boolean isCycle = false;

        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;

            if(fast == slow){
                isCycle = true;
                break;
            }
        }

        if(isCycle == false){
            return null;
        }else{
            fast = head;

            while(slow != fast){
                fast = fast.next;
                slow = slow.next;
            }
            return fast;
        }
    }

    /////////////////Find length of Loop (by me)
    static int countNodesinLoop(Node head){
        if(head == null) return 0;
        Node fast = head;
        Node slow = head;
        boolean isCycle = false;
        int size = 1;

        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;

            if(fast == slow){
                isCycle = true;
                break;
            }
        }

        if(isCycle == false){
            return 0;
        }else{
            fast = head;

            while(slow != fast){
                fast = fast.next;
                slow = slow.next;
            }
            
            Node temp = fast;
            
            while(temp.next != fast){
                size++;
                temp = temp.next;
            }

            return size;
        }
    }


    public static void main(String[] args){
        
    }
}