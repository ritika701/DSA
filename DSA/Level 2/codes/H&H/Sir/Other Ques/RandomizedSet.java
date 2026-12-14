import java.util.*;

///////////Insert Delete GetRandom O(1)
class RandomizedSet {
    HashMap<Integer, Integer> map;
    ArrayList<Integer> list;
    Random r;
    
    public RandomizedSet() {
        map = new HashMap<>();
        list = new ArrayList<>();
        r = new Random();
    }
    
    public boolean insert(int val) {
        if(map.containsKey(val)){
            return false;
        }
        
        map.put(val, list.size());
        list.add(val);
        return true;
    }
    
    public boolean remove(int val) {
        if(!map.containsKey(val)){
            return false;
        }
        
        int lidx = list.size() - 1;  //last index
        int vidx = map.get(val);    //value index
        
        if(vidx != lidx){
            swap(vidx, lidx);
        }

        list.remove(lidx);
        map.remove(val);
        
        return true;
    }
    
    public int getRandom() {
        int idx = r.nextInt(list.size());
        return list.get(idx);
    }
    
    private void swap(int i, int j){
        int ith = list.get(i);
        int jth = list.get(j);
        list.set(i, jth);
        list.set(j, ith);
        
        map.put(ith, j);
        map.put(jth, i);
    }

    public static void main(String[] args){
        RandomizedSet obj = new RandomizedSet();
        System.out.println(obj.insert(1));
        System.out.println(obj.remove(2));
        System.out.println(obj.insert(2));
        System.out.println(obj.getRandom());
        System.out.println(obj.remove(1));
        System.out.println(obj.insert(2));
        System.out.println(obj.getRandom());
    }
}