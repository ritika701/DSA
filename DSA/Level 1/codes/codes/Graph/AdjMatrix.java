import java.io.*;
import java.util.*;

public class AdjMatrix {
    static class Edge{  //Do we need this class in Adj Matrix Implementation ?
        int src;
        int nbr;
        int wt;

        Edge(int src,int nbr,int wt){
            this.src = src;
            this.nbr = nbr;
            this.wt = wt;
        }
    }   
 
    public static void main(String[] args) throws Exception {
        // TC
        // 7
        // 8
        // 0 1 10
        // 1 2 10
        // 2 3 10
        // 0 3 10
        // 3 4 10
        // 4 5 10
        // 5 6 10
        // 4 6 10
        // 0
        // 6

        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // int vtces = Integer.parseInt(br.readLine());
        // Integer[][] graph = new Integer[vtces][vtces];

        // int edges = Integer.parseInt(br.readLine());
        // for (int i = 0; i < edges; i++) {
        //     String[] parts = br.readLine().split(" ");
        //     int v1 = Integer.parseInt(parts[0]);
        //     int v2 = Integer.parseInt(parts[1]);
        //     int wt = Integer.parseInt(parts[2]);
        //     graph[v1][v2] = wt;
        //     graph[v2][v1] = wt;
        // }

        // int src = Integer.parseInt(br.readLine());
        // int dest = Integer.parseInt(br.readLine());

        int vtces = 7;
        Integer[][] graph = new Integer[vtces][vtces];
        
        graph[0][1] = 10;
        graph[1][0] = 10;

        graph[1][2] = 10;
        graph[2][1] = 10;

        graph[2][3] = 10;  
        graph[3][2] = 10;        

        graph[0][3] = 10;
        graph[3][0] = 10;

        graph[3][4] = 10; 
        graph[4][3] = 10; 

        graph[4][5] = 10;
        graph[5][4] = 10;

        graph[5][6] = 10;
        graph[6][5] = 10;

        graph[4][6] = 10;
        graph[6][4] = 10;

        
        int src = 0;
        int dest = 6;

        // write all your codes here
        boolean[] visited = new boolean[vtces];
        printAllPaths(graph, visited, src, dest, src + "");
    }

    public static void printAllPaths(Integer[][] graph, boolean[] visited, int src, int dest, String psf){
        if(src == dest){
            System.out.println(psf);
            return;
        }

        visited[src] = true;
        for(int nbr = 0; nbr < graph.length; nbr++){
            if(graph[src][nbr] != null && visited[nbr] == false){
                printAllPaths(graph, visited, nbr, dest, psf + nbr);
            }
        }

        visited[src] = false;
    }
}

