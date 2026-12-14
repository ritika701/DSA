import java.io.*;
import java.util.*;

public class LL {
    public static class Node {
        int data;
        Node next;
    }

    public static class LinkedList {
        Node head;
        Node tail;
        int size;

        public int size() {
            return size;
        }

        public void display() {
            if(size == 0){
                return;
            }
            
            for (Node temp = head; temp != null; temp = temp.next) {
                System.out.print(temp.data + " ");
            }
            System.out.println();
        }

        /////////////////////GET FUNCTIONS
        public int getFirst() {
            if (size == 0) {
                System.out.println("List is empty");
                return -1;
            }
                
            return head.data;
        }

        public int getAt(int idx) {
            if (size == 0) {
                System.out.println("List is empty");
                return -1;
            } else if (idx < 0 || idx >= size) {
                System.out.println("Invalid arguments");
                return -1;
            } 
                
            Node temp = head;
            for (int i = 0; i < idx; i++) {
                temp = temp.next;
            }
            return temp.data;
        }

        public int getLast() {
            if (size == 0) {
                System.out.println("List is empty");
                return -1;
            } 
                
            return tail.data;
        }

        ////////////////////ADD FUNCTIONS
        public void addFirst(int val) {
            Node node = new Node();
            node.data = val;

            if(size == 0){
                head = tail = node;
            } else {
                node.next = head;
                head = node;
            }

            size++;
        }

        public void addAt(int idx, int val){
            if(idx == 0){
                addFirst(val);
            } else if(idx == size){
                addLast(val);
            } else if(idx < 0 || idx > size){
                System.out.println("Invalid arguments");
            } else {
                Node nm1 = head;
                for(int i = 0; i < idx - 1; i++){
                    nm1 = nm1.next;
                }
                Node np1 = nm1.next;

                Node node = new Node();
                node.data = val;
                node.next = np1;

                nm1.next = node;
                size++;
            }
        }

        void addLast(int val) {
            Node temp = new Node();
            temp.data = val;
            temp.next = null;

            if (size == 0) {
                head = tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }

            size++;
        }

        ////////////////////REMOVE FUNCTIONS
        public void removeFirst() {
            if (size == 0) {
                System.out.println("List is empty");
            } else if (size == 1) {
                head = tail = null;
                size = 0;
            } else {
                head = head.next;
                size--;
            }
        }

        public void removeLast(){
            if(size == 0){
                System.out.println("List is empty");
            } else if(size == 1){
                head = tail = null;
                size = 0;
            } else {
                Node sl = head;
                for(int i = 0; i < size - 2; i++){
                    sl = sl.next;
                }

                this.tail = sl;
                this.tail.next = null;
                this.size--;
            }
        }

        ////////////////////Kth node from end of linked list
        public  int kthFromLast(int k){
            Node fast = head;
            Node slow = head;

            for(int i = 0; i < k; i++){
                fast = fast.next;
            }

            // there is a gap of k between fast and slow now
            while(fast != tail){
                fast = fast.next;
                slow = slow.next;
            }

            return slow.data;
        }

        ////////////////////Middle of the Linked List
        public int mid(){
            Node fast = head;
            Node slow = head;

            while(fast.next != null && fast.next.next != null){
                fast = fast.next.next;
                slow = slow.next;
            }

            return slow.data;
        }

        ////////////////////Reverse a LL
        //4 types -> 1)Data Iterative 2)Pointer Iterative 3)Data Recursive 4)Pointer Recursive
        ////////1) Data Iterative
        public Node getNodeAt(int idx) {  // for reverseDI()
            Node temp = head;
            for (int i = 0; i < idx; i++) {
                temp = temp.next;
            }
            return temp;
        }

        public void reverseDI() {
            int li = 0;
            int ri = size - 1;
            while(li < ri){
                Node left = getNodeAt(li);
                Node right = getNodeAt(ri);

                int temp = left.data;
                left.data = right.data;
                right.data = temp;

                li++;
                ri--;
            }
        }

        ////////2) Pointer Iterative
        public void reversePI(){
            Node prev = null;
            Node curr = head;

            while(curr != null){
                Node next = curr.next;

                curr.next = prev; // reversal

                prev = curr;
                curr = next;
            }

            Node temp = head;
            head = tail;
            tail = temp;
        }

        ////////3) Data Recursive
        private void reverseDRHelper(Node right, int floor){
            if(right == null){
                return;
            }
            reverseDRHelper(right.next, floor + 1);
            if(floor >= size / 2){
                int temp = left.data;
                left.data = right.data;
                right.data = temp;
                left = left.next;
            }
        }

