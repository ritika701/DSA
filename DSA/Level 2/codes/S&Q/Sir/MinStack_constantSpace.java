import java.util.*;

class MinStack_constantSpace{
    Stack<Long> data;
    Long min;

    public MinStack_constantSpace() {
        data = new Stack<>();
        min = Long.MAX_VALUE;
    }
    
    public void push(int val) {
        long val1 = val;
        
        if(data.size() == 0){
            data.push(val1);
            min = val1;
        } else if(val1 >= min){
            data.push(val1);
        } else {
            data.push(val1 + val1 - min);
            min = val1;
        }
    }
    
    public void pop() {
        if(data.peek() >= min){
            data.pop();
        } else {
            min = 2 * min - data.peek();
            data.pop();
        }
    }
    
    public int top() {
        if(data.peek() >= min){
            return data.peek().intValue();
        } else {
            return min.intValue();
        }
    }
    
    public int getMin() {
        return min.intValue();
    }

    public static void main(String[] args){
        MinStack_constantSpace obj = new MinStack_constantSpace();
        obj.push(5);
        obj.push(6);
        obj.push(4);
        obj.push(7);
        obj.push(2);

        obj.pop();
        System.out.println(obj.top());
        System.out.println(obj.getMin());
    }
}