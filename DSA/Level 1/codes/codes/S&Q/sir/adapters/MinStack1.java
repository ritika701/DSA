import java.util.*;

public class MinStack1{
    public static class MinStack{
        Stack<Integer> allData;
        Stack<Integer> minData;

        public MinStack(){
            allData = new Stack<>();
            minData = new Stack<>();
        }

        int size(){
            return allData.size();
        }

        void push(int val){
            allData.push(val);
            if(minData.size() == 0 || val <= minData.peek()){
                minData.push(val);
            }
        }

        int pop(){
            if(allData.size() == 0){
                System.out.println("Stack underflow");
                return -1;
            }

            if(allData.peek() == minData.peek()){
                int val = allData.peek();
                allData.pop();
                minData.pop();
                return val;
            }else{
                int val = allData.peek();
                allData.pop();
                return val; 
            }
        }

        int top(){
            if(allData.size() == 0){
                System.out.println("Stack underflow");
                return -1;
            }
            return allData.peek();
        }

        int min(){
            if(minData.size() == 0){
                System.out.println("Stack underflow");
                return -1;
            }
            return minData.peek();
        }
    }

    public static void main(String[] args) throws Exception {

        MinStack ms = new MinStack();
        ms.push(10);
        ms.push(12);
        ms.push(17);
        ms.push(9);
        ms.push(11);
        ms.push(5);
        ms.push(8);
        ms.push(6);
        ms.push(3);
        ms.push(14);

        while(ms.size() > 0){
            System.out.println(ms.top() + " " +ms.min());
            ms.pop();
        }

        System.out.println(ms.top());
        System.out.println(ms.min());
        System.out.println(ms.pop());
    }
}