        Node left = null;
        public void reverseDR(){
            left = head;
            reverseDRHelper(head, 0);
        }

        ////////4) Pointer Recursive
        private void reversePRHelper(Node node){
            if(node.next == null){
                return;
            }
            reversePRHelper(node.next);
            node.next.next = node;
        }

        public void reversePR(){
            reversePRHelper(head);
            Node temp = head;
            head = tail;
            tail = temp;
            tail.next = null;
        }

        ////////////////////Merge Two Sorted Lists
        public static LinkedList mergeTwoSortedLists(LinkedList l1, LinkedList l2) {
            LinkedList res = new LinkedList();
            Node one = l1.head;
            Node two = l2.head;
            while(one != null && two != null){
                if(one.data < two.data){
                    res.addLast(one.data);
                    one = one.next;
                } else {
                    res.addLast(two.data);
                    two = two.next;
                }
            }

            if(one == null){
                while(two != null){
                    res.addLast(two.data);
                    two = two.next;
                }
            } else if(two == null){
                while(one != null){
                    res.addLast(one.data);
                    one = one.next;
                }
            }

            return res;
        }

        ////////////////////Merge Sort a LL
        public static Node midNode(Node head, Node tail){  // for mergeSort
            Node fast = head;
            Node slow = head;

            while(fast != tail && fast.next != tail){
                slow = slow.next;
                fast = fast.next.next;
            }

            return slow;
        }

        public static LinkedList mergeSort(Node head, Node tail){
            if(head == tail){
                LinkedList baseList = new LinkedList();
                baseList.addLast(head.data);
                return baseList;
            }

            Node mid = midNode(head, tail);
            LinkedList fsh = mergeSort(head, mid);
            LinkedList ssh = mergeSort(mid.next, tail);
            LinkedList fullSortedList = mergeTwoSortedLists(fsh, ssh);
            return fullSortedList;
        }

        ////////////////////Remove Duplicates from Sorted List
        public void removeDuplicates1(){   // ---> by sir
            LinkedList res = new LinkedList();

            while(this.size() > 0){
                int val = this.getFirst();
                this.removeFirst();

                if(res.size == 0 || res.tail.data != val){
                    res.addLast(val);
                }
            }

            this.head = res.head;
            this.tail = res.tail;
            this.size = res.size;
        }

        public void removeDuplicates2(){  // ---> by me
            Node temp = head;

            while(temp.next != null  ){
                if(temp.data == temp.next.data){
                    temp.next = temp.next.next;
                }else if(temp.data != temp.next.data){
                    temp = temp.next;
                }
            }
        }

        ////////////////////K Reverse in LL
        public void kReverse(int k) {
            LinkedList prev = null;
            LinkedList curr = new LinkedList();

            while(this.size() > 0){
                if(this.size() < k){
                    int sz = this.size();

                    for(int i = 0; i < sz; i++){
                        int val = this.getFirst();
                        this.removeFirst();
                        curr.addLast(val);
                    }
                } else {
                    for(int i = 0; i < k; i++){
                        int val = this.getFirst();
                        this.removeFirst();
                        curr.addFirst(val);
                    }
                }


                if(prev == null){
                    prev = curr;
                    curr = new LinkedList();
                } else {
                    prev.tail.next = curr.head;
                    prev.tail = curr.tail;
                    prev.size += curr.size;
                    curr = new LinkedList();
                }
            }

            this.head = prev.head;
            this.tail = prev.tail;
            this.size = prev.size;
        }

        ////////////////////Odd Even LL
        public void oddEven(){
            LinkedList odd = new LinkedList();
            LinkedList even = new LinkedList();

            while(this.size() > 0){
                int val = this.getFirst();
                this.removeFirst();

                if(val % 2 == 0){
                    even.addLast(val);
                } else {
                    odd.addLast(val);
                }
            }

            if(odd.size > 0 && even.size > 0){
                odd.tail.next = even.head;
                this.head = odd.head;
                this.tail = even.tail;
                this.size = odd.size + even.size;
            } else if(odd.size > 0){
                this.head = odd.head;
                this.tail = odd.tail;
                this.size = odd.size;
            } else if(even.size > 0){
                this.head = even.head;
                this.tail = even.tail;
                this.size = even.size;
            }
        }

        ////////////////////Display Reverse (recursive)
        private void displayReverseHelper(Node node){
            if(node == null){
                return;
            }
            displayReverseHelper(node.next);
            System.out.print(node.data + " ");
        }

        public void displayReverse(){
            displayReverseHelper(head);
            System.out.println();
        }

