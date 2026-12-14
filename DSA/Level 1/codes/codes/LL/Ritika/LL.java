public class LL {
    ////////////////////Nth node from end of linked list (GFG)
    int getNthFromLast(Node head, int n){	
    	if(head == null) return -1;
    	Node fast = head;
    	Node slow = fast;
    	
    	for(int i = 0; i < n-1; i++){
    	    
    	    fast = fast.next;
    	    
    	    if(fast == null){
    	        return -1;
    	    }
    	}
    	
    	while(fast.next != null){
    	    fast = fast.next;
    	    slow = slow.next;
    	}
    	
    	return slow.data;
    }

    ////////////////////Middle of the Linked List
    public ListNode middleNode(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;

        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }
        
        return slow;
    }

    ////////////////////Reverse a LL
	public ListNode reverseList(ListNode head) {
       ListNode curr = head;
        ListNode prev = null;

        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
        return head;
    }

    ////////////////////Merge Two Sorted Lists
	public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1 == null && list2 == null) return null;
        if(list1 == null) return list2;
        if(list2 == null) return list1;

        ListNode nlist = null;
        ListNode temp = null;

        while(list1 != null && list2 != null){
            if(list1.val <= list2.val){
                if(nlist == null){
                    nlist = list1;
                    temp = list1;
                    list1 = list1.next;
                }else{
                    temp.next = list1;
                    temp = temp.next;
                    list1 = list1.next;
                }

            }else{
                if(nlist == null){
                    nlist = list2;
                    temp = list2;
                    list2 = list2.next;
                }else{
                    temp.next = list2;
                    temp = temp.next;
                    list2 = list2.next;
                }
            }
        }

        if(list1 != null){
            temp.next = list1;
        }

        if(list2 != null){
            temp.next = list2;
        }

        return nlist;
    }

    ////////////////////Remove Duplicates from Sorted List
	public ListNode deleteDuplicates(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode temp = head;

        while(temp.next != null){
            if(temp.val == temp.next.val){
                temp.next = temp.next.next;
            }else{
                temp = temp.next;
            }
        }

        return head;
    }

    ////////////////////Segregate even and odd nodes in a Link List (GFG, using dummy node concept)
	Node divide(int N, Node head){
        // code here
        Node dummy1 = new Node(-1);
        Node dummy2 = new Node(-1);
        
        Node ehead = dummy1;
        Node ohead = dummy2;
        
        Node etemp = dummy1;
        Node otemp = dummy2;
        
        Node temp = head;
        
        while(temp != null){
            if(temp.data % 2 == 0){
                etemp.next = temp;
                etemp = etemp.next;
            }else{
                otemp.next = temp;
                otemp = otemp.next;
            }
            temp = temp.next;
        }
        
        etemp.next = null;
        otemp.next = null;
        
        ehead = dummy1.next;
        ohead = dummy2.next;
        
        if(ehead == null || ohead == null) return head;
        
        etemp.next = ohead;
        return ehead;
    }

    ////////////////////Segregate even and odd nodes in a Link List (GFG, not using dummy concept)
	Node divide(int N, Node head){
        // code here
        Node evenStart = null;
        Node evenEnd = null;
        Node oddStart = null;
        Node oddEnd = null;
        Node currentNode = head;
          
        while(currentNode != null) {
            int element = currentNode.data;
              
            if(element % 2 == 0) {
                  
                if(evenStart == null) {
                    evenStart = currentNode;
                    evenEnd = evenStart;
                } else {
                    evenEnd.next = currentNode;
                    evenEnd = evenEnd.next;
                }
                  
            } else {
                  
                if(oddStart == null) {
                    oddStart = currentNode;
                    oddEnd = oddStart;
                } else {
                    oddEnd.next = currentNode;
                    oddEnd = oddEnd.next;
                }
            }
            
            // Move head pointer one step in forward direction
            currentNode = currentNode.next;    
        }
          
          
        if(oddStart == null || evenStart == null) {
            return head;
        }
          
        evenEnd.next = oddStart;
        oddEnd.next = null;
        head=evenStart;
        
        return head;
    }

    ////////////////////Is LL A Palindrome(LC)
	ListNode left;
    boolean flag;
    public boolean isPalindrome(ListNode head) {
        flag = true;
        left = head;
        palindromeHelper(head);
        return flag;
    }

    void palindromeHelper(ListNode right){
        if(right == null) return;

        palindromeHelper(right.next);

        if(flag == true && left.val == right.val){
            left = left.next;
        }else{
            flag = false;
            left = left.next;
            return;
        }
    }

}