import java.util.*;

///////////Random Pick with Blacklist
class Blacklist {
    int range; 
    Random r; 
    HashMap<Integer, Integer> map; 
    HashSet<Integer> invalid; 

    public Blacklist(int n, int[] blacklist) { 
        range = n - blacklist.length; 
        r = new Random(); 
        map = new HashMap<>();
        invalid = new HashSet<>();

        for(int bl: blacklist){
            invalid. add(bl); 
        }

        ////mapping invalids with valids
        int curr = range; //7
        for(int bl: blacklist){
            if(bl < range){ 
                while (invalid.contains(curr)){
                    curr++;
                } 

                map.put(bl,curr);
                curr++;
            }
        }
    }

    public int pick() { 
        int res = r.nextInt(range);   // range = 7 (0 to 6)
        if(map. containsKey(res) == true){ 
            res = map. get(res);
        }
        return res;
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