import java.util.*;

public class Bit_Manipulation {
    //------------------------------------------26 oct, 2022------------------------------------------------------------------------------
    /////////////Basics Of Bit Manipulation
    public static void basicsOfBit(){
        int n = 57;
        int i = 3;
        int j = 3;
        int k = 3;
        int m = 3;
        
        int mask = 0;
        
        mask = 1 << i;
        // System.out.println(mask);
        // System.out.println(Integer.toBinaryString(mask)); 
        System.out.println(n | mask);
        
        mask = ~(1 << j);
        System.out.println(n & mask);
        
        mask = 1 << k;
        System.out.println(n ^ mask);
        
        mask = 1 << m;
        int check = n & mask;
        if(check == 0){
            System.out.println(false);
        } else {
            System.out.println(true);
        }
    }

    /////////////Print Value Of Rsb Mask
    public static void RsbMask(int n){
        int mask = n & -n;
        System.out.println(Integer.toBinaryString(mask));
    }

    /////////////Number of 1 Bits
    public static int hammingWeight(int n) {
        int counter = 0;
        
        while(n != 0){
            int rsb = n & -n;
            n -= rsb;
            counter++;
        }
        
        return counter;
    }

    /////////////Gray Code
    public static List<Integer> grayCode(int n) {
        List<Integer> res = new ArrayList<>();
        
        res.add(0);
        res.add(1);
        for(int i = 2; i <= n; i++){
            int sz = res.size();
            
            for(int k = sz - 1; k >= 0; k--){
                int val = res.get(k);
                val = val | (1 << (i - 1));
                res.add(val);
            }
        }
        
        return res;
    }

    //------------------------------------------29 oct, 2022------------------------------------------------------------------------------
    /////////////All Repeating Except One
    public static void allRepeatingExceptOne(int[] arr){
        int ans = 0;
        for(int val: arr){
            ans = ans ^ val;
        }
        
        System.out.println(ans);
    }

    /////////////All Repeating Except Two
    public static void allRepeatingExceptTwo(int[] arr){
        int ans = 0;
        for(int val: arr){
            ans = ans ^ val;
        }
    
        int rsb = ans & -ans;
        
        int x = 0;
        int y = 0;
        for(int val: arr){
            if((val & rsb) == 0){
                x = x ^ val;
            } else {
                y = y ^ val;
            }
        }
        
        if(x > y){ //pepcoding portal output constraint - Need to print smaller number first 
            int temp = x;
            x = y;
            y = temp;
        }
        
        System.out.println(x);
        System.out.println(y);
    }

    /////////////One Repeating And One Missing
    public static void oneRepeatingAndOneMissing(int[] arr){
        int ans = 0;
        for(int val: arr){
            ans = ans ^ val;
        }
        
        for(int i = 1; i <= arr.length; i++){
            ans = ans ^ i;
        }
        
        int rsb = ans & -ans;
        int x = 0;
        int y = 0;
        for(int val: arr){
            if((rsb & val) == 0){
                x = x ^ val;
            } else {
                y = y ^ val;
            }
        }
        
        for(int i = 1; i <= arr.length; i++){
            if((rsb & i) == 0){
                x = x ^ i;
            } else {
                y = y ^ i;
            }
        }
        
        for(int val: arr){
            if(val == x){
                System.out.println("Missing Number -> " + y);
                System.out.println("Repeating Number -> " + x);
                break;
            } else if(val == y) {
                System.out.println("Missing Number -> " + x);
                System.out.println("Repeating Number -> " + y);
                break;
            }
        }
    }

    /////////////All Repeating Three Times Except One
    public static void allRepeatingThreeTimesExceptOne(int[] arr){
        int m3x = -1;
        int m3xp1 = 0;
        int m3xp2 = 0;
        
        for(int val: arr){
            int cw3x = val & m3x;
            int cw3xp1 = val & m3xp1;
            int cw3xp2 = val & m3xp2;
            
            m3x = m3x & ~cw3x;
            m3xp1 = m3xp1 | cw3x;
            
            m3xp1 = m3xp1 & ~cw3xp1;
            m3xp2 = m3xp2 | cw3xp1;
            
            m3xp2 = m3xp2 & ~cw3xp2;
            m3x = m3x | cw3xp2;
        }
        
        System.out.println(m3xp1);
    }


    /////////////Reduce N To 1
    public static int reduceToOne(long n){
        int res = 0;
        
        while(n != 1){
            if(n % 2 == 0){
                n = n / 2;
            } else if(n == 3){
              n = n - 1;  
            } else if(n % 4 == 1){
                n = n - 1;
            } else if(n % 4 == 3){
                n = n + 1;
            }
            res++;
        }
        
        return res;
    }

    public static void main(String[] args){
        // basicsOfBit();
        // RsbMask(58);
        // System.out.println(hammingWeight(128));
        // System.out.println(grayCode(2));
        // allRepeatingExceptOne(new int[]{23, 27, 23, 17, 17});
        // allRepeatingExceptTwo(new int[]{23, 27, 23, 17, 17, 37});
        // oneRepeatingAndOneMissing(new int[]{1, 3, 4, 5, 1, 6, 2});
        // allRepeatingThreeTimesExceptOne(new int[]{1, 1, 1, 2 });
        // System.out.println(reduceToOne(8));
    }

}