        ////////////////////Intersection point of LL
        public static int findIntersection(LinkedList one, LinkedList two){ //has not implemented and called in main
            Node otemp = one.head;
            Node ttemp = two.head;

            int gap = Math.abs(one.size - two.size);
            if(one.size > two.size){
                for(int i = 0; i < gap; i++){
                    otemp = otemp.next;
                }
            } else if(two.size > one.size){
                for(int i = 0; i < gap; i++){
                    ttemp = ttemp.next;
                }
            }

            while(otemp != ttemp){
                otemp = otemp.next;
                ttemp = ttemp.next;
            }

            return otemp.data;
        }
        
        ////////////////////Is LL A Palindrome
        private boolean isPallindromeHelper(Node right){
            if(right == null){
                return true;
            }

            boolean res = isPallindromeHelper(right.next);
            if(res == false){
                return false;
            }else if(pleft.data != right.data){
                return false;
            }else{
                pleft = pleft.next;
                return true;
            }
        }

        Node pleft = null;
        public boolean isPallindrome() {
            pleft = head;
            return isPallindromeHelper(head);
        }

        ////////////////////Add 2 LL
        private static int addHelper(Node one, Node two, int pio, int pit, LinkedList res){
            if(one == null && two == null){
                return 0;
            }

            int data = 0;
            int carry = 0;

            if(pio > pit){
                carry = addHelper(one.next, two, pio - 1, pit, res);
                data = carry + one.data;
            } else if(pit > pio){
                carry = addHelper(one, two.next, pio, pit - 1, res);
                data = carry + two.data;
            } else {
                carry = addHelper(one.next, two.next, pio - 1, pit - 1, res);
                data = carry + one.data + two.data;
            }

            carry = data / 10;
            data = data % 10;

            res.addFirst(data);

            return carry;
        }

        public static LinkedList addTwoLists(LinkedList one, LinkedList two) {
            LinkedList res = new LinkedList();
            int carry = addHelper(one.head, two.head, one.size, two.size, res);
            if(carry > 0){
                res.addFirst(carry);
            }
            return res;
        }
    }

    public static void main(String[] args) throws Exception {
        LinkedList list = new LinkedList();
        list.addFirst(2);
        list.addFirst(1);
        list.addAt(2,4);
        list.addAt(2,3);
        list.addLast(5);
        list.addLast(6);
        
        // System.out.println(list.size());
        list.display();  // list -> 1 2 3 4 5 6

        //for remove duplicates ques
        // list.addLast(6);
        // list.addLast(6);
        // list.addLast(6);
        // list.addLast(6);

        // System.out.println(list.getFirst());
        // System.out.println(list.getAt(1));
        // System.out.println(list.getLast());

        // list.removeFirst();
        // list.removeLast();

        // list.display();

        // System.out.println(list.kthFromLast(2)); //1 2 3 4 5 6 -> 4

        // System.out.println(list.mid()); // 1 2 3 4 5 6 -> 3

        // list.reverseDI(); // 1 2 3 4 5 6 -> 6 5 4 3 2 1

        // list.reversePI(); // 1 2 3 4 5 6 -> 6 5 4 3 2 1

        // LinkedList l1 = new LinkedList();
        // l1.addLast(1);
        // l1.addLast(3);
        // l1.addLast(5);
        // LinkedList l2 = new LinkedList();
        // l2.addLast(2);
        // l2.addLast(4);
        // LinkedList merged = LinkedList.mergeTwoSortedLists(l1, l2);
        // l1.display();
        // l2.display();
        // merged.display();
       
        // LinkedList l3 = new LinkedList();
        // l3.addLast(7);
        // l3.addLast(5);
        // l3.addLast(9);
        // l3.addLast(2);
        // l3.addLast(56);
        // LinkedList sorted = LinkedList.mergeSort(l3.head, l3.tail);
        // l3.display();
        // sorted.display();

        // list.removeDuplicates1();
        // list.removeDuplicates2();

        // list.kReverse(3);

        // list.oddEven();

        // list.displayReverse();

        // list.reversePR();

        // list.reverseDR();

        // list.display();

        // System.out.println(list.isPallindrome());

        // LinkedList l4 = new LinkedList();
        // l4.addLast(1);
        // l4.addLast(3);
        // l4.addLast(5);
        // LinkedList l5 = new LinkedList();
        // l5.addLast(2);
        // l5.addLast(4);
        // l4.display();
        // l5.display();
        // LinkedList ans = list.addTwoLists(l4,l5);
        // ans.display();
    }
}