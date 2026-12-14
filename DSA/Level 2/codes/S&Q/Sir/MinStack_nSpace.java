import java.util.*;
public class MinStack_nSpace{
    Stack<Integer> data;
    Stack<Integer> min;

    public MinStack_nSpace() {
        data = new Stack<>();
        min = new Stack<>();
    }
    
    public void push(int val) {
        if(data.size() == 0){
            data.push(val);
            min.push(val);
        } else {
            data.push(val);
            if(val <= min.peek()){
                min.push(val);
            }
        }
    }
    
    public void pop() {
        if(!data.peek().equals(min.peek())){
            data.pop();
        } else {
            data.pop();
            min.pop();
        }
    }
    
    public int top() {
       return data.peek();
    }
    
    public int getMin() {
        return min.peek();
    }

    public static void main(String[] args){
        MinStack_nSpace obj = new MinStack_nSpace();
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