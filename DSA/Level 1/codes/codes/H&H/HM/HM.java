import java.util.*;

public class HM{
    public static void main(String[] args){
        HashMap<String,Integer> pmap = new HashMap<>();

        //add
        pmap.put("India",130);
        pmap.put("China",200);
        pmap.put("Aus",50);
        pmap.put("Utopia",0);
        System.out.println(pmap);

        //update
        pmap.put("Aus",51);
        System.out.println(pmap);

        //get
        int ipop = pmap.get("India"); //bad practice (use Integer)
        System.out.println(ipop);

        // int uspop = pmap.get("us");  // Error - NullPointerException
        // System.out.println(uspop);

        Integer uspop = pmap.get("us");  
        System.out.println(uspop);

        //containsKey
        System.out.println(pmap.containsKey("us"));
        pmap.put("us",40);
        System.out.println(pmap.containsKey("us"));

        //keySet
        Set<String> keys = pmap.keySet();
        System.out.println(keys);
        for(String key : keys){
            System.out.println(key + " " + pmap.get(key));
        }

        //remove
        pmap.remove("China");
        System.out.println(pmap);
    }
}