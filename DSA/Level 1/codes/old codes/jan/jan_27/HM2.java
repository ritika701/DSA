import java.util.*;
public class HM2{
    public static void highestFreqChar(String str){    
        HashMap<Character, Integer> fmap = new HashMap<>();
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(fmap.containsKey(ch) == false){
                fmap.put(ch, 1);
            } else {
                int of = fmap.get(ch);
                int nf = of + 1;
                fmap.put(ch, nf);
            }
        }
        
        char maxfc = str.charAt(0);  //assume maxfc(max freq char)
        Set<Character> keys = fmap.keySet();
        for(char ch: keys){
            if(fmap.get(ch) > fmap.get(maxfc)){
                maxfc = ch;
            }
        }

        System.out.println(maxfc);

    }

   public static void gce1(int[] arr1,int[] arr2){
       // travel through arr1 and fill hashmap
        HashMap<Integer, Integer> fmap = new HashMap<>();
        for(int val: arr1){
            if(fmap.containsKey(val) == false){
                fmap.put(val, 1);
            } else {
                int of = fmap.get(val);
                int nf = of + 1;
                fmap.put(val, nf);
            }
        }
        
        // travel through second array, print and remove
        for(int val: arr2){
            if(fmap.containsKey(val) == true){
                System.out.println(val);
                fmap.remove(val);
            }
        }
   }

   public static void gce2(int[] arr1,int[] arr2){
       // travel through arr1 and fill hashmap
        HashMap<Integer, Integer> fmap = new HashMap<>();
        for(int val: arr1){
            if(fmap.containsKey(val) == false){
                fmap.put(val, 1);
            } else {
                int of = fmap.get(val);
                int nf = of + 1;
                fmap.put(val, nf);
            }
        }
        
        // travel through second array, print and remove
        for(int val: arr2){
            if(fmap.containsKey(val) == true && fmap.get(val) > 0){
                System.out.println(val);
                
                int of = fmap.get(val);
                int nf = of - 1;
                fmap.put(val, nf);
            }
        }
    }

    public static void lcs(int[] arr){
        HashMap<Integer, Boolean> map = new HashMap<>();
        for(int val: arr){
            map.put(val, true);
        }
        
        for(int val: arr){
            if(map.containsKey(val - 1) == true){
                map.put(val, false);
            }
        }
        
        int msp = 0;
        int mlen = 0;
        for(int val: arr){
            if(map.get(val) == true){
                int tsp = val;
                int tlen = 1;
                
                while(map.containsKey(tsp + tlen) == true){
                    tlen++;
                }
                
                if(tlen > mlen){
                    msp = tsp;
                    mlen = tlen;
                }
            }
        }
        
        for(int i = 0; i < mlen; i++){
            System.out.println(msp + i);
        }
    }

    public static void main(String[] args){
        // highestFreqChar("abbdccaaddd");
        // gce1(new int[]{1,1,1,2,2,3,5},new int[]{1,1,2,2,2,4,5});
        // gce2(new int[]{1,1,1,2,2,3,5},new int[]{1,1,2,2,2,4,5});
        // lcs(new int[]{8,1,5,10,3,12,11,6,9,2});

    }
}