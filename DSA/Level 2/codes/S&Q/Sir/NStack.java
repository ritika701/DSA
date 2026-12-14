import java.util.* ;
import java.io.*; 
public class NStack {
    // Initialize your data structure.
    int[] arr;
    int[] next;
    int[] top;
    int free;
    
    public NStack(int N, int S) {
        // Write your code here.
        arr = new int[S];
        next = new int[S];
        top = new int[N + 1];  // index start from 1
        free = 0;
        
        for(int i = 0; i < next.length - 1; i++){
            next[i] = i + 1;
        }
        next[next.length - 1] = -1;
        
        for(int i = 0; i < top.length; i++){
            top[i] = -1;
        }
    }

    // Pushes 'X' into the Mth stack. Returns true if it gets pushed into the stack, and false otherwise.
    public boolean push(int x, int m) {
        if(free == -1){
            return false;
        }
        // capture the spot
        int curr = free;
        
        // remove from free
        free = next[curr];
        
        // add to current
        next[curr] = top[m];
        top[m] = curr;
        
        // receive value
        arr[curr] = x;
        
        return true;
    }

    // Pops top element from Mth Stack. Returns -1 if the stack is empty, otherwise returns the popped element.
    public int pop(int m) {
        if(top[m] == -1){
            return -1;
        }
        // Write your code here.
        int curr = top[m];
        
        // remove from stack
        top[m] = next[curr];
        
        // add to free
        next[curr] = free;
        free = curr;
        
        // return
        return arr[curr];
    }

    public static void main(String[] args){
        NStack obj = new NStack(3,15);
        obj.push(10,1);
        obj.push(20,1);
        obj.push(30,1);

        obj.push(40,2);
        obj.push(50,2);
        obj.push(60,2);

        obj.push(70,3);
        obj.push(80,3);
        obj.push(90,3);

        obj.push(100,1);

        System.out.println(obj.pop(2));

    }
}