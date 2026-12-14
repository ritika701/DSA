import java.util.*;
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
        }else{
            map.put(val, list.size());
            list.add(val);
            return true;
        }
    }
    
    public boolean remove(int val) {
        if(map.containsKey(val)){
            int idx = map.get(val);
            int lidx = list.size() - 1;

            if(idx != lidx){
                swap(idx, lidx);
            }

            list.remove(lidx);
            map.remove(val);
            return true;

        }else{
            return false;
        }
    }

    private void swap(int i, int j){
        int ithVal = list.get(i);
        int jthVal = list.get(j);

        list.set(i, jthVal);
        list.set(j, ithVal);

        map.put(ithVal, j);
        map.put(jthVal, i);

    }
    
    public int getRandom() {
        
        int res = r.nextInt(list.size());
        return list.get(res);       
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

