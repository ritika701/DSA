import java.util.*;

class MaxFreqStack {
    int mf = 0;
    HashMap<Integer, Integer> fmap;
    HashMap<Integer, Stack<Integer>> data;
    
    public MaxFreqStack() {
        mf = 0;
        fmap = new HashMap<>();
        data = new HashMap<>();
    }
    
    public void push(int val) {
        int freq = fmap.getOrDefault(val, 0) + 1;
        fmap.put(val, freq);
        mf = Math.max(mf, freq);
        
        if(!data.containsKey(mf)){
            data.put(mf, new Stack<>());
        }
        data.get(freq).push(val);
    }
    
    public int pop() {
        int val = data.get(mf).pop();
        fmap.put(val, fmap.get(val) - 1);
        if(data.get(mf).size() == 0){
            mf--;
        }
        
        return val;
    }

    public static void main(String[] args){
        MaxFreqStack obj = new MaxFreqStack();
        obj.push(2);
        obj.push(2);
        obj.push(2);
        obj.push(3);
        obj.push(3);
        obj.push(3);
        obj.push(4);
        obj.push(4);

        
        System.out.println(obj.pop());

    }
}