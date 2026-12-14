import java.util.*;

//---------------------------------------01_Oct_2022-----------------------------------------------------------------------------

public class LL{

    /////////////////Copy List with Random Pointer
    public static Node copyRandomList(Node head) {
        if(head == null) return null;

        //Insert Clones
        Node prev = head;
        Node curr = prev.next;

        while(prev != null){
            Node next = null;
            if(curr != null){
                next = curr.next;
            }

            Node temp = new Node(prev.val);
            prev.next = temp;
            temp.next = curr;

            prev = curr;
            curr = next;
        }

        //Set Randoms
        Node temp = head;
        while(temp != null){
            if(temp.random != null){
                temp.next.random = temp.random.next;
            }
            temp = temp.next.next;
        }

        //Extract Clones
        Node res = head.next;
        temp = head;
        while(temp.next != null){
            Node next = temp.next;
            temp.next = temp.next.next;
            temp = next;
        }

        return res;
    }

    /////////////////Split a Circular Linked List into two halves
    void splitList(circular_LinkedList list){
        //DO NOT REMOVE THESE 3 LINES
        Node head=list.head;
        Node head1=null;
        Node head2=null;
        
        //Modify these head1 and head2 here, head is the starting point of our original linked list. 

        //Base Case   
        if(head == null) return;
        else if(head.next == head){
            head1 = head;
            head2 = null;
            return;
        }
        
        Node fast = head;
        Node slow = head;
        
        while(fast.next != head && fast.next.next != head){
            fast = fast.next.next;
            slow = slow.next;
        }
        
        head1 = head;
        head2 = slow.next;
        slow.next = head1;
        
        if(fast.next == head){
            //odd list
            fast.next = head2;
        }else {
            //even list (fast.next.next == head)
            fast.next.next = head2;
        }
        
        //DO NOT REMOVE THESE 2 LINES
        list.head1=head1;
        list.head2=head2;
	}

    /////////////////LRU Cache
    class LRUCache {

        class Node {
            int key;
            int value;
            Node next;
            Node prev;
        }

        void remove(Node node) {
            Node m1 = node.prev;
            Node p1 = node.next;

            m1.next = p1;
            p1.prev = m1;
        }

        void addFirst(Node node){
            Node m1 = head;
            Node p1 = head.next;

            node.prev = m1;
            node.next = p1;

            m1.next = node;
            p1.prev = node;
        }

        HashMap<Integer, Node> map;
        int cap;
        Node head;
        Node tail;

        public LRUCache(int capacity) {
            map = new HashMap<>();
            cap = capacity;

            head = new Node();
            tail = new Node();
            head.next = tail;
            tail.prev = head;
        }
        
        public int get(int key) {
            if(map.containsKey(key) == false){
                return -1;
            } else {
                Node node = map.get(key);

                remove(node);
                addFirst(node);
                
                return node.value;
            }
        }
        
        public void put(int key, int value) {
            if(map.containsKey(key) == false){
                if(map.size() == cap){
                    map.remove(tail.prev.key);
                    remove(tail.prev);
                }

                Node node = new Node();
                node.key = key;
                node.value = value;

                addFirst(node);
                map.put(key,node);
            } else {
                Node node = map.get(key);

                remove(node);
                addFirst(node);

                node.value = value;
            }
        }
    }

    /////////////////LFU Cache 


//---------------------------------------03_Oct_2022-----------------------------------------------------------------------------
    /////////////////Odd Even Linked List
    public ListNode oddEvenList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        
        //heads of odd and even list
        ListNode oddH = head;
        ListNode evenH = head.next;
        
        //for traversing odd and even list
        ListNode odd = oddH;
        ListNode even = evenH;
        ListNode temp = head.next.next;
        
        oddH.next = null;
        evenH.next = null;
        
        int counter = 1;
        while(temp != null){
            ListNode next = temp.next;
            
            temp.next = null;
            if(counter % 2 == 1){
                odd.next = temp;
                odd = temp;
            } else {
                even.next = temp;
                even = temp;
            }
            
            counter++;
            temp = next;
        }
        
