import java.util.*;

public class Graph_Ritika{

    //////////////////01 Matrix  
     static class MPair{
        int x;
        int y;
        int d;
        MPair(int x, int y, int d){
            this.x = x;
            this.y = y;
            this.d = d;
        }
    }
    public static int[][] updateMatrix(int[][] mat) {
        ArrayDeque<MPair> que = new ArrayDeque<>();
        boolean[][] visited = new boolean[mat.length][mat[0].length];
        int[][] bmat = new int[mat.length][mat[0].length];
        
        for(int i = 0; i < mat.length; i++){
            for(int j = 0; j < mat[0].length; j++){
                if(mat[i][j] == 0){
                    que.add(new MPair(i,j,0));
                }
            }
        }
        
        
        while(que.size() > 0){
            //rm*wa*
            
            MPair rem = que.remove(); 
            
            if(visited[rem.x][rem.y] == true){
                continue;
            }
            
            visited[rem.x][rem.y] = true;
            
            bmat[rem.x][rem.y] = rem.d;
            
            if(rem.x >= 1 &&  visited[rem.x-1][rem.y] == false && mat[rem.x-1][rem.y] == 1){
                que.add(new MPair(rem.x-1,rem.y,rem.d+1));
            }
            
            if(rem.x <= mat.length -2  && visited[rem.x+1][rem.y] == false && mat[rem.x+1][rem.y] == 1){
                que.add(new MPair(rem.x+1,rem.y,rem.d+1));
            }
            
            if(rem.y >= 1 && visited[rem.x][rem.y-1] == false && mat[rem.x][rem.y-1] == 1){
                que.add(new MPair(rem.x,rem.y-1,rem.d+1));
            }
            
            if(rem.y <= mat[0].length-2 && visited[rem.x][rem.y+1] == false && mat[rem.x][rem.y+1] == 1){
                que.add(new MPair(rem.x,rem.y+1,rem.d+1));
            }
        }
        
        return bmat;
    }


    //////////////////As Far from Land as Possible
    static class Pair{
        int x;
        int y;
        int d;
        Pair(int x, int y, int d){
            this.x = x;
            this.y = y;
            this.d = d;
        }
    }
    static public int maxDistance(int[][] mat) {
        ArrayDeque<Pair> que = new ArrayDeque<>();
        boolean[][] visited = new boolean[mat.length][mat[0].length];
        int[][] bmat = new int[mat.length][mat[0].length];
        int md = -1;
        
        for(int i = 0; i < mat.length; i++){
            for(int j = 0; j < mat[0].length; j++){
                if(mat[i][j] == 1){
                    que.add(new Pair(i,j,0));
                }
            }
        }
        
        if(que.size() == 0) return -1;  // no land cell
        
        int c0 = 0;
        for(int i = 0; i < mat.length; i++){
            for(int j = 0; j < mat[0].length; j++){
                if(mat[i][j] == 0){
                     c0++;   
                }
            }
        }
        
        if(c0 == 0) return -1; // no water cell
        
        
        
        
        while(que.size() > 0){
            //rm*wa*
            
            Pair rem = que.remove(); 
            
            if(visited[rem.x][rem.y] == true){
                continue;
            }
            
            visited[rem.x][rem.y] = true;
            
            bmat[rem.x][rem.y] = rem.d;
            if(rem.d > md){ 
                md = rem.d;
            }
            
            if(rem.x >= 1 &&  visited[rem.x-1][rem.y] == false && mat[rem.x-1][rem.y] == 0){
                que.add(new Pair(rem.x-1,rem.y,rem.d+1));
            }
            
            if(rem.x <= mat.length -2  && visited[rem.x+1][rem.y] == false && mat[rem.x+1][rem.y] == 0){
                que.add(new Pair(rem.x+1,rem.y,rem.d+1));
            }
            
            if(rem.y >= 1 && visited[rem.x][rem.y-1] == false && mat[rem.x][rem.y-1] == 0){
                que.add(new Pair(rem.x,rem.y-1,rem.d+1));
            }
            
            if(rem.y <= mat[0].length-2 && visited[rem.x][rem.y+1] == false && mat[rem.x][rem.y+1] == 0){
                que.add(new Pair(rem.x,rem.y+1,rem.d+1));
            }
        }
        
        return md;
    }

    //////////////////Swim in Rising Water
    static class SPair implements Comparable<SPair>{
        int i;
        int j;
        int t;
        
        SPair(int i, int j, int t){
            this.i = i;
            this.j = j;
            this.t = t;
        }
        
        public int compareTo(SPair o){
            return this.t - o.t;
        }
        
    }
    public static int swimInWater(int[][] grid) {
        PriorityQueue<SPair> que = new PriorityQueue<>();
        que.add(new SPair(0,0,grid[0][0]));
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        
        while(que.size() > 0){
            //rm*wa*
            
            SPair rem = que.remove();
            // System.out.println(rem.i + " " + rem.j + " " + rem.t);
            
            if(visited[rem.i][rem.j] == true){
                continue;
            }
            
            visited[rem.i][rem.j] = true;
            
            //work
            if(rem.i == grid.length-1 && rem.j == grid[0].length-1){
                return rem.t;
            }
            
            addN(rem, que, visited,grid,rem.i+1,rem.j);
            addN(rem, que, visited,grid,rem.i-1,rem.j);
            addN(rem, que, visited,grid,rem.i,rem.j-1);
            addN(rem, que, visited,grid,rem.i,rem.j+1);
        }
        
        return -1;
    }
    
    public static void addN(SPair rem, PriorityQueue<SPair> que, boolean[][] visited, int[][] grid, int i, int j){
        if(i<0 || j<0 || i >= grid.length || j >= grid[0].length || visited[i][j] == true){
            return;
        }

        int nt = Math.max(rem.t,grid[i][j]);

        que.add(new SPair(i,j,nt));
    }

    public static void main(String[] args){
        // int[][] ans = updateMatrix(new int[][]{{0,0,0},{0,1,0},{0,0,0}});

        // for(int i = 0; i < ans.length; i++){
        //     for(int j = 0; j < ans[0].length; j++){
        //         System.out.print(ans[i][j] + " ");
        //     }
        //     System.out.println();
        // }

        // System.out.println(maxDistance(new int[][] {{1,0,1},{0,0,0},{1,0,1}}));

        System.out.println(swimInWater(new int[][]{{0,2},{1,3}}));

        

    }
}