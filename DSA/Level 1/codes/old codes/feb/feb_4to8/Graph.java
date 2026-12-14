import java.util.*;
public class Graph{

    static class Edge{
        int src;
        int nbr;
        int wt;

        Edge(int src,int nbr,int wt){
            this.src = src;
            this.nbr = nbr;
            this.wt = wt;
        }
    }   

    ///////////////////
    public static boolean hasPath(ArrayList<Edge>[] graph, boolean[] visited, int src, int dest){
        if(src == dest){
            return true;
        }
        
        visited[src] = true;
        for(int i = 0; i < graph[src].size(); i++){
            Edge edge = graph[src].get(i);
            int nbr = edge.nbr;
            
            if(visited[nbr] == false){
                boolean pathExists = hasPath(graph, visited, nbr, dest);
                if(pathExists){
                    return true;
                }
            }
        }
        
        return false;
    }

    ///////////////////
    public static void printAllPaths(ArrayList<Edge>[] graph, boolean[] visited, int src, int dest, String psf){
        if(src == dest){
            System.out.println(psf);
            return;
        }
        
        visited[src] = true;
        for(int i = 0; i < graph[src].size(); i++){
            Edge e = graph[src].get(i);
            int nbr = e.nbr;
            
            if(visited[nbr] == false){
                    printAllPaths(graph, visited, nbr, dest, psf + nbr + "");
            }
        }
        visited[src] = false;
    }

    ///////////////////
    static class Pair implements Comparable<Pair> {  //multisolver
        int wsf;
        String psf;

        Pair(int wsf, String psf){
            this.wsf = wsf;
            this.psf = psf;
        }

        public int compareTo(Pair o){
            return this.wsf - o.wsf;
        }
    }

    static String spath;
    static Integer spathwt = Integer.MAX_VALUE;
    
    static String lpath;
    static Integer lpathwt = Integer.MIN_VALUE;
    
    static String cpath;
    static Integer cpathwt = Integer.MAX_VALUE;
    
    static String fpath;
    static Integer fpathwt = Integer.MIN_VALUE;
    
    static PriorityQueue<Pair> pq = new PriorityQueue<>();
    public static void multisolver(ArrayList<Edge>[] graph, int src, int dest, boolean[] visited, int criteria, int k, String psf, int wsf) {
        if(src == dest){
            if(wsf < spathwt){
                spathwt = wsf;
                spath = psf;
            }
            
            if(wsf > lpathwt){
                lpathwt = wsf;
                lpath = psf;
            }
            
            if(wsf > criteria && wsf < cpathwt){
                cpathwt = wsf;
                cpath = psf;
            }
            
            if(wsf < criteria && wsf > fpathwt){
                fpathwt = wsf;
                fpath = psf;
            }
            
            if(pq.size() < k){
                pq.add(new Pair(wsf, psf));
            } else {
                if(wsf > pq.peek().wsf){
                    pq.remove();
                    pq.add(new Pair(wsf, psf));
                }
            }
            
            return;
        }
        
        
        visited[src] = true;
        for(int i = 0; i < graph[src].size(); i++){
            Edge e = graph[src].get(i);
            int nbr = e.nbr;
            
            if(visited[nbr] == false){
                multisolver(graph, nbr, dest, visited, criteria, k, psf + nbr, wsf + e.wt);
            }
        }
        visited[src] = false;
    }

    ///////////////////Get Connected Components Of A Graph 
    static void fillComp(ArrayList<Edge>[] graph, boolean[] visited, ArrayList<Integer> comp, int src){
        visited[src] = true;
        comp.add(src);

        for(int i=0; i<graph[src].size();i++){
            Edge e = graph[src].get(i);
            int nbr = e.nbr;

            if(visited[nbr] == false){
                fillComp(graph,visited,comp,nbr);
            }
        }
    }

    ///////////////////Number Of Islands
    static void fillComp1(int[][] arr, boolean[][] visited, int i, int j){ //by sir
        if(i < 0 || j < 0 || i >= arr.length || j >= arr[0].length){
            return;
        }
        if(visited[i][j] == true || arr[i][j] == 1){
            return;
        }
        visited[i][j] = true;
        
        fillComp1(arr, visited, i + 1, j);
        fillComp1(arr, visited, i - 1, j);
        fillComp1(arr, visited, i, j + 1);
        fillComp1(arr, visited, i, j - 1);
      
    }

