import java.util.*;
public class Heap2{

    /////////////////
    public static void kthLargEle1(int[] arr,int k){
        //bad TC
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int val: arr){
            pq.add(val);
        }
        
        for(int i = 0; i < k; i++){
            int val = pq.peek();
            pq.remove();
            System.out.println(val);
        }
    }

    public static void kthLargEle2(int[] arr,int k){
        //good TC
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int i = 0; i < k; i++){
            pq.add(arr[i]);
        }

        for(int i = k; i < arr.length; i++){
            int val = arr[i];
            if(val > pq.peek()){
                pq.remove();
                pq.add(val);
            }
        }

        int[] res = new int[k];
        int i = 0;
        while(pq.size() > 0){
            res[res.length-1-i] = pq.peek();
            i++;
            pq.remove();
        }

        for(int val : res){
            System.out.println(val);
        }
    }

    /////////////////
    static class Pair implements Comparable<Pair>{
        int data;
        int li;
        int di;

        public int compareTo(Pair other){
            return this.data - other.data;
        }
    }

    public static ArrayList<Integer> mergeKSortedLists(ArrayList<ArrayList<Integer>> lists){
        ArrayList<Integer> rv = new ArrayList<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>();

        for(int li = 0; li < lists.size(); li++){
            Pair p = new Pair();
            p.li = li;
            p.di = 0;
            p.data = lists.get(li).get(0);
            pq.add(p);
        }

        while(pq.size() > 0){
            Pair rp = pq.peek();
            pq.remove();

            rv.add(rp.data);

            rp.di++;

            if(rp.di < lists.get(rp.li).size()){
                rp.data = lists.get(rp.li).get(rp.di);
                pq.add(rp);
            }
        }
        return rv;
    }

    /////////////////
    public static void kSortedArray(int[] arr, int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i = 0; i <= k; i++){
            pq.add(arr[i]);
        }

        for(int i = k+1; i < arr.length; i++){
            int val = pq.peek();
            System.out.println(val);

            pq.remove();

            pq.add(arr[i]);
        }

        while(pq.size() > 0){
            int val = pq.peek();
            System.out.println(val);
            pq.remove();
        }
    }

    /////////////////
    public static class MedianPriorityQueue {
        PriorityQueue<Integer> left;
        PriorityQueue<Integer> right;

        public MedianPriorityQueue() {
            left = new PriorityQueue<>(Collections.reverseOrder());
            right = new PriorityQueue<>();
        }

        public void add(int val) {
            if(right.size() > 0 && val > right.peek()){
                right.add(val);
            } else{
                left.add(val);
            }

            handleGap();
        }

        public void handleGap(){
            if(left.size() - right.size() == 2){
                int val = left.remove();
                right.add(val);
            }else if(right.size() - left.size() ==2){
                int val = right.remove();
                left.add(val);
            }
        }

        public int remove() {
            if(this.size() == 0){
                System.out.println("Underflow");
                return -1;
            }

            if(left.size() >= right.size()){
                return left.remove();
            }else{
                return right.remove();
            }
        }

        public int peek() {
            if(this.size() == 0){
                System.out.println("Underflow");
                return -1;
            }

            if(left.size() >= right.size()){
                return left.peek();
            }else{
                return right.peek();
            }
        }

        public int size() {
            return left.size() + right.size();
        }
    }

    public static void main(String[] args){
        // kthLargEle1(new int[]{15,4,34,12,19,76,8,44,32},3);
        // kthLargEle2(new int[]{15,4,34,12,19,76,8,44,32},3);

        // ArrayList<ArrayList<Integer>> lists = {{10,20,30},   --> cannot do like this
        //                                         {5,7,25,35},
        //                                         {15,19,24},
        //                                         {60,70}};
        // ArrayList<ArrayList<Integer>> lists = new ArrayList<>();
        // ArrayList<Integer> l1 = new ArrayList<Integer>(Arrays.asList(10,20,30));
        // ArrayList<Integer> l2 = new ArrayList<Integer>(Arrays.asList(5,7,25,35));
        // ArrayList<Integer> l3 = new ArrayList<Integer>(Arrays.asList(15,19,24));
        // ArrayList<Integer> l4 = new ArrayList<Integer>(Arrays.asList(60,70));
        // lists.add(l1);
        // lists.add(l2);
        // lists.add(l3);
        // lists.add(l4);
        // System.out.println(mergeKSortedLists(lists));

        // kSortedArray(new int[]{30,10,20,40,70,80,50,60,90},2);

        //////////////MEDIAN PQ
        // MedianPriorityQueue mpq = new MedianPriorityQueue();
        // mpq.add(40);
        // mpq.add(20);
        // mpq.add(50);
        // mpq.add(10);
        // mpq.add(80);
        // mpq.add(60);
        // mpq.add(5);
        
        // while(mpq.size() > 0){
        //     System.out.println(mpq.peek());
        //     mpq.remove();
        // }

        // System.out.println(mpq.peek());
        // System.out.println(mpq.remove());
    }
}