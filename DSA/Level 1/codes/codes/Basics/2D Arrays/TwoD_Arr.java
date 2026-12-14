import java.util.*;

public class TwoD_Arr {
    //----------------------------3rd Oct, 2021--------------------------------------------------------------------------
    /////////////
    public static void waveDisplay(int[][] arr){
        for(int j = 0; j < arr[0].length; j++){
            if(j % 2 == 0){
                for(int i = 0; i < arr.length; i++){
                    System.out.println(arr[i][j]);
                }
            } else {
                for(int i = arr.length - 1; i >= 0; i--){
                    System.out.println(arr[i][j]);
                }
            }
        }
    }

    /////////////
    public static void exitPoint(int[][] arr){
        int i = 0;
        int j = 0;
        int dir = 0; // 0 is east , 1 is south, 2 is west, 3 is north
        while(true){
            dir = (dir + arr[i][j]) % 4;

            if(dir == 0) { // east
                j++;

                if(j == arr[0].length){
                    j--;
                    break;
                }
            } else if (dir == 1){ // south
                i++;

                if(i == arr.length){
                    i--;
                    break;
                }
            } else if(dir == 2){ // west
                j--;

                if(j == -1){
                    j++;
                    break;
                }
            } else { // north
                i--; 

                if(i == -1){
                    i++;
                    break;
                }
            }
        }
        
        System.out.println(i);
        System.out.println(j);
    }

    //----------------------------4 Oct, 2021--------------------------------------------------------------------------
    /////////////
    public static void matrixMultiplication(int[][] one, int[][] two){
        int n1 = one.length;
        int m1 = one[0].length;

        int n2 = two.length;
        int m2 = two[0].length;

        if(m1 != n2){
            System.out.println("Invalid input");
            return;
        }

        int[][] prd = new int[n1][m2];
        for(int i = 0; i < prd.length; i++){
            for(int j = 0; j < prd[0].length; j++){
                int val = 0;

                for(int k = 0; k < m1; k++){
                    val += one[i][k] * two[k][j];
                }

                prd[i][j] = val;
            }
        }

        for(int i = 0; i < prd.length; i++){
            for(int j = 0; j < prd[0].length; j++){
                System.out.print(prd[i][j] + " ");
            }
            System.out.println();
        }
    }

    /////////////
    public static void RotateBy90(int[][] arr){
        // transpose
        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr[0].length; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        // reverse columns
        for(int i = 0; i < arr.length; i++){
            // we have come here to reverse the ith row

            int left = 0;
            int right = arr[i].length - 1;
            while(left < right){
                int temp = arr[i][left];
                arr[i][left] = arr[i][right];
                arr[i][right] = temp;

                left++;
                right--;
            }
        }

        // print
        display(arr);
    }

