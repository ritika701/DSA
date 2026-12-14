import java.util.*;

public class Main{ 
    //---------------------------------------4 sept 2021-------------------------------------------------------------------------------
    ////////////
    public static void isPrime(){
        Scanner scn = new Scanner(System.in);
        int t = scn.nextInt();

        for (int i = 1; i <= t; i++) {
            int x = scn.nextInt();

            boolean isprime = true;
            int div = 2;
            while (div * div <= x) {
                int r = x % div;

                if (r == 0) {
                    isprime = false;
                    break;
                }

                div++;
            }

            if (isprime == true) {
                System.out.println("prime");
            } else {
                System.out.println("not prime");
            }
        }
    }

    ////////////
    public static void fibTillN(int n){
        int a = 0;
        int b = 1;
        for(int i = 1;i <= n; i++){
            int c = a + b;
            System.out.println(a);
            a = b;
            b = c;
        }
    }  

    //---------------------------------------5 sept 2021-------------------------------------------------------------------------------
    ////////////
    public static void printPrimeTillN(int low, int high){
        for(int n = low; n <= high; n++){
            boolean isPrime = true;
            int div = 2;
            while(div * div <= n){
                int rem = n % div;

                if(rem == 0){
                    isPrime = false;
                    break;
                } 

                div++;
            }

            if(isPrime == true){
                System.out.println(n);
            }
        }
    }

    ////////////
    public static void countDigits(int n){
        int dig = 0;
        while(n != 0){
            int quo = n / 10;
            int rem = n % 10;

            n = quo;
            dig++;
        }

        System.out.println(dig);
    }

    ////////////
    public static void printDigits(int n){
        int div = 1;
        int temp = n;
        while(temp >= 10){
            temp = temp / 10;
            div *= 10;
        }

        while(div >= 1){
            int q = n / div;
            int r = n % div;

            System.out.println(q);
            n = r;
            div = div / 10;
        }
    }

    ////////////
    public static void inverse(int n){
        int p = 1; 
        int inv = 0;
        while(n > 0){
            int r = n % 10;
            int q = n / 10;

            n = q;
            // r @ p -> p @ r -> p * pow(10, r - 1)
            inv = inv + p * (int)Math.pow(10, r - 1);
            p++;
        }

        System.out.println(inv);
    }

    //---------------------------------------6 sept 2021-------------------------------------------------------------------------------
    ////////////
    public static void reverse(int n){
        while(n != 0){
            int q = n / 10;
            int r = n % 10;

            System.out.println(r);
            n = q;
        }
    }

    ////////////
    public static void rotate(int n, int k){
        int nod = 0;
        int temp = n;
        while(temp != 0){
            temp = temp / 10;
            nod++;
        }

        k = k % nod;
        if(k<0){
            k = k + nod;
        }

        int div = 1;
        int mult = 1;
        for(int i = 1; i <= nod; i++){ 
            if(i <= k){
                div = div * 10;
            } else {
                mult = mult * 10;
            }
        }

        int q = n / div;
        int r = n % div;
        int ans = r * mult + q;
        System.out.println(ans);
    }

    ////////////
    public static void gcd_lcm(int n1, int n2){
        int tn1 = n1;
        int tn2 = n2;
        while(tn1 % tn2 != 0){
            int r = tn1 % tn2;
            tn1 = tn2;
            tn2 = r;
        }

        int gcd = tn2;
        int lcm = (n1 * n2) / gcd;

        System.out.println(gcd);
        System.out.println(lcm);
    }

    ////////////
    public static void prime_factorization(int n){
        for(int f = 2; f * f <= n; f++){
            while(n % f == 0){
                System.out.print(f + " ");
                n = n / f;
            }
        }

        if(n > 1){
            System.out.print(n);
        }
    }

    ////////////
    public static void benjaminBulbs(int n){
        for(int i = 1; i * i <= n; i++){
            System.out.println(i * i);
        }
    }

    ////////////
    //pattern 1 -> done in pattern folder

    public static void main(String[] args){
        //---------------------------------------2 sept 2021-------------------------------------------------------------------------------
        /////////// Print Z
        // System.out.println("*****");
        // System.out.println("   *");
        // System.out.println("  *");
        // System.out.println(" *");
        // System.out.println("*****");

        //variables
        // int x = 4;
        // System.out.println(x);
        // System.out.println("x");

        //---------------------------------------3 sept 2021-------------------------------------------------------------------------------
        ///////////home work
        // int a = 10;
        // int b = 20;
        // a = a + b;
        // b = a - b;
        // a = a - b;
        // System.out.println(a + " " + b);

        ///////////conditionals
        // int marks = 98;
        // if(marks > 90){
        //     System.out.println("Excellent");
        // }else if(marks > 80){
        //     System.out.println("Good");
        // }else if(marks > 70){
        //     System.out.println("Fair");
        // }else if(marks > 60){
        //     System.out.println("Meets Expectation");
        // }else{
        //     System.out.println("Below Par");
        // }

        ///////////Loops
        // int i = 1;
        // while(i<=5){
        //     System.out.println(i);
        //     i++;
        // }
        // System.out.println("Done");

        ///////////Taking Input (Scanner)
        // Scanner scn = new Scanner(System.in);
        // int num = scn.nextInt();
        // System.out.println("you entered " + num);

        ///////////home work (take input from user and print upto that number and also print number is odd or even)
        // Scanner scn = new Scanner(System.in);
        // int n = scn.nextInt();
        // int p = 1;
        // while(p<=n){
        //     int rem = p%2;
        //     if(rem == 0){
        //         System.out.println(p + " is even");
        //     }else{
        //         System.out.println(p + " is odd");
        //     }
        //     p++;
        // }

        //---------------------------------------4 sept 2021-------------------------------------------------------------------------------
        // isPrime();
        // fibTillN(5);

        //---------------------------------------5 sept 2021-------------------------------------------------------------------------------
        // printPrimeTillN(3,12);
        // countDigits(6789);
        // printDigits(5678);
        // inverse(2413);

        //---------------------------------------6 sept 2021-------------------------------------------------------------------------------
        // reverse(56789);
        // rotate(97543,2);
        // gcd_lcm(48,30);
        // prime_factorization(450);
        // benjaminBulbs(25);
    }
}
