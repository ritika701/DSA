import java.util.*;

public class Graph{

    //////////////////isBipartite
    public static boolean isBipartite(int[][] graph) {
        int[] visited = new int[graph.length];
        for(int v = 0; v < graph.length; v++){
            if(visited[v] == 0){
                boolean isBip = traverseBFS(graph, visited, v);
                // boolean isBip = traverseDFS(graph, visited, v, 1);
                if(isBip == false){
                    return false;
                }
            }
        }     
        return true;
    }
    
    static class Pair {
        int v;
        int color;
        
        Pair(int v, int color){
            this.v = v;
            this.color = color;
        }
    }

    public static boolean traverseBFS(int[][] graph, int[] visited, int v){
        ArrayDeque<Pair> queue = new ArrayDeque<>();
        
        queue.add(new Pair(v, 1));
        while(queue.size() > 0){
            Pair rem = queue.remove();
            // m*
            if(visited[rem.v] != 0){
                int oc = visited[rem.v];
                int nc = rem.color;
                
                if(oc == nc){
                    continue;
                } else {
                    return false;
                }
            }
            visited[rem.v] = rem.color;
            
            for(int nbr: graph[rem.v]){
                if(visited[nbr] == 0){
                    queue.add(new Pair(nbr, rem.color * -1));
                }
            }
        }
        
        return true;
    }
    
    public static boolean traverseDFS(int[][] graph, int[] visited, int v, int color){
        visited[v] = color;
        for(int nbr: graph[v]){
            if(visited[nbr] == 0){
                boolean isBip = traverseDFS(graph, visited, nbr, color * -1);
                if(isBip == false){
                    return false;
                }
            } else {
                int oc = visited[nbr];
                int nc = color * -1;
                
                if(oc != nc){
                    return false;
                }
            }
        }
        
        return true;
    }

    //////////////////Bus Routes
    static class BPair {
        int bus;
        int csf;
        
        BPair(int bus, int csf){
            this.bus = bus;
            this.csf = csf;
        }
    }
    
    
    public static int numBusesToDestination(int[][] routes, int source, int target) {
        if(source == target){
            return 0;
        }
        
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        for(int bus = 0; bus < routes.length; bus++){
            for(int stop: routes[bus]){
                if(map.containsKey(stop) == false){
                    map.put(stop, new ArrayList<>());
                }
                map.get(stop).add(bus);
            }
        }
        
        ArrayDeque<BPair> queue = new ArrayDeque<>();
        for(int bsrc: map.get(source)){
            queue.add(new BPair(bsrc, 1));
        }
        
        boolean[] visited = new boolean[routes.length];
        while(queue.size() > 0){
            // n*
            BPair rem = queue.remove();
            
            if(visited[rem.bus] == true){
                continue;
            }
            visited[rem.bus] = true;
            
            for(int rstop: routes[rem.bus]){
                if(rstop == target){
                    return rem.csf;
                }
            }
            
            for(int rstop: routes[rem.bus]){
                for(int bus: map.get(rstop)){
                    if(visited[bus] == false){
                        queue.add(new BPair(bus, rem.csf + 1));
                    }
                }
            }
        }
        
        return -1;
    }


    public static void main(String[] args){
        // System.out.println(isBipartite(new int[][] {{1,2,3},{0,2},{0,1,3},{0,2}}));
        System.out.println(numBusesToDestination(new int[][] {{1,2,7},{3,6,7}},1,6));
    }
}