    static void fillComp2(int[][] arr, boolean[][] visited, int i, int j){ //by sir
        visited[i][j] = true;
        
        if(i + 1 >= 0 && i + 1 < arr.length && visited[i + 1][j] == false && arr[i + 1][j] == 0) {
            fillComp2(arr, visited, i + 1, j);
        }

        if(i - 1 >= 0 && i - 1 < arr.length && visited[i - 1][j] == false && arr[i - 1][j] == 0) {
            fillComp2(arr, visited, i - 1, j);
        }

        if(j + 1 >= 0 && j + 1 < arr[0].length && visited[i][j + 1] == false && arr[i][j + 1] == 0) {
            fillComp2(arr, visited, i, j + 1);
        }

        if(j - 1 >= 0 && j - 1 < arr[0].length && visited[i][j - 1] == false && arr[i][j - 1] == 0) {
            fillComp2(arr, visited, i, j - 1);
        }
    }

    public static void fillComp3(int[][] arr,boolean[][] visited,int i,int j){ //by me
      
        visited[i][j] = true;
        // System.out.println(i+" "+j);
        
        if(i >= 1 &&  arr[i-1][j]==0  && visited[i-1][j]==false){
            fillComp3(arr,visited,i-1,j);
        }

        if(i < arr.length-1 &&  arr[i+1][j]==0  && visited[i+1][j]==false){
            fillComp3(arr,visited,i+1,j);
        }

        if(j >= 1 &&  arr[i][j-1]==0  && visited[i][j-1]==false){
            fillComp3(arr,visited,i,j-1);
        }

        if(j < arr[0].length-1 &&  arr[i][j+1]==0  && visited[i][j+1]==false){
            fillComp3(arr,visited,i,j+1);
        }    
    }

    ///////////////////
    static class BPair { //BFS Pair
        int vtx;
        String psf;

        BPair(int vtx, String psf){
            this.vtx = vtx;
            this.psf = psf;
        }
    }

    static void bfs(ArrayList<Edge>[] graph, boolean[] visited, int src){
        ArrayDeque<BPair> queue = new ArrayDeque<>();
        queue.add(new BPair(src, src + ""));
       
        while(queue.size() > 0){
            // remove, mark*, work, add*
            BPair rem = queue.remove();

            if(visited[rem.vtx] == true){
                continue;
            }
            visited[rem.vtx] = true;

            System.out.println(rem.vtx + "@" + rem.psf);

            for(int i = 0; i < graph[rem.vtx].size(); i++){
                Edge e = graph[rem.vtx].get(i);
                if(visited[e.nbr] == false){
                queue.add(new BPair(e.nbr, rem.psf + e.nbr));
                }
            }
        }
    }

    ///////////////////Spread Of Infection
    static class SPair { //Spread of infection
        int vtx;
        int time;

        SPair(int vtx, int time){
            this.vtx = vtx;
            this.time = time;
        }
    }
    public static void soi(ArrayList<Edge>[] graph, boolean[] visited, int src, int t){
        int count = 0;
        ArrayDeque<SPair> queue = new ArrayDeque<>();
        queue.add(new SPair(src, 1));
        
        while(queue.size() > 0){
            SPair rem = queue.remove();

            if(visited[rem.vtx] == true){
                continue;
            }
            visited[rem.vtx] = true;

            if(rem.time > t){
                break;
            }

            count++;
            for(Edge e: graph[rem.vtx]){
                if(visited[e.nbr] == false){
                queue.add(new SPair(e.nbr, rem.time + 1));
                }
            }
        }

        System.out.println(count);
    }

    ///////////////////Is Graph Cyclic
    static class CPair {  // Is Graph Cyclic
        int vtx;
        String psf;

