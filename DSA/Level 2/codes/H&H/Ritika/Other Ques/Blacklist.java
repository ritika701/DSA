import java.util.*;

///////////Random Pick with Blacklist
class Blacklist {
    int range;
    HashSet<Integer> set;
    HashMap<Integer, Integer> map;
    Random r;

    public Blacklist(int n, int[] blacklist) {
        set = new HashSet<>();
        map = new HashMap<>();
        r = new Random(); 
        range = n - blacklist.length;
        for(int val: blacklist){
            set.add(val);
        }

        int curr  = range;

        for(int val : blacklist){
            if(val < range){
                while(set.contains(curr)){
                    curr++;
                }

                map.put(val, curr);
                curr++;
            }
        }
    }
    
    public int pick() {
        int ans  = r.nextInt(range);

        if(set.contains(ans)){
            ans = map.get(ans);
        }

        return ans;
    }

    public static void main(String[] args){
        Blacklist obj = new Blacklist(7, new int[]{2, 3, 5});
        System.out.println(obj.pick());
        System.out.println(obj.pick());
        System.out.println(obj.pick());
        System.out.println(obj.pick());
        System.out.println(obj.pick());
        System.out.println(obj.pick());
        System.out.println(obj.pick());
        System.out.println(obj.pick());
    }
}