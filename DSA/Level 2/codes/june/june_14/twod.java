import java.util.*;
public class twod{
    public static void main(String[] args){
        int[][] routes = {{1,2,7},
                        {3,6,7}};

        // for(int i=0;i<routes.length;i++){
        //     for(int j=0;j<routes[0].length;j++){
        //         System.out.print(routes[i][j] + " ");
        //     }
        //     System.out.println();
        // }

        // System.out.println(routes[0].length);

        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        for(int bus = 0; bus < routes.length; bus++){
            for(int stop: routes[bus]){
                // if(map.containsKey(stop) == false){
                //     map.put(stop, new ArrayList<>());
                // }
                // map.get(stop).add(bus);
                System.out.print(stop+" ");
            }
            System.out.println();
        }
        //System.out.println(map);

    }

}