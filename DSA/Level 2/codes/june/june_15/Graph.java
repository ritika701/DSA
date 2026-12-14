import java.util.*;

public class Graph{

    //////////////////01 Matrix  
    static class Pair {
        int i;
        int j;
        int level;
        
        Pair(int i, int j, int level){
            this.i = i;
            this.j = j;
            this.level = level;
        }
    }
    
    public static int[][] updateMatrix(int[][] mat) {
        boolean[][] visited = new boolean[mat.length][mat[0].length];
        ArrayDeque<Pair> queue = new ArrayDeque<>();
        
        int[][] ans = new int[mat.length][mat[0].length];
        for(int i = 0; i < mat.length; i++){
            for(int j = 0; j < mat[0].length; j++){
                if(mat[i][j] == 0){
                    queue.add(new Pair(i, j, 0));
                }
            }
        }
        
        while(queue.size() > 0){
            Pair rem = queue.removeFirst();
            
            if(visited[rem.i][rem.j] == true){
                continue;
            }
            visited[rem.i][rem.j] = true;
            
            ans[rem.i][rem.j] = rem.level;
            
            addN(rem.i - 1, rem.j, rem.level + 1, mat, visited, queue);
            addN(rem.i + 1, rem.j, rem.level + 1, mat, visited, queue);
            addN(rem.i, rem.j - 1, rem.level + 1, mat, visited, queue);
            addN(rem.i, rem.j + 1, rem.level + 1, mat, visited, queue);
        }
        
        return ans;
    }
    
    static void addN(int i, int j, int level, int[][] mat, boolean[][] visited, ArrayDeque<Pair> queue){
        if(i < 0 || j < 0 || i >= visited.length || j >= visited[0].length 
           || visited[i][j] == true || mat[i][j] == 0){
            return;
        }
        
        queue.add(new Pair(i, j, level));
    }

    //////////////////As Far from Land as Possible
    public static int maxDistance(int[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        ArrayDeque<Pair> queue = new ArrayDeque<>();
        
        
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1){
                    queue.add(new Pair(i, j, 0));
                }
            }
        }
        
        if(queue.size() == grid.length * grid[0].length){  //// no water cell
            return -1;
        }
        
        int dist = -1;
        
        while(queue.size() > 0){
            Pair rem = queue.remove();
            
            if(visited[rem.i][rem.j] == true){
                continue;
            }
            visited[rem.i][rem.j] = true;
            
            dist = rem.level;
            
            addN2(rem.i - 1, rem.j, rem.level + 1, grid, visited, queue);
            addN2(rem.i + 1, rem.j, rem.level + 1, grid, visited, queue);
            addN2(rem.i, rem.j - 1, rem.level + 1, grid, visited, queue);
            addN2(rem.i, rem.j + 1, rem.level + 1, grid, visited, queue);
        }
        
        return dist;
    }
    
    public static void addN2(int i, int j, int level, int[][] grid, boolean[][] visited, ArrayDeque<Pair> queue){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == 1 || visited[i][j] == true){
            return;
        }
        
        queue.add(new Pair(i, j, level));
    }

    //////////////////Swim in Rising Water
    static class SPair implements Comparable<SPair> {
        int i;
        int j;
        int tesf;
        
        SPair(int i, int j, int tesf){
            this.i = i;
            this.j = j;
            this.tesf = tesf;
        }
        
        public int compareTo(SPair o){
            return this.tesf - o.tesf;
        }
    }
    
    public static int swimInWater(int[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        PriorityQueue<SPair> pq = new PriorityQueue<>();
        
        pq.add(new SPair(0, 0, grid[0][0]));
        while(pq.size() > 0){
            SPair rem = pq.remove();
            
            if(visited[rem.i][rem.j] == true){
                continue;
            }
            visited[rem.i][rem.j] = true;
            
            if(rem.i == grid.length - 1 && rem.j == grid[0].length - 1){
                return rem.tesf;
            }
            
            addN3(rem.i - 1, rem.j, rem.tesf, grid, visited, pq);
            addN3(rem.i + 1, rem.j, rem.tesf, grid, visited, pq);
            addN3(rem.i, rem.j - 1, rem.tesf, grid, visited, pq);
            addN3(rem.i, rem.j + 1, rem.tesf, grid, visited, pq);
        }
        
        return -1;
    }
    
    public static void addN3(int i, int j, int ot, int[][] grid, boolean[][] visited, PriorityQueue<SPair> pq){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || visited[i][j] == true){
            return;
        }
        
        pq.add(new SPair(i, j, Math.max(ot, grid[i][j])));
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