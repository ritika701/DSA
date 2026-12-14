class Main{

    //---------------------------------------6 sept 2021-------------------------------------------------------------------------------
    public static void pattern1(int n){
        for(int i = 1; i <= n; i++){ // rows
            // single row - ith rows mei i stars
            for(int j = 1; j <= i; j++){
                System.out.print("*\t");
            }

            System.out.println();
        }
    }

    //---------------------------------------8 sept 2021-------------------------------------------------------------------------------
    public static void pattern2(int n){    
        int nstars = n;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= nstars; j++){
                System.out.print("*\t");
            }

            nstars--;
            System.out.println();
        }
    }

    public static void pattern3(int n){
        int nsp = n - 1;
        int nst = 1;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= nsp; j++){
                System.out.print(" \t");
            }

            for(int j = 1; j <= nst; j++){
                System.out.print("*\t");
            }

            System.out.println();
            nsp--;
            nst++;
        }
    }

    public static void pattern4(int n){
        int nsp = 0;
        int nst = n;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= nsp; j++){
                System.out.print(" \t");
            }
    
            for(int j = 1; j <= nst; j++){
                System.out.print("*\t");
            }

            System.out.println();
            nsp++;
            nst--;
        }
    }

    public static void pattern5(int n){
        int nsp = n / 2;
        int nst = 1;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= nsp; j++){
                System.out.print(" \t");
            }

            for(int j = 1; j <= nst; j++){
                System.out.print("*\t");
            }

            System.out.println();

            if(i <= n / 2){
                nsp = nsp - 1;
                nst = nst + 2;
            } else {
                nsp = nsp + 1;
                nst = nst - 2;
            }
        }
    }

    public static void pattern7(int n){
        int nsp = 0;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= nsp; j++){
                System.out.print(" \t");
            }

            System.out.println("*");

            nsp++;
        }
    }

    public static void pythagorasTriplet(int a, int b, int c){
        int max = a;
        if(b >= max){
            max = b;
        }
        if(c >= max){
            max = c;
        }

        if(max == a){
            if((a*a) == (b*b) + (c*c)){
                System.out.println(true);
            } else {
                System.out.println(false);
            }
        } else if(max == b){
            if((b*b) == (a*a) + (c*c)){
                System.out.println(true);
            } else {
                System.out.println(false);
            }
        } else {
            if((c*c) == (a*a) + (b*b)){
                System.out.println(true);
            } else {
                System.out.println(false);
            }
        }
    }

    //---------------------------------------9 sept 2021-------------------------------------------------------------------------------
    public static void pattern6(int n){
        int nsp = 1;
        int nst = n / 2 + 1;
        for(int i = 1; i <= n; i++){
            // stars
            for(int j = 1; j <= nst; j++){
                System.out.print("*\t");
            }

            // spaces
            for(int j = 1; j <= nsp; j++){
                System.out.print("\t");
            }

            // stars
            for(int j = 1; j <= nst; j++){
                System.out.print("*\t");
            }

            if(i <= n / 2){
                nsp += 2;
                nst--;
            } else {
                nsp -= 2;
                nst++;
            }
            System.out.println();
        }
    }

    public static void pattern8(int n){
        int nsp = n - 1;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= nsp; j++){
                System.out.print("\t");
            }
            System.out.println("*");
            nsp--;
        }
    }

    public static void pattern9(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                if(i == j || i + j == n + 1){
                    System.out.print("*\t");
                } else {
                    System.out.print("\t");
                }
            }
            System.out.println();
        }
    }

    public static void pattern11(int n){
        int val = 1;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(val + "\t");
                val++;
            }
            System.out.println();
        }
    }

    public static void pattern12(int n){
        int a = 0;
        int b = 1;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(a + "\t");
                int c = a + b;
                a = b;
                b = c;
            }
            System.out.println();
        }
    }

    public static void pattern14(int x){
        for(int ja = 1; ja <= 10; ja++){
            int val = x * ja;
            System.out.println(x + " * " + ja + " = " + val);
        }
    }

    public static void pattern15(int n){
         int nsp = n / 2;
        int nst = 1;
        int val = 1;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= nsp; j++){
                System.out.print("\t");
            }

            int ival = val;
            for(int j = 1; j <= nst; j++){
                System.out.print(ival + "\t");
                if(j <= nst / 2){
                    ival++;
                } else {
                    ival--;
                }
            }

            if(i <= n / 2){
                val++;
            } else {
                val--;
            }
            
            System.out.println();

            if(i <= n / 2){
                nsp = nsp - 1;
                nst = nst + 2;
            } else {
                nsp = nsp + 1;
                nst = nst - 2;
            }
        }
    }

    //---------------------------------------10 sept 2021-------------------------------------------------------------------------------
    public static void pattern10(int n){
        int nos = n / 2; //num of outer space
        int nis = -1; //num of inner space
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= nos; j++){
                System.out.print("\t");
            }
            System.out.print("*\t");

            for(int j = 1; j <= nis; j++){
                System.out.print("\t");
            }

            if(i > 1 && i < n){
                System.out.print("*\t");
            }

            if(i <= n / 2){
                nos--;
                nis += 2;
            } else {
                nos++;
                nis -= 2;
            }
            System.out.println();
        }
    }

    public static void pattern13(int n){
        for(int i = 0; i < n; i++){
            int val = 1; //ic0
            for(int j = 0; j <= i; j++){
                System.out.print(val + "\t");
                val = val * (i - j) / (j + 1);
            }
            System.out.println();
        }
    }

    public static void pattern16(int n){
        int stars = 1;
        int spaces = 2 * n - 3;
        
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= stars; j++){
                System.out.print(j + "\t");
            }
            for(int j = 1; j <= spaces; j++){
                System.out.print("\t");
            }
            if(i == n){
                stars--;
            }
            for(int j = stars; j >= 1; j--){
                System.out.print(j + "\t");
            }
            
            System.out.println();
            stars++;
            spaces -= 2;
        }
    }

    public static void pattern17(int n){
        int stars = 1;
        
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n / 2; j++){
                if(i == n / 2 + 1){
                    System.out.print("*\t");
                }else{
                    System.out.print("\t");
                }
            }
            for(int j = 1; j <= stars; j++){
                System.out.print("*\t");
            }
            
            System.out.println();
            if(i <= n / 2){
                stars++;
            }else{
                stars--;
            }
        }
    }

    //---------------------------------------11 sept 2021-------------------------------------------------------------------------------
    public static void pattern18(int n){
        int nsp = 0;
        int nst = n;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= nsp; j++){
                System.out.print("\t");
            }

            for(int j = 1; j <= nst; j++){
                if(i > 1 && i <= n / 2){
                    if(j == 1 || j == nst){
                        System.out.print("*\t");
                    } else {
                        System.out.print("\t");
                    }
                    
                } else {
                    System.out.print("*\t");
                }
            }

            if(i <= n / 2){
                nsp++;
                nst -= 2;
            } else {
                nsp--;
                nst += 2;
            }
            System.out.println();
        }
    }

    public static void pattern19(int n){
        for(int i = 1; i <= n; i++){
            if(i == 1){
                for(int j = 1; j <= n; j++){
                    if(j <= n / 2 + 1 || j == n){
                        System.out.print("*\t");
                    } else {
                        System.out.print("\t");
                    }
                }
            } else if(i <= n / 2){
                for(int j = 1; j <= n; j++){
                    if(j == n / 2 + 1 || j == n){
                        System.out.print("*\t");
                    } else {
                        System.out.print("\t");
                    }
                }
            } else if(i == n / 2 + 1){
                for(int j = 1; j <= n; j++){
                    System.out.print("*\t");
                }
            } else if(i < n){
                for(int j = 1; j <= n; j++){
                    if(j == 1 || j == n / 2 + 1){
                        System.out.print("*\t");
                    } else {
                        System.out.print("\t");
                    }
                }
            } else {
                for(int j = 1; j <= n; j++){
                    if(j == 1 || j >= n / 2 + 1){
                        System.out.print("*\t");
                    } else {
                        System.out.print("\t");
                    }
                }
            }

            System.out.println();
        }
    }

    public static void pattern20(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                if(j == 1 || j == n){
                    System.out.print("*\t");
                } else if((i > n / 2) && (i == j || i + j == n + 1)){
                    System.out.print("*\t");
                } else {
                    System.out.print("\t");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        // pattern1(5);
        // pattern2(5);
        // pattern3(5);
        // pattern4(5);
        // pattern5(5);
        // pattern7(5);
        // pythagorasTriplet(3,4,5);
        // pattern6(5);
        // pattern8(5);
        // pattern9(5);
        // pattern11(5);
        // pattern12(5);
        // pattern14(5);
        // pattern15(5);
        // pattern10(5);
        // pattern13(5);
        // pattern16(5);
        // pattern17(5);
        // pattern18(5);
        // pattern19(5);
        pattern20(5);
    }
}