        CPair(int vtx, String psf){
            this.vtx = vtx;
            this.psf = psf;
        }
    }
    public static boolean isCyclic(ArrayList<Edge>[] graph, boolean[] visited, int src){
        ArrayDeque<CPair> queue = new ArrayDeque<>();
        queue.add(new CPair(src, src + ""));

        while(queue.size() > 0){
            // remove, mark*, work, add*
            CPair rem = queue.remove();

            if(visited[rem.vtx] == true){
                // System.out.println(rem.vtx);
                return true;
            }
            visited[rem.vtx] = true;

            // System.out.println(rem.vtx + "@" + rem.psf);

            for(int i = 0; i < graph[rem.vtx].size(); i++){
                Edge e = graph[rem.vtx].get(i);
                if(visited[e.nbr] == false){
                queue.add(new CPair(e.nbr, rem.psf + e.nbr));
                }
            }
        }

        return false;
    }

    ///////////////////bipartite -> 0 for even, 1 for odd, null if unvisited -> by sir
    static class BiPair {  //Bipartite Graph
        int vtx;
        int level;

        BiPair(int vtx, int level){
            this.vtx = vtx;
            this.level = level;
        }
    }
    public static boolean IsCompBipartite1(ArrayList<Edge>[] graph, Integer[] visited, int src){
        ArrayDeque<BiPair> queue = new ArrayDeque<>();
        queue.add(new BiPair(src, 1));

        while(queue.size() > 0){
            BiPair rem = queue.remove();

            if(visited[rem.vtx] != null){
                int originalValue = visited[rem.vtx];
                int newValue = rem.level % 2;

                if(originalValue != newValue){
                return false;
                }
            }
            visited[rem.vtx] = rem.level % 2; // 0 for even, 1 for odd, null if unvisited

            for(Edge e: graph[rem.vtx]){
                if(visited[e.nbr] == null){
                queue.add(new BiPair(e.nbr, rem.level + 1));
                }
            }
        }

        return true;
    }

    ///////////////////bipartite -> putted level in visited array and if previous and current level not same then false -> by me
    public static boolean IsCompBipartite2(ArrayList<Edge>[] graph, int[] visited, int src){
        Queue<BiPair> que = new ArrayDeque<>();

        que.add(new BiPair(src,1));

        while(que.size() > 0){
            // r m* p a*
            BiPair rem = que.remove();

            if(visited[rem.vtx] != 0){
                if(rem.level != visited[rem.vtx]){
                return false;
                }else{
                continue;
                }
            }

            visited[rem.vtx] = rem.level;

            for(Edge e : graph[rem.vtx]){
                if(visited[e.nbr] == 0){
                que.add(new BiPair(e.nbr,rem.level+1));
                }
            }
        }

        return true;
    }

    ///////////////////
    static class DPair implements Comparable<DPair> { //Dijkstra 
        int vtx;
        String psf;
        int wsf;

        DPair(int vtx, String psf, int wsf){
            this.vtx = vtx;
            this.psf = psf;
            this.wsf = wsf;
        }

        public int compareTo(DPair o){
            return this.wsf - o.wsf;
        }
    }
    public static void dijkstra(ArrayList<Edge>[] graph, boolean[] visited, int src){
        PriorityQueue<DPair> pq = new PriorityQueue<>();
        pq.add(new DPair(src, src + "", 0));
        
        while(pq.size() > 0){
            DPair rem = pq.remove();

            if(visited[rem.vtx] == true){
                continue;
            }
            visited[rem.vtx] = true;

            System.out.println(rem.vtx + " via " + rem.psf + " @ " + rem.wsf);
            for(Edge e: graph[rem.vtx]){
                if(visited[e.nbr] == false){
                pq.add(new DPair(e.nbr, rem.psf + e.nbr, rem.wsf + e.wt));
                }
            }
        }
    }


    ///////////////////Hamiltonian Path and Cycle
    public static void travelAround(ArrayList<Edge>[] graph, boolean[] visited, int src, int csf, String psf, int orig){
        if(csf == graph.length){
            System.out.print(psf);

            boolean closingEdgeFound = false;
            for(Edge e : graph[src]){
                if(e.nbr == orig){
                    closingEdgeFound = true;
                    break;
                }
            }

            if(closingEdgeFound){
                System.out.println("*");
            }else{
                System.out.println(".");
            }

            return;
        }

        visited[src] = true;

        for(Edge e : graph[src]){
            if(visited[e.nbr]==false){
                travelAround(graph,visited,e.nbr,csf+1,psf+e.nbr+"",orig);
            }
        }
        visited[src] = false;
    }