    public static void display(int[][] arr){
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[0].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    //----------------------------5 Oct, 2021--------------------------------------------------------------------------
    /////////////
    public static void spiralDisplay(int[][] arr){
        int n = arr.length;
        int m = arr[0].length;

        int minr = 0;
        int maxr = arr.length - 1;
        int minc = 0;
        int maxc = arr[0].length - 1;
        int count = 1;
        int total = n * m;

        while(count <= total){
            for(int i = minr, j = minc; i <= maxr && count <= total; i++){
                System.out.println(arr[i][j]);
                count++;
            }
            minc++;

            for(int i = maxr, j = minc; j <= maxc && count <= total; j++){
                System.out.println(arr[i][j]);
                 count++;
            }
            maxr--;

            for(int i = maxr, j = maxc; i >= minr && count <= total; i--){
                System.out.println(arr[i][j]);
                 count++;
            }
            maxc--;
            
            for(int i = minr, j = maxc; j >= minc && count <= total; j--){
                System.out.println(arr[i][j]);
                 count++;
            }
            minr++;
        }
    }

    /////////////
    public static void diagonalDisplay(int[][] arr){
        for(int g = 0; g < arr[0].length; g++){
            for(int i = 0, j = g; j < arr[0].length; i++, j++){
                System.out.println(arr[i][j]);
            }
        }
    }

    //----------------------------7 Oct, 2021--------------------------------------------------------------------------
    ///////////// Ring Rotate
    public static int[] getOnedFromShell(int[][] twod, int s){
        int rows = twod.length;
        int cols = twod[0].length;

        int mir = s - 1;
        int mic = s - 1;
        int mar = rows - s;
        int mac = cols - s;

        int vwcount = mar - mir + 1;
        int hwcount = mac - mic + 1;
        int sz = 2 * vwcount + 2 * hwcount - 4;

        int[] oned = new int[sz];
        int idx = 0;

        // left wall | row increases from mir to mar, col stays at mic
        for(int i = mir, j = mic; i <= mar; i++){
            oned[idx] = twod[i][j];
            idx++;
        }
        mic++;

        // bottom wall | row stays at mar, col increases from mic to mac
        for(int i = mar, j = mic; j <= mac; j++){
            oned[idx] = twod[i][j];
            idx++;
        }
        mar--;

        // right wall | row decreases from mar to mir, col stays at mac;
        for(int i = mar, j = mac; i >= mir; i--){
            oned[idx] = twod[i][j];
            idx++;
        }
        mac--;

        // top wall | row stays at mir, col decreases from mac to mic
        for(int i = mir, j = mac; j >= mic; j--){
            oned[idx] = twod[i][j];
            idx++;
        }
        mir++;

        return oned;
    }

    public static void fillTwodShellFromOned(int[] oned, int[][] twod, int s){
        int rows = twod.length;
        int cols = twod[0].length;

        int mir = s - 1;
        int mic = s - 1;
        int mar = rows - s;
        int mac = cols - s;

        int idx = 0;

        // left wall | row increases from mir to mar, col stays at mic
        for(int i = mir, j = mic; i <= mar; i++){
            twod[i][j] = oned[idx];
            idx++;
        }
        mic++;

        // bottom wall | row stays at mar, col increases from mic to mac
        for(int i = mar, j = mic; j <= mac; j++){
            twod[i][j] = oned[idx];
            idx++;
        }
        mar--;

        // right wall | row decreases from mar to mir, col stays at mac;
        for(int i = mar, j = mac; i >= mir; i--){
            twod[i][j] = oned[idx];
            idx++;
        }
        mac--;

        // top wall | row stays at mir, col decreases from mac to mic
        for(int i = mir, j = mac; j >= mic; j--){
            twod[i][j] = oned[idx];
            idx++;
        }
        mir++;
    }

    public static void rotate(int[] oned, int r){
        r = r % oned.length;
        if(r < 0){
            r += oned.length;
        }

        reverse(oned, 0, oned.length - r - 1);
        reverse(oned, oned.length - r, oned.length - 1); // second half
        reverse(oned, 0, oned.length - 1); // full
    }

    public static void reverse(int[] oned, int left, int right){
        while(left < right){
            int temp = oned[left];
            oned[left] = oned[right];
            oned[right] = temp;

            left++;
            right--;
        }
    }

    public static void display2(int[][] arr){
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[0].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    //----------------------------8 Oct, 2021--------------------------------------------------------------------------
    /////////////Search in a sorted 2d array / binary search in 2d array
    public static void searchInSorted2d(int[][] arr, int x){
        int i = 0;
        int j = arr[0].length - 1;
        while(i < arr.length && j >= 0){
            if(x > arr[i][j]){
                i++;
            } else if(x < arr[i][j]){
                j--;
            } else {
                System.out.println(i);
                System.out.println(j);
                return;
            }
        }

        System.out.println("Not Found");
    }

    /////////////Saddle Price
    public static void saddlePoint(int[][] arr){
        for(int i = 0; i < arr.length; i++){
            int min = arr[i][0];
            int psj = 0;
            for(int j = 1; j < arr[0].length; j++){
                if(arr[i][j] < min){
                    min = arr[i][j];
                    psj = j;
                }
            }

            boolean isSaddle = true;
            for(int ii = 0; ii < arr.length; ii++){
                if(arr[ii][psj] > min){
                    isSaddle = false;
                    break;
                }
            }

            if(isSaddle == true){
                System.out.println(min);
                return;
            }
        }

        System.out.println("Invalid input");
    }

    public static void main(String[] args){
        // int[][] arr = new int[3][4];
        
        // arr[0][0] = 11;
        // arr[0][1] = 12;
        // arr[0][2] = 13;
        // arr[0][3] = 14;
        
        // arr[1][0] = 21;
        // arr[1][1] = 22;
        // arr[1][2] = 23;
        // arr[1][3] = 24;
        
        // arr[2][0] = 31;
        // arr[2][1] = 32;
        // arr[2][2] = 33;
        // arr[2][3] = 34;
        
        // for(int i = 0; i < arr.length; i++){
        //     for(int j = 0; j < arr[0].length; j++){
        //         System.out.print(arr[i][j] + "\t");
        //     }
        //     System.out.println();
        // }
        
        // waveDisplay(arr);

        // int[][] arr2 = {
        //     {0,0,1,0},
        //     {1,0,0,0},
        //     {0,0,0,0},
        //     {1,0,1,0}
        // };
        // exitPoint(arr2);

        // int[][] one = {{1,0,10},
        //                 {10,1,0}};
        // int[][] two = {{0,1,0,1},
        //                 {0,0,1,1},
        //                 {1,1,0,0}};
        // matrixMultiplication(one,two);

        // int[][] arr3 = {
        //     {11,12,13,14},
        //     {21,22,23,24},
        //     {31,32,33,34},
        //     {41,42,43,44}
        // };
        // RotateBy90(arr3); 

        // spiralDisplay(arr3);

        // diagonalDisplay(arr3);
        
        // int[][] twod = {
        //     {11,12,13,14,15,16,17},
        //     {21,22,23,24,25,26,27},
        //     {31,32,33,34,35,36,37},
        //     {41,42,43,44,45,46,47},
        //     {51,52,53,54,55,56,57}
        // };
        // int s = 2; //shell num
        // int r = 2; //rotation num.
        // int[] oned = getOnedFromShell(twod, s);
        // rotate(oned, r);
        // fillTwodShellFromOned(oned, twod, s);
        // display2(twod);

        // searchInSorted2d(arr3,42);

        // int[][] sp = {
        //     {10,20,5,18},
        //     {4,19,6,22},
        //     {330,140,110,440},
        //     {27,8,18,32}
        // };
        // saddlePoint(sp);
    }
}