import java.util.*;
public class MinStack_nSpace{
    Stack<Integer> data;
    Stack<Integer> min;

    public MinStack_nSpace() {
        data = new Stack<>();
        min = new Stack<>();
    }
    
    public void push(int val) {
        if(min.size() == 0 || min.peek() >= val){
            min.push(val);
            data.push(val);
        }else{
            data.push(val);
        }
    }
    
    public void pop() {
        if(data.peek().equals(min.peek())){
            data.pop();
            min.pop();
        }else{
            data.pop();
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