    ///////////////////
    static class IPair {  //Iterative DFS
        int vtx;
        String psf;

        IPair(int vtx, String psf){
            this.vtx = vtx;
            this.psf = psf;
        }
    }

    public static void iterativeDFS(ArrayList<Edge>[] graph, boolean[] visited, int src){
        Stack<IPair> st = new Stack<>();
        st.push(new IPair(src, src + ""));
        while(st.size() > 0){
            IPair rem = st.pop();

            if(visited[rem.vtx] == true){
                continue;
            }
            visited[rem.vtx] = true;

            System.out.println(rem.vtx + "@" + rem.psf);
            for(Edge e: graph[rem.vtx]){
                if(visited[e.nbr] == false){
                st.push(new IPair(e.nbr, rem.psf + e.nbr));
                }
            }
        }
    }

    ///////////////////Prims 
    static class PPair implements Comparable<PPair> {  //Prims Pair
        int vtx;
        int par;
        int cost;

        PPair(int vtx, int par, int cost){
            this.vtx = vtx;
            this.par = par;
            this.cost = cost;
        }

        public int compareTo(PPair o){
            return this.cost - o.cost;
        }
    }

    public static void prims(ArrayList<Edge>[] graph, boolean[] visited){
        PriorityQueue<PPair> pq = new PriorityQueue<>();
        pq.add(new PPair(0, -1, 0));

        while(pq.size() > 0){
            PPair rem = pq.remove();

            if(visited[rem.vtx] == true){
                continue;
            }
            visited[rem.vtx] = true;

            if(rem.par != -1){
                System.out.println("[" + rem.vtx + "-" + rem.par + "@" + rem.cost + "]");
            }

            for(Edge e: graph[rem.vtx]){
                if(visited[e.nbr] == false){
                pq.add(new PPair(e.nbr, rem.vtx, e.wt));
                }
            }
        }
    }
    
