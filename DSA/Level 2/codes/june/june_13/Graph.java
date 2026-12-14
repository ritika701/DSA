import java.util.*;
public class Graph{

    ///////////////////Number of Enclaves
    static boolean flag = true;
    static int len = 0;
    
    public static int numEnclaves(int[][] grid) {  //by sir
        
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int count = 0;
        
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(visited[i][j] == false && grid[i][j] == 1){
                    flag = true;
                    len = 0;
                    traverse(grid, visited, i, j);
                    if(flag == true){
                        count += len;
                    }
                }
            }
        }
        
        return count;
    }
    
    public static void traverse(int[][] grid, boolean[][] visited, int i, int j){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length){
            flag = false;
            return;
        } else if(grid[i][j] == 0){
            return;
        } else if(visited[i][j] == true){
            return;
        }
        
        len++;
        visited[i][j] = true;
        traverse(grid, visited, i + 1, j);
        traverse(grid, visited, i - 1, j);
        traverse(grid, visited, i, j + 1);
        traverse(grid, visited, i, j - 1);
    }

    static boolean f = false;
    static int no = 0;

    public static int numEnclaves2(int[][] grid) {  //by me  -- showing better how we are avoiding boundaries by if(r == 0 || r == grid.length-1 || c == 0 || c == grid[0].length-1) f = true;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
       
        int total = 0;
        
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                 if(visited[i][j] == false && grid[i][j] == 1){
                     f = false;
                     no = 0;
                     
                     fillComp(grid, i, j, visited);
                     
                     if(f == false){
                         total += no;
                         
                     }
                 }
            }
        }
        return total;
    }
    
    public static void fillComp(int[][] grid, int r, int c, boolean[][] visited){
                
        if(r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || visited[r][c] == true || grid[r][c] == 0){
            return;
        }
         if(r == 0 || r == grid.length-1 || c == 0 || c == grid[0].length-1) f = true;
        
        
        visited[r][c] = true;
        no++;
        
        fillComp(grid, r-1,c,visited);
        fillComp(grid, r+1,c,visited);
        fillComp(grid, r,c-1,visited);
        fillComp(grid, r,c+1,visited);

    }

    ///////////////////Rotting Oranges
    static class Pair {
        int x;
        int y;
        int t;
        
        Pair(int x, int y, int t){
            this.x = x;
            this.y = y;
            this.t = t;
        }
    }
    
    public static int orangesRotting(int[][] grid) {
        ArrayDeque<Pair> queue = new ArrayDeque<>();
        int fresh = 0;
        for(int x = 0; x < grid.length; x++){
            for(int y = 0; y < grid[0].length; y++){
                if(grid[x][y] == 2){
                    queue.add(new Pair(x, y, 0));
                } else if(grid[x][y] == 1){
                    fresh++;
                }
            }
        }
        
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int time = 0;
        while(queue.size() > 0){
            // remove
            Pair rem = queue.remove();
            
            // mark*
            if(visited[rem.x][rem.y] == true){
                continue;
            }
            visited[rem.x][rem.y] = true;
            
            // work
            if(rem.t > time){
                time = rem.t;
            }
            if(grid[rem.x][rem.y] == 1){
                fresh--;
            }
            
            // add neighbors
            addNeighbors(rem.x + 1, rem.y, visited, grid, queue, rem.t + 1);
            addNeighbors(rem.x - 1, rem.y, visited, grid, queue, rem.t + 1);
            addNeighbors(rem.x, rem.y + 1, visited, grid, queue, rem.t + 1);
            addNeighbors(rem.x, rem.y - 1, visited, grid, queue, rem.t + 1);   
        }
            
        if(fresh == 0){
            return time;
        } else {
            return -1;
        }
    }
    
    public static void addNeighbors(int x, int y, boolean[][] visited, int[][] grid, ArrayDeque<Pair> queue, int t){
        if(x < 0 || y < 0 || x >= grid.length || y >= grid[0].length){
            return;
        } else if(visited[x][y]){
            return;
        } else if(grid[x][y] == 0){
            return;
        }
        
        queue.add(new Pair(x, y, t));
    }


    public static void main(String[] args){
        // System.out.println(numEnclaves(new int[][] {{0,0,0,0},{1,0,1,0},{0,1,1,0},{0,0,0,0}}));
        // System.out.println(numEnclaves2(new int[][] {{0,0,0,0},{1,0,1,0},{0,1,1,0},{0,0,0,0}}));
        System.out.println(orangesRotting(new int[][]{{2,1,1},{1,1,0},{0,1,1}}));

    }
    
}