        odd.next = evenH;
        return oddH;
    }

    /////////////////Reorder List
    public void reorderList(ListNode head) {
        if(head == null || head.next == null){
            return;
        }
        
        left = head;
        helper(head);
    }
    
    ListNode left;
    boolean work = true;
    void helper(ListNode right){
        if(right == null){
            return;
        }
        
        helper(right.next);

        if(work == true){
            if(left == right || left.next == right){
                right.next = null;
                work = false;
            } else {  
                ListNode next = left.next;

                left.next = right;
                right.next = next;

                left = next;
            }
        } 
    }

    /////////////////Reverse Linked List (data recursive)
    public ListNode reverseList(ListNode head) {
        left = head;
        helper(head);  
        return head;
    }
    
    boolean work = true;
    ListNode left;
    void helper(ListNode right){
        if(right == null){
            return;
        }
        helper(right.next);
        
        if(work){
            if(left == right || left.next == right){
                work = false;
            } 
            
            int temp = left.val;
            left.val = right.val;
            right.val = temp;
            
            left = left.next;
        }
        
    }

    /////////////////Reverse Linked List (pointer recursive)
    public ListNode reverseList(ListNode head) {
        if(head == null){
            return null;
        }
        
        helper(head);
        head.next = null;
        return nhead;
    }
    
    ListNode nhead;
    void helper(ListNode node){
        if(node.next == null){
            nhead = node;
            return;
        }
        
        helper(node.next);
        node.next.next = node;
    }

    //---------------------------------------06_Oct_2022-----------------------------------------------------------------------------
    /////////////////Add Two Numbers
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode head = null;
        ListNode tail = null;
        int carry = 0;
        
        while(l1 != null || l2 != null || carry != 0){
            int res = carry;

            if(l1 != null){
                res += l1.val;
                l1 = l1.next;
            }
            if(l2 != null){
                res += l2.val;
                l2 = l2.next;
            }
            
            int data = res % 10;
            carry = res / 10;
            
            if(head == null){
                head = tail = new ListNode(data);
            } else {
                tail.next = new ListNode(data);
                tail = tail.next;
            }
        }
        
        return head;
    }

    /////////////////Subtraction in Linked List
    static int getSize(Node node){
        int sz = 0;
        
        while(node != null){
            node = node.next;
            sz++;
        }
        
        return sz;
    }
    
    static Node padWithZeroes(Node node, int pad){
        for(int i = 1; i <= pad; i++){
            Node temp = new Node(0);
            temp.next = node;
            node = temp;
        }
        
        return node;
    }
    
    static Node stripLeadingZeroes(Node node){
        while(node != null){
            if(node.data == 0){
                node = node.next;
            } else {
                break;
            }
        }
        
        if(node != null){
            return node;
        } else {
            return new Node(0);
        }
    }
    
    static Node subLinkedList(Node l1, Node l2){
        l1 = stripLeadingZeroes(l1);
        l2 = stripLeadingZeroes(l2);
        
        int s1 = getSize(l1);
        int s2 = getSize(l2);
        
        Node shead = l1;
        Node lhead = l2;
        
        if(s1 < s2){
            shead = l1;
            lhead = l2;
            
            shead = padWithZeroes(shead, s2 - s1);
        } else if(s1 > s2){
            shead = l2;
            lhead = l1;   
            
            shead = padWithZeroes(shead, s1 - s2);
        } else {
           Node t1 = l1;
           Node t2 = l2;
           
           while(t1 != null){
               if(t1.data < t2.data){
                    shead = l1;
                    lhead = l2;    
                    break;
               } else if(t1.data > t2.data) {
                    shead = l2;
                    lhead = l1; 
                    break;
               }
               
               t1 = t1.next;
               t2 = t2.next;
           }
        }
        
        borrow = false;
        Node node = helper(lhead, shead);
        return stripLeadingZeroes(node);
    }
    
    static boolean borrow = false;
    static Node helper(Node n1, Node n2){
        if(n1 == null){
            return null;
        }
        
        Node next = helper(n1.next, n2.next);
        
        int d1 = n1.data;
        int d2 = n2.data;
        
        if(borrow){
            d1--;
            borrow = false;
        }
        
        if(d1 < d2){
            borrow = true;
            d1 += 10;
        }
        
        int d = d1 - d2;
        Node node = new Node(d);
        node.next = next;
        
        return node;
    }

    /////////////////Intersection of Two Linked Lists 
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int sa = getSize(headA);
        int sb = getSize(headB);
        int gap = sa - sb;
        
        if(gap >= 0){
            for(int i = 0; i < gap; i++){
                headA = headA.next;
            }
        } else {
            gap = Math.abs(gap);
            for(int i = 0; i < gap; i++){
                headB = headB.next;
            }
        }
        
        while(headA != headB){
            headA = headA.next;
            headB = headB.next;
        }
        
        return headA;
    }
    
    int getSize(ListNode temp){
        int sz = 0;
        
        while(temp != null){
            sz++;
            temp = temp.next;
        }
        
        return sz;
    }

    /////////////////Linked List Cycle
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        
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
        ListNode slow = head;
        ListNode fast = head;
        
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            
            if(fast == slow){
                fast = head;
                while(fast != slow){
                    fast = fast.next;
                    slow = slow.next;
                }
                
                return fast;
            }
        }
        
        return null;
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