    public static void main(String[] args){
        //Test Case & taking input syntax given in nados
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
        // ArrayList<Edge>[] graph = new ArrayList[vtces];
        // for(int i = 0; i < vtces; i++){
        //     graph[i] = new ArrayList<>();
        // }

        // int edges = Integer.parseInt(br.readLine());
        // for(int i = 0; i < edges; i++){
        //     String[] parts = br.readLine().split(" ");
        //     int v1 = Integer.parseInt(parts[0]);
        //     int v2 = Integer.parseInt(parts[1]);
        //     int wt = Integer.parseInt(parts[2]);
        //     graph[v1].add(new Edge(v1, v2, wt));
        //     graph[v2].add(new Edge(v2, v1, wt));
        // }

        // int src = Integer.parseInt(br.readLine());
        // int dest = Integer.parseInt(br.readLine());
 

        ArrayList<Edge>[] graph = new ArrayList[7]; 

        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0,1,10));
        graph[0].add(new Edge(0,3,40));

        graph[1].add(new Edge(1,0,10));
        graph[1].add(new Edge(1,2,10));

        graph[2].add(new Edge(2,1,10));
        graph[2].add(new Edge(2,3,10));
        // graph[2].add(new Edge(2,5,3));


        graph[3].add(new Edge(3,0,40));
        graph[3].add(new Edge(3,2,10));
        graph[3].add(new Edge(3,4,2));

        graph[4].add(new Edge(4,3,2));
        graph[4].add(new Edge(4,5,3));
        graph[4].add(new Edge(4,6,8));

        // graph[5].add(new Edge(5,2,3));
        graph[5].add(new Edge(5,4,3));
        graph[5].add(new Edge(5,6,3));

        graph[6].add(new Edge(6,4,8));
        graph[6].add(new Edge(6,5,3));

        boolean[] visited = new boolean[7];

        // System.out.println(hasPath(graph, visited, 0, 6));

        // printAllPaths(graph, visited, 0, 6, 0 + "");  //printAllPaths(graph, visited, src, dest, src + "");

        ///////////////////multisolver
        // int criteria = 40;
        // int k = 3;
        // multisolver(graph, 0, 6, visited, criteria, k, 0 + "", 0);
        // System.out.println("Smallest Path = " + spath + "@" + spathwt);
        // System.out.println("Largest Path = " + lpath + "@" + lpathwt);
        // System.out.println("Just Larger Path than " + criteria + " = " + cpath + "@" + cpathwt);
        // System.out.println("Just Smaller Path than " + criteria + " = " + fpath + "@" + fpathwt);
        // System.out.println(k + "th largest path = " + pq.peek().psf + "@" + pq.peek().wsf);


        ///////////////////Get Connected Components Of A Graph 
        // ArrayList<ArrayList<Integer>> comps = new ArrayList<>();
        // for(int v=0; v<graph.length;v++){
        //     if(visited[v] == false){
        //         ArrayList<Integer> comp = new ArrayList<>();
        //         fillComp(graph,visited,comp,v);
        //         comps.add(comp);

        //     }
        // }
        // System.out.println(comps); 

        ///////////////////Is Graph Connected
        // if(comps.size() == 1){
        //     System.out.println(true); //graph is connected
        // }else{
        //     System.out.println(false); //graph is not connected
        // }

        ///////////////////Perfect Friends
        // int count = 0;
        // for(int i=0; i < comps.size(); i++){
        //     for(int j = i+1; j < comps.size(); j++){
        //         int studentsInClubI = comps.get(i).size();
        //         int studentsInClubJ = comps.get(j).size();
        //         int pairs = studentsInClubI * studentsInClubJ;
        //         count += pairs;
        //     }
        // }
        // System.out.println(count);

        ///////////////////Number Of Islands
        // int[][] arr = {{0, 0, 1, 1, 1, 1, 1, 1},
        //                 {0, 0, 1, 1, 1, 1, 1, 1},
        //                 {1, 1, 1, 1, 1, 1, 1, 0},
        //                 {1, 1, 0, 0, 0, 1, 1, 0},
        //                 {1, 1, 1, 1, 0, 1, 1, 0},
        //                 {1, 1, 1, 1, 0, 1, 1, 0},
        //                 {1, 1, 1, 1, 1, 1, 1, 0},
        //                 {1, 1, 1, 1, 1, 1, 1, 0}};
        // int m = arr.length;
        // int n = arr[0].length;
        // boolean[][] visited2 = new boolean[m][n];
        // int count = 0;
        // for(int i = 0; i < m; i++){
        //     for(int j = 0; j < n; j++){
        //         if(visited2[i][j] == false && arr[i][j] == 0){
        //             count++;
        //             fillComp1(arr, visited2, i, j);
        //         }
        //     }
        // }
        // System.out.println(count);

       
        // bfs(graph,visited,0);

        // soi(graph,visited,6,3);

        ///////////////////isCyclic
        // for(int i = 0; i < graph.length; i++){
        //     if(visited[i] == false){
        //         boolean isCyclic = isCyclic(graph, visited, i);
        //         if(isCyclic == true){
        //         System.out.println(true);
        //         return;
        //         }
        //     }
        // }
        // System.out.println(false);

        ///////////////////bipartite1
        // Integer[] visited3 = new Integer[graph.length];
        // for(int i = 0; i < graph.length; i++){
        //     if(visited3[i] == null){
        //         boolean isBip = IsCompBipartite1(graph, visited3, i);
        //         if(isBip == false){
        //         System.out.println(false);
        //         return;
        //         }
        //     }
        // }
        // System.out.println(true);

        ///////////////////bipartite2
        // int[] visited4 = new int[graph.length];
        // for(int i = 0; i < graph.length; i++){
        //     if(visited4[i] == 0){
        //         boolean isBip = IsCompBipartite2(graph, visited4, i);
        //         if(isBip == false){
        //         System.out.println(false);
        //         return;
        //         }
        //     }
        // }
        // System.out.println(true);

        // dijkstra(graph,visited,0);

        ///////////////////Hamiltonian Path and Cycle
        // travelAround(graph,visited,0,1,0+"",0);

        // iterativeDFS(graph,visited,0);

        // prims(graph,visited);
        
    }
}