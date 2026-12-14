import java.io.*;
import java.util.*;

public class MinStack_ConstantSpace { 

  public static class MinStack {
    Stack<Integer> data;
    int min;

    public MinStack() {
      data = new Stack<>();
    }

    int size() {
      return data.size();
    }

    void push(int val) {
      if(data.size() == 0){
        data.push(val);
        min = val;
      } else if(val >= min){
        data.push(val);
      } else {
        int eval = val + (val - min);
        data.push(eval);
        min = val;
      }
    }

    int pop() {
      if(data.size() == 0){
        System.out.println("Stack underflow");
        return -1;
      } else if(data.peek() >= min){
        return data.pop();
      } else {
        int rval = min;
  
        int eval = data.pop(); // val + (val - omin)
        min = 2 * min - eval;

        return rval;
      }
    }

    int top() {
      if(data.size() == 0){
        System.out.println("Stack underflow");
        return -1;
      } else if(data.peek() >= min){
        return data.peek();
      } else {
        return min;
      }
    }

    int min() {
      if(data.size() == 0){
        System.out.println("Stack underflow");
        return -1;
      }
      return min;
    }
  }

  public static void main(String[] args) throws Exception {
    MinStack ms = new MinStack();

    ms.push(10);
    ms.push(12);
    ms.push(15);
    ms.push(7);
    ms.push(9);
    ms.push(8);
    ms.push(5);
    ms.push(18);
    ms.push(3);
    ms.push(6);

    while(ms.size() > 0){
      System.out.println(ms.top() + " " +ms.min());
      ms.pop();
    }

    System.out.println(ms.top());
    System.out.println(ms.min());
    System.out.println(ms.pop());
  }
}