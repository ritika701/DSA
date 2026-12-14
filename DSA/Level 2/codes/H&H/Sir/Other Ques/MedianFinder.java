import java.util.*;

///////////Find Median from Data Stream
class MedianFinder {
    PriorityQueue<Integer> left;
    PriorityQueue<Integer> right;

    public MedianFinder() {
        left = new PriorityQueue<>(Collections.reverseOrder());
        right = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        if(left.size() > 0 && num < left.peek()){
            left.add(num);
        } else {
            right.add(num);
        }
        
        if(right.size() - left.size() == 2){
            left.add(right.remove());
        } else if(left.size() - right.size() == 2){
            right.add(left.remove());
        }
    }
    
    public double findMedian() {
        if(left.size() > right.size()) {
            return left.peek();
        }else if(right.size() > left.size()){
            return right.peek();
        } else {
            return (left.peek() + right.peek()) / 2.0;
        }
    }

    public static void main(String[] args){
        MedianFinder obj = new MedianFinder();
        obj.addNum(1);
        obj.addNum(2);
        System.out.println(obj.findMedian());
        obj.addNum(3);
        System.out.println(obj.findMedian());
    }
}