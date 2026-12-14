import java.util.*;

public class Graph{

    public static void main(String[] args{
        
    }

    ////////////////Strongly Connected Components (Kosaraju's Algo)
    //Function to find number of strongly connected components in the graph.
    public int kosaraju(int V, ArrayList<ArrayList<Integer>> adj)  //didn't run as input is directed graph of ArrayList<ArrayList<Integer>>
    {
        boolean[] vis1 = new boolean[V];
        Stack<Integer> st = new Stack<>();
        for(int v = 0; v < V; v++){
            if(!vis1[v]){
                dfs1(v, adj, vis1, st);
            }
        }
        
        // transpose
        ArrayList<ArrayList<Integer>> tsp = new ArrayList<>();
        for(int v = 0; v < V; v++){
            tsp.add(new ArrayList<>());
        }
        
        for(int v = 0; v < V; v++){
            for(int nbr: adj.get(v)){
                tsp.get(nbr).add(v);
            }
        }
        
        // dfs2
        int count = 0;
        boolean[] vis2 = new boolean[V];
        while(st.size() > 0){
            int v = st.pop();
            if(!vis2[v]){
                dfs2(v, tsp, vis2);
                count++;
            }
        }
        
        return count;
    }
    
    public void dfs2(int v, ArrayList<ArrayList<Integer>> adj, boolean[] visited){
        visited[v] = true;
        for(int nbr: adj.get(v)){
            if(!visited[nbr]){
                dfs2(nbr, adj, visited);
            }
        }
    }
    
    public void dfs1(int v, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Stack<Integer> st){
        
        visited[v] = true;
        for(int nbr: adj.get(v)){
            if(!visited[nbr]){
                dfs1(nbr, adj, visited, st);
            }
        }
        
        st.push(v);
    }

    ////////////////Mother Vertex
    public int findMotherVertex(int V, ArrayList<ArrayList<Integer>>adj)
    {
        // Code here
        int mv = -1;
        boolean[] vis = new boolean[V];
        for(int v = 0; v < V; v++){
            if(!vis[v]){
                dfs(v, vis, adj);
                mv = v;
            }
        }
        
        Arrays.fill(vis, false);
        dfs(mv, vis, adj);
        
        for(int v = 0; v < V; v++){
            if(vis[v] == false){
                return -1;
            }
        }
        
        return mv;
    }
    
    public void dfs(int v, boolean[] vis, ArrayList<ArrayList<Integer>> adj){
        vis[v] = true;
        for(int n: adj.get(v)){
            if(!vis[n]){
                dfs(n, vis, adj);
            }
